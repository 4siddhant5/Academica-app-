package com.siddhant.acadex;

import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class AddTimetableEntryActivity extends AppCompatActivity {

    private EditText subjectInput, startTimeInput, endTimeInput;
    private Spinner daySpinner;
    private Button saveBtn;

    private FirebaseFirestore firestore;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_timetable_entry);

        subjectInput = findViewById(R.id.subjectInput);
        startTimeInput = findViewById(R.id.startTimeInput);
        endTimeInput = findViewById(R.id.endTimeInput);
        daySpinner = findViewById(R.id.daySpinner);
        saveBtn = findViewById(R.id.saveTimetableBtn);

        firestore = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        // Populate day spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.days_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        daySpinner.setAdapter(adapter);

        // Time pickers
        startTimeInput.setOnClickListener(v -> showTimePicker(startTimeInput));
        endTimeInput.setOnClickListener(v -> showTimePicker(endTimeInput));

        saveBtn.setOnClickListener(v -> saveTimetableEntry());
    }

    private void showTimePicker(EditText timeInput) {
        TimePickerDialog timePicker = new TimePickerDialog(this, (view, hourOfDay, minute) -> {
            String formatted = String.format("%02d:%02d", hourOfDay, minute);
            timeInput.setText(formatted);
        }, 8, 0, true);
        timePicker.show();
    }

    private void saveTimetableEntry() {
        String subject = subjectInput.getText().toString().trim();
        String day = daySpinner.getSelectedItem().toString();
        String startTime = startTimeInput.getText().toString().trim();
        String endTime = endTimeInput.getText().toString().trim();

        if (subject.isEmpty() || startTime.isEmpty() || endTime.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String uid = auth.getCurrentUser().getUid();

        Map<String, Object> entry = new HashMap<>();
        entry.put("subject", subject);
        entry.put("day", day);
        entry.put("startTime", startTime);
        entry.put("endTime", endTime);

        firestore.collection("users")
                .document(uid)
                .collection("timetable")
                .add(entry)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(this, "Timetable saved", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to save", Toast.LENGTH_SHORT).show();
                });
    }
}
