package com.siddhant.acadex;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.UUID;

public class AddNoteActivity extends AppCompatActivity {

    private EditText titleInput, contentInput;
    private Button saveBtn;

    private FirebaseAuth auth;
    private FirebaseFirestore firestore;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        titleInput = findViewById(R.id.noteTitleInput);
        contentInput = findViewById(R.id.noteContentInput);
        saveBtn = findViewById(R.id.saveNoteBtn);

        auth = FirebaseAuth.getInstance();
        firestore = FirebaseFirestore.getInstance();

        saveBtn.setOnClickListener(v -> {
            String title = titleInput.getText().toString().trim();
            String content = contentInput.getText().toString().trim();

            if (title.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            String noteId = UUID.randomUUID().toString();

            Note note = new Note(noteId, title, content);

            firestore.collection("users")
                    .document(auth.getCurrentUser().getUid())
                    .collection("notes")
                    .document(noteId)
                    .set(note)
                    .addOnSuccessListener(aVoid -> {
                        Toast.makeText(this, "Note saved", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(this, NotesActivity.class));
                        finish();
                    })
                    .addOnFailureListener(e ->
                            Toast.makeText(this, "Failed to save", Toast.LENGTH_SHORT).show());
        });
    }
}
