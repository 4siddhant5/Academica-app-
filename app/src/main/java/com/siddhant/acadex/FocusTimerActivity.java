package com.siddhant.acadex;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.preference.PreferenceManager;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class FocusTimerActivity extends AppCompatActivity {

    TextView timerText, modeTitle, statsText, customizeTimeButton;
    Button startButton, pauseButton, resetButton;

    CountDownTimer countDownTimer;
    boolean isTimerRunning = false;
    boolean isFocusMode = true;

    long focusDuration = 25 * 60 * 1000; // 25 minutes
    long breakDuration = 5 * 60 * 1000;  // 5 minutes
    long timeLeftInMillis;

    int sessionCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_focus_timer);

        timerText = findViewById(R.id.timerText);
        modeTitle = findViewById(R.id.modeTitle);
        statsText = findViewById(R.id.statsText);
        customizeTimeButton = findViewById(R.id.customizeTimeButton);

        startButton = findViewById(R.id.startButton);
        pauseButton = findViewById(R.id.pauseButton);
        resetButton = findViewById(R.id.resetButton);

        // Initial time
        timeLeftInMillis = focusDuration;
        updateTimerText();

        startButton.setOnClickListener(v -> startTimer());
        pauseButton.setOnClickListener(v -> pauseTimer());
        resetButton.setOnClickListener(v -> resetTimer());

        customizeTimeButton.setOnClickListener(v -> showDurationDialog());
    }

    private void startTimer() {
        if (isTimerRunning) return;

        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                updateTimerText();
            }

            public void onFinish() {
                isTimerRunning = false;
                switchMode();
            }
        }.start();

        isTimerRunning = true;
    }

    private void pauseTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        isTimerRunning = false;
    }

    private void resetTimer() {
        pauseTimer();
        timeLeftInMillis = isFocusMode ? focusDuration : breakDuration;
        updateTimerText();
    }

    private void switchMode() {
        if (isFocusMode) {
            sessionCount++;
            statsText.setText("Sessions Completed: " + sessionCount);
        }

        isFocusMode = !isFocusMode;
        modeTitle.setText(isFocusMode ? "Focus Time" : "Break Time");
        timeLeftInMillis = isFocusMode ? focusDuration : breakDuration;
        updateTimerText();
    }

    private void updateTimerText() {
        int minutes = (int) (timeLeftInMillis / 1000) / 60;
        int seconds = (int) (timeLeftInMillis / 1000) % 60;
        String timeFormatted = String.format("%02d:%02d", minutes, seconds);
        timerText.setText(timeFormatted);
    }

    private void showDurationDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_set_durations, null);
        EditText focusInput = dialogView.findViewById(R.id.focusDurationInput);
        EditText breakInput = dialogView.findViewById(R.id.breakDurationInput);

        focusInput.setText(String.valueOf(focusDuration / 60000));
        breakInput.setText(String.valueOf(breakDuration / 60000));

        new AlertDialog.Builder(this)
                .setTitle("Set Custom Durations (in minutes)")
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    long focus = Long.parseLong(focusInput.getText().toString());
                    long rest = Long.parseLong(breakInput.getText().toString());

                    focusDuration = focus * 60 * 1000;
                    breakDuration = rest * 60 * 1000;
                    resetTimer();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
