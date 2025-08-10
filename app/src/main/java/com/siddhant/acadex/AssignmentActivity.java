package com.siddhant.acadex;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;

public class AssignmentActivity extends AppCompatActivity {

    RecyclerView assignmentRecyclerView;
    FloatingActionButton addAssignmentButton;
    TextView emptyStateText;

    FirebaseFirestore db;
    AssignmentAdapter assignmentAdapter;
    ArrayList<Assignment> assignmentList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_assignment_tracker);

        // Setup Toolbar
        Toolbar toolbar = findViewById(R.id.assignmentToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Assignments");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Optional back button
        }

        assignmentRecyclerView = findViewById(R.id.assignmentRecyclerView);
        addAssignmentButton = findViewById(R.id.addAssignmentBtn);
        emptyStateText = findViewById(R.id.emptyStateText);

        db = FirebaseFirestore.getInstance();
        assignmentList = new ArrayList<>();
        assignmentAdapter = new AssignmentAdapter(assignmentList);

        assignmentRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        assignmentRecyclerView.setAdapter(assignmentAdapter);

        fetchAssignments();

        addAssignmentButton.setOnClickListener(v -> {
            startActivity(new Intent(AssignmentActivity.this, AddAssignmentActivity.class));
        });
    }

    private void fetchAssignments() {
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        db.collection("users").document(uid).collection("assignments")
                .addSnapshotListener((value, error) -> {
                    if (error == null && value != null) {
                        assignmentList.clear();
                        value.forEach(doc -> {
                            Assignment assignment = doc.toObject(Assignment.class);
                            assignmentList.add(assignment);
                        });
                        assignmentAdapter.notifyDataSetChanged();

                        // Show/hide empty state
                        if (assignmentList.isEmpty()) {
                            emptyStateText.setVisibility(View.VISIBLE);
                            assignmentRecyclerView.setVisibility(View.GONE);
                        } else {
                            emptyStateText.setVisibility(View.GONE);
                            assignmentRecyclerView.setVisibility(View.VISIBLE);
                        }
                    }
                });
    }

    // Optional: handle back icon in toolbar
    @Override
    public boolean onSupportNavigateUp() {
        finish(); // Go back
        return true;
    }
}
