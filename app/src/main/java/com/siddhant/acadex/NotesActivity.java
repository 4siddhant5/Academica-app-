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
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class NotesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private NoteAdapter adapter;
    private List<Note> notesList;
    private FloatingActionButton addNoteBtn;
    private TextView emptyStateText;

    private FirebaseAuth auth;
    private FirebaseFirestore firestore;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes);

        // Toolbar setup
        Toolbar toolbar = findViewById(R.id.notesToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Notes");
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        recyclerView = findViewById(R.id.notesRecycler);
        addNoteBtn = findViewById(R.id.addNoteBtn);
        emptyStateText = findViewById(R.id.emptyStateText);

        auth = FirebaseAuth.getInstance();
        firestore = FirebaseFirestore.getInstance();

        notesList = new ArrayList<>();
        adapter = new NoteAdapter(this, notesList);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        addNoteBtn.setOnClickListener(v ->
                startActivity(new Intent(this, AddNoteActivity.class))
        );

        loadNotes();
    }

    private void loadNotes() {
        firestore.collection("users")
                .document(auth.getCurrentUser().getUid())
                .collection("notes")
                .get()
                .addOnSuccessListener(querySnapshot -> {
                    notesList.clear();
                    for (QueryDocumentSnapshot doc : querySnapshot) {
                        Note note = doc.toObject(Note.class);
                        notesList.add(note);
                    }
                    adapter.notifyDataSetChanged();

                    // Toggle empty state visibility
                    if (notesList.isEmpty()) {
                        emptyStateText.setVisibility(View.VISIBLE);
                        recyclerView.setVisibility(View.GONE);
                    } else {
                        emptyStateText.setVisibility(View.GONE);
                        recyclerView.setVisibility(View.VISIBLE);
                    }
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Failed to load notes", Toast.LENGTH_SHORT).show());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadNotes(); // Refresh notes when returning from AddNoteActivity
    }
}
