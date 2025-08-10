package com.siddhant.acadex;

import android.app.AlertDialog;
import android.content.Intent;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.PopupMenu;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;

public class DashboardActivity extends AppCompatActivity {

    // Module buttons
    Button notesButton, remindersButton, timetableButton, cgpaButton;
    Button assignmentButton;
    FloatingActionButton focusTimerButton, careerTipsButton;
    MaterialToolbar topAppBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Link UI elements
        topAppBar = findViewById(R.id.topAppBar);

        notesButton = findViewById(R.id.notesButton);
        remindersButton = findViewById(R.id.remindersButton);
        timetableButton = findViewById(R.id.timetableButton);
        cgpaButton = findViewById(R.id.cgpaButton);
        assignmentButton = findViewById(R.id.assignmentButton);
        focusTimerButton = findViewById(R.id.focusTimerButton);
        careerTipsButton = findViewById(R.id.careerTipsButton);

        // Setup hamburger menu popup on topAppBar navigation icon
        topAppBar.setNavigationOnClickListener(view -> {
            PopupMenu popup = new PopupMenu(DashboardActivity.this, view);
            popup.getMenuInflater().inflate(R.menu.dashboard_menu, popup.getMenu());

            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.menu_profile) {
                    startActivity(new Intent(DashboardActivity.this, ProfileActivity.class));
                    return true;
                } else if (id == R.id.menu_logout) {
                    // Sign out Firebase user
                    FirebaseAuth.getInstance().signOut();

                    // Clear back stack and go to Login screen
                    Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                    return true;
                }
                return false;
            });
            popup.show();
        });

        // Button click actions
        notesButton.setOnClickListener(v ->
                startActivity(new Intent(this, NotesActivity.class)));

        remindersButton.setOnClickListener(v ->
                startActivity(new Intent(this, RemindersActivity.class)));

        timetableButton.setOnClickListener(v ->
                startActivity(new Intent(this, TimetableActivity.class)));

        cgpaButton.setOnClickListener(v ->
                startActivity(new Intent(this, CGPACalculatorActivity.class)));

        assignmentButton.setOnClickListener(v ->
                startActivity(new Intent(this, AssignmentActivity.class)));

        focusTimerButton.setOnClickListener(v ->
                startActivity(new Intent(this, FocusTimerActivity.class)));

        careerTipsButton.setOnClickListener(v ->
                startActivity(new Intent(this, CareerTipsActivity.class)));
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        new AlertDialog.Builder(this)
                .setTitle("Exit Acadex?")
                .setMessage("Are you sure you want to exit the app?")
                .setPositiveButton("Yes", (dialog, which) -> finishAffinity())
                .setNegativeButton("No", null)
                .show();
    }
}
