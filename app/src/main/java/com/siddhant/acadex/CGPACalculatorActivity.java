package com.siddhant.acadex;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class CGPACalculatorActivity extends AppCompatActivity {

    private LinearLayout semestersContainer;
    private Button addSemesterButton, calculateCGPAButton;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cgpa_calculator);

        ImageButton backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());

        semestersContainer = findViewById(R.id.semestersContainer);
        addSemesterButton = findViewById(R.id.addSemesterButton);
        calculateCGPAButton = findViewById(R.id.calculateCGPAButton);
        resultText = findViewById(R.id.resultText);

        addSemester(); // Start with one semester

        addSemesterButton.setOnClickListener(v -> addSemester());
        calculateCGPAButton.setOnClickListener(v -> calculateCGPA());
    }

    private void addSemester() {
        View semesterView = LayoutInflater.from(this).inflate(R.layout.item_semester_block, semestersContainer, false);

        // Set bottom margin for semesterView explicitly
        LinearLayout.LayoutParams semesterLayoutParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        int marginInDp = 20; // same as XML marginBottom in item_semester_block.xml
        int marginInPx = (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                marginInDp,
                getResources().getDisplayMetrics());
        semesterLayoutParams.setMargins(0, 0, 0, marginInPx);
        semesterView.setLayoutParams(semesterLayoutParams);

        LinearLayout subjectsContainer = semesterView.findViewById(R.id.subjectsContainer);
        Button addSubjectButton = semesterView.findViewById(R.id.addSubjectButton);

        addSubject(subjectsContainer); // Add first subject by default

        addSubjectButton.setOnClickListener(v -> addSubject(subjectsContainer));

        semestersContainer.addView(semesterView);
    }

    private void addSubject(LinearLayout subjectsContainer) {
        View subjectView = LayoutInflater.from(this).inflate(R.layout.item_subject_input, subjectsContainer, false);

        // Set bottom margin for subjectView explicitly
        LinearLayout.LayoutParams subjectLayoutParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        int marginInDp = 16; // same as XML marginBottom in item_subject_input.xml
        int marginInPx = (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                marginInDp,
                getResources().getDisplayMetrics());
        subjectLayoutParams.setMargins(0, 0, 0, marginInPx);
        subjectView.setLayoutParams(subjectLayoutParams);

        subjectsContainer.addView(subjectView);
    }

    private void calculateCGPA() {
        double totalGradePoints = 0;
        double totalCredits = 0;
        StringBuilder resultBuilder = new StringBuilder();

        for (int i = 0; i < semestersContainer.getChildCount(); i++) {
            View semesterView = semestersContainer.getChildAt(i);
            LinearLayout subjectsContainer = semesterView.findViewById(R.id.subjectsContainer);

            double semesterGradePoints = 0;
            double semesterCredits = 0;

            for (int j = 0; j < subjectsContainer.getChildCount(); j++) {
                View subjectView = subjectsContainer.getChildAt(j);
                EditText gradeInput = subjectView.findViewById(R.id.editGrade);
                EditText creditInput = subjectView.findViewById(R.id.editCredit);

                String gradeStr = gradeInput.getText().toString().trim();
                String creditStr = creditInput.getText().toString().trim();

                if (TextUtils.isEmpty(gradeStr) || TextUtils.isEmpty(creditStr)) {
                    Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    double grade = Double.parseDouble(gradeStr);
                    double credit = Double.parseDouble(creditStr);

                    if (grade < 0 || grade > 10 || credit <= 0) {
                        Toast.makeText(this, "Invalid grade or credit", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    semesterGradePoints += grade * credit;
                    semesterCredits += credit;

                } catch (NumberFormatException e) {
                    Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show();
                    return;
                }
            }

            if (semesterCredits > 0) {
                double semesterGPA = semesterGradePoints / semesterCredits;
                resultBuilder.append("Semester ").append(i + 1)
                        .append(" GPA: ").append(String.format("%.2f", semesterGPA)).append("\n");
                totalGradePoints += semesterGradePoints;
                totalCredits += semesterCredits;
            }
        }

        if (totalCredits == 0) {
            Toast.makeText(this, "Total credits cannot be zero", Toast.LENGTH_SHORT).show();
            return;
        }

        double cgpa = totalGradePoints / totalCredits;
        resultBuilder.append("\nFinal CGPA: ").append(String.format("%.2f", cgpa));
        resultText.setText(resultBuilder.toString());
    }
}
