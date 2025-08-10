package com.siddhant.acadex;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity {

    EditText nameEditText, ageEditText, courseEditText, universityEditText, emailEditText, passwordEditText;
    Button registerButton;
    TextView loginRedirect, additionalInfoToggleText;
    LinearLayout additionalInfoSection, toggleAdditionalInfoLayout;
    ImageView additionalInfoToggleIcon;

    FirebaseAuth auth;
    FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize views
        nameEditText = findViewById(R.id.nameEditText);
        ageEditText = findViewById(R.id.ageEditText);
        courseEditText = findViewById(R.id.courseEditText);
        universityEditText = findViewById(R.id.universityEditText);
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);

        registerButton = findViewById(R.id.registerButton);
        loginRedirect = findViewById(R.id.loginRedirect);

        additionalInfoSection = findViewById(R.id.additionalInfoSection);
        toggleAdditionalInfoLayout = findViewById(R.id.toggleAdditionalInfoLayout);
        additionalInfoToggleIcon = findViewById(R.id.additionalInfoToggleIcon);
        additionalInfoToggleText = findViewById(R.id.additionalInfoToggleText);

        auth = FirebaseAuth.getInstance();
        firestore = FirebaseFirestore.getInstance();

        // Initially hide additional info
        additionalInfoSection.setVisibility(View.GONE);
        additionalInfoToggleIcon.setRotation(0f);
        additionalInfoToggleText.setText("Additional Information");

        // Toggle Additional Info Section visibility and icon/text
        toggleAdditionalInfoLayout.setOnClickListener(v -> {
            if (additionalInfoSection.getVisibility() == View.GONE) {
                additionalInfoSection.setVisibility(View.VISIBLE);
                additionalInfoToggleIcon.setRotation(180f); // Arrow up
                additionalInfoToggleText.setText("Hide Additional Information");
            } else {
                additionalInfoSection.setVisibility(View.GONE);
                additionalInfoToggleIcon.setRotation(0f); // Arrow down
                additionalInfoToggleText.setText("Additional Information");
            }
        });

        registerButton.setOnClickListener(v -> {
            final String name = nameEditText.getText().toString().trim();
            final String email = emailEditText.getText().toString().trim();
            final String password = passwordEditText.getText().toString().trim();

            // Validate main fields
            if (TextUtils.isEmpty(name)) {
                nameEditText.setError("Name is required");
                return;
            }
            if (TextUtils.isEmpty(email)) {
                emailEditText.setError("Email is required");
                return;
            }
            if (TextUtils.isEmpty(password)) {
                passwordEditText.setError("Password is required");
                return;
            }
            if (password.length() < 6) {
                passwordEditText.setError("Password must be at least 6 characters");
                return;
            }

            String age;
            String course;
            String university;

            // Validate additional info only if visible
            if (additionalInfoSection.getVisibility() == View.VISIBLE) {
                age = ageEditText.getText().toString().trim();
                course = courseEditText.getText().toString().trim();
                university = universityEditText.getText().toString().trim();

                if (TextUtils.isEmpty(age)) {
                    ageEditText.setError("Age is required");
                    return;
                }
                if (TextUtils.isEmpty(course)) {
                    courseEditText.setError("Course is required");
                    return;
                }
                if (TextUtils.isEmpty(university)) {
                    universityEditText.setError("University is required");
                    return;
                }
            } else {
                university = "";
                course = "";
                age = "";
            }

            // Firebase registration
            auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            String uid = auth.getCurrentUser().getUid();

                            Map<String, Object> userProfile = new HashMap<>();
                            userProfile.put("name", name);
                            userProfile.put("email", email);

                            if (additionalInfoSection.getVisibility() == View.VISIBLE) {
                                userProfile.put("age", age);
                                userProfile.put("course", course);
                                userProfile.put("university", university);
                            } else {
                                userProfile.put("age", "");
                                userProfile.put("course", "");
                                userProfile.put("university", "");
                            }

                            firestore.collection("users").document(uid)
                                    .set(userProfile)
                                    .addOnSuccessListener(aVoid -> {
                                        Toast.makeText(RegisterActivity.this, "Registered successfully", Toast.LENGTH_SHORT).show();
                                        startActivity(new Intent(RegisterActivity.this, DashboardActivity.class));
                                        finish();
                                    })
                                    .addOnFailureListener(e -> Toast.makeText(RegisterActivity.this, "Failed to save profile: " + e.getMessage(), Toast.LENGTH_LONG).show());

                        } else {
                            Toast.makeText(RegisterActivity.this, "Registration failed: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                        }
                    });
        });

        loginRedirect.setOnClickListener(v -> {
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
            finish();
        });
    }
}
