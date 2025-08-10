package com.siddhant.acadex;

import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class AddTimetableActivity extends AppCompatActivity {

    EditText subjectInput, startTimeInput, endTimeInput;
    Spinner daySpinner;
    Button saveBtn;

    FirebaseFirestore db;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_timetable);

        subjectInput = findViewById(R.id.subjectInput);
        startTimeInput = findViewById(R.id.startTimeInput);
        endTimeInput = findViewById(R.id.endTimeInput);
        daySpinner = findViewById(R.id.daySpinner);
        saveBtn = findViewById(R.id.saveTimetableBtn);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
        daySpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, days));

        startTimeInput.setOnClickListener(v -> pickTime(startTimeInput));
        endTimeInput.setOnClickListener(v -> pickTime(endTimeInput));

        saveBtn.setOnClickListener(v -> saveTimetableEntry());
    }

    private void pickTime(EditText target) {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int min = calendar.get(Calendar.MINUTE);

        new TimePickerDialog(this, (view, hourOfDay, minute) -> {
            String formatted = String.format("%02d:%02d", hourOfDay, minute);
            target.setText(formatted);
        }, hour, min, false).show();
    }

    private void saveTimetableEntry() {
        String subject = subjectInput.getText().toString().trim();
        String startTime = startTimeInput.getText().toString().trim();
        String endTime = endTimeInput.getText().toString().trim();
        String day = daySpinner.getSelectedItem().toString();

        if (TextUtils.isEmpty(subject) || TextUtils.isEmpty(startTime) || TextUtils.isEmpty(endTime)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String userId = auth.getCurrentUser().getUid();

        Map<String, Object> data = new HashMap<>();
        data.put("subject", subject);
        data.put("startTime", startTime);
        data.put("endTime", endTime);
        data.put("day", day);
        data.put("userId", userId);

        db.collection("timetable")
                .add(data)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(this, "Timetable saved", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to save", Toast.LENGTH_SHORT).show();
                });
    }
}
