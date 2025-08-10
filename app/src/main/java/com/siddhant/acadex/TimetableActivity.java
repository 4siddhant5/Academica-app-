package com.siddhant.acadex;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TimetableActivity extends AppCompatActivity {

    private RecyclerView timetableRecycler;
    private FloatingActionButton addTimetableBtn;
    private List<TimetableEntry> entryList;
    private TimetableAdapter adapter;
    private FirebaseFirestore firestore;
    private FirebaseAuth auth;

    private static final Map<String, Integer> DAY_ORDER = new HashMap<>();
    static {
        DAY_ORDER.put("Monday", 1);
        DAY_ORDER.put("Tuesday", 2);
        DAY_ORDER.put("Wednesday", 3);
        DAY_ORDER.put("Thursday", 4);
        DAY_ORDER.put("Friday", 5);
        DAY_ORDER.put("Saturday", 6);
        DAY_ORDER.put("Sunday", 7);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timetable);

        // Setup toolbar with back arrow
        MaterialToolbar toolbar = findViewById(R.id.timetableToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        timetableRecycler = findViewById(R.id.timetableRecycler);
        addTimetableBtn = findViewById(R.id.addTimetableBtn);

        entryList = new ArrayList<>();
        adapter = new TimetableAdapter(this, entryList);

        firestore = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        timetableRecycler.setLayoutManager(new LinearLayoutManager(this));
        timetableRecycler.setAdapter(adapter);

        addTimetableBtn.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddTimetableEntryActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTimetable();
    }

    private void loadTimetable() {
        if (auth.getCurrentUser() == null) {
            Toast.makeText(this, "User not authenticated", Toast.LENGTH_SHORT).show();
            return;
        }

        String uid = auth.getCurrentUser().getUid();

        firestore.collection("users")
                .document(uid)
                .collection("timetable")
                .get()
                .addOnSuccessListener(querySnapshot -> {
                    entryList.clear();
                    for (DocumentSnapshot doc : querySnapshot) {
                        TimetableEntry entry = doc.toObject(TimetableEntry.class);
                        if (entry != null &&
                                entry.getDay() != null &&
                                entry.getStartTime() != null &&
                                entry.getEndTime() != null &&
                                entry.getSubject() != null) {

                            entry.setId(doc.getId());
                            entryList.add(entry);
                        }
                    }

                    // Sort by day and then time
                    Collections.sort(entryList, (e1, e2) -> {
                        int dayCompare = getDayOrder(e1.getDay()) - getDayOrder(e2.getDay());
                        if (dayCompare != 0) return dayCompare;
                        return e1.getStartTime().compareTo(e2.getStartTime());
                    });

                    adapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to load timetable", Toast.LENGTH_SHORT).show();
                });
    }

    private int getDayOrder(String day) {
        Integer order = DAY_ORDER.get(day);
        return order != null ? order : 99;
    }
}
