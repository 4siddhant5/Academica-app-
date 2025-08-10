package com.siddhant.acadex;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Calendar;
import java.util.UUID;

public class AddAssignmentActivity extends AppCompatActivity {

    EditText inputTitle, inputDescription, inputSubject;
    TextView inputDueDate;
    Spinner statusSpinner;
    Button saveButton;

    FirebaseAuth auth;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_assignment);

        inputTitle = findViewById(R.id.inputAssignmentTitle);
        inputSubject = findViewById(R.id.inputAssignmentSubject);
        inputDescription = findViewById(R.id.inputAssignmentDescription);
        inputDueDate = findViewById(R.id.inputAssignmentDueDate);
        statusSpinner = findViewById(R.id.assignmentStatusSpinner);
        saveButton = findViewById(R.id.saveAssignmentButton);

        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Spinner setup
        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"Pending", "Submitted"});
        statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        statusSpinner.setAdapter(statusAdapter);

        inputDueDate.setOnClickListener(v -> showDatePicker());

        saveButton.setOnClickListener(v -> saveAssignment());
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    String date = dayOfMonth + "/" + (month + 1) + "/" + year;
                    inputDueDate.setText(date);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        dialog.show();
    }

    private void saveAssignment() {
        String title = inputTitle.getText().toString().trim();
        String subject = inputSubject.getText().toString().trim();
        String description = inputDescription.getText().toString().trim();
        String dueDate = inputDueDate.getText().toString().trim();
        String status = statusSpinner.getSelectedItem().toString();

        if (title.isEmpty() || subject.isEmpty() || dueDate.isEmpty()) {
            Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String id = UUID.randomUUID().toString();
        Assignment assignment = new Assignment(id, subject, title, description, dueDate, status);

        db.collection("users").document(auth.getUid())
                .collection("assignments")
                .document(id)
                .set(assignment)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "Assignment added", Toast.LENGTH_SHORT).show();
                    finish(); // close activity
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Failed to save: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
    }
}
