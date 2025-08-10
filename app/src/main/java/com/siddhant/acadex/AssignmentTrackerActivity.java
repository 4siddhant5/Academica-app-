package com.siddhant.acadex;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.*;
import java.util.ArrayList;
import java.util.List;

public class AssignmentTrackerActivity extends AppCompatActivity {

    RecyclerView assignmentRecyclerView;
    AssignmentAdapter adapter;
    List<Assignment> assignmentList = new ArrayList<>();
    FirebaseFirestore db;
    FirebaseAuth auth;
    Button addAssignmentBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_assignment_tracker);

        assignmentRecyclerView = findViewById(R.id.assignmentRecyclerView);
        addAssignmentBtn = findViewById(R.id.addAssignmentBtn);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        adapter = new AssignmentAdapter(assignmentList);
        assignmentRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        assignmentRecyclerView.setAdapter(adapter);

        loadAssignments();

        addAssignmentBtn.setOnClickListener(v -> {
            startActivity(new Intent(this, AddAssignmentActivity.class));
        });
    }

    private void loadAssignments() {
        db.collection("users").document(auth.getUid()).collection("assignments")
                .addSnapshotListener((value, error) -> {
                    assignmentList.clear();
                    if (value != null) {
                        for (DocumentSnapshot doc : value) {
                            Assignment a = doc.toObject(Assignment.class);
                            if (a != null) assignmentList.add(a);
                        }
                        adapter.notifyDataSetChanged();
                    }
                });
    }
}
