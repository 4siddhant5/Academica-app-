package com.siddhant.acadex;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class RemindersActivity extends AppCompatActivity {

    private RecyclerView reminderRecycler;
    private FloatingActionButton addReminderBtn;
    private TextView emptyStateText;
    private List<Reminder> reminderList;
    private ReminderAdapter adapter;
    private FirebaseFirestore firestore;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reminders);

        // Toolbar setup
        Toolbar toolbar = findViewById(R.id.remindersToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Reminders");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        reminderRecycler = findViewById(R.id.reminderRecycler);
        addReminderBtn = findViewById(R.id.addReminderBtn);
        emptyStateText = findViewById(R.id.emptyStateText);

        reminderList = new ArrayList<>();
        adapter = new ReminderAdapter(this, reminderList);

        firestore = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        reminderRecycler.setLayoutManager(new LinearLayoutManager(this));
        reminderRecycler.setAdapter(adapter);

        addReminderBtn.setOnClickListener(v ->
                startActivity(new Intent(this, AddReminderActivity.class))
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadReminders();
    }

    private void loadReminders() {
        if (auth.getCurrentUser() == null) {
            Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show();
            return;
        }

        String uid = auth.getCurrentUser().getUid();

        firestore.collection("users")
                .document(uid)
                .collection("reminders")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    reminderList.clear();
                    for (DocumentSnapshot doc : queryDocumentSnapshots) {
                        Reminder reminder = doc.toObject(Reminder.class);
                        if (reminder != null) {
                            reminder.setId(doc.getId());
                            reminderList.add(reminder);
                        }
                    }
                    adapter.notifyDataSetChanged();

                    // Show/hide empty state
                    if (reminderList.isEmpty()) {
                        emptyStateText.setVisibility(View.VISIBLE);
                        reminderRecycler.setVisibility(View.GONE);
                    } else {
                        emptyStateText.setVisibility(View.GONE);
                        reminderRecycler.setVisibility(View.VISIBLE);
                    }
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Failed to load reminders", Toast.LENGTH_SHORT).show()
                );
    }
}
