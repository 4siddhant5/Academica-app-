package com.siddhant.acadex;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class ProfileActivity extends AppCompatActivity {

    private ImageView profileImage;
    private EditText tvName, tvEmail, tvAge, tvCourse, tvUniversity;
    private MaterialButton editProfileButton, saveProfileButton;

    private FirebaseAuth mAuth;
    private FirebaseUser currentUser;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Toolbar setup with back arrow
        Toolbar toolbar = findViewById(R.id.profileToolbar);
        setSupportActionBar(toolbar);
        if(getSupportActionBar() != null){
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        // Init Firebase
        mAuth = FirebaseAuth.getInstance();
        currentUser = mAuth.getCurrentUser();
        db = FirebaseFirestore.getInstance();

        // Views
        profileImage = findViewById(R.id.profileImage);
        tvName = findViewById(R.id.tvName);
        tvEmail = findViewById(R.id.tvEmail);
        tvAge = findViewById(R.id.ageTextView);
        tvCourse = findViewById(R.id.courseTextView);
        tvUniversity = findViewById(R.id.universityTextView);
        editProfileButton = findViewById(R.id.editProfileButton);
        saveProfileButton = findViewById(R.id.saveProfileButton);

        if (currentUser == null) {
            Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        profileImage.setImageResource(R.drawable.ic_profile_placeholder);

        setEditable(false);

        // Show email from auth (readonly)
        tvEmail.setText(currentUser.getEmail());

        loadUserProfile();

        editProfileButton.setOnClickListener(v -> {
            setEditable(true);
            editProfileButton.setVisibility(MaterialButton.GONE);
            saveProfileButton.setVisibility(MaterialButton.VISIBLE);
        });

        saveProfileButton.setOnClickListener(v -> {
            saveUserProfile();
        });
    }

    private void setEditable(boolean editable) {
        tvName.setEnabled(editable);
        tvAge.setEnabled(editable);
        tvCourse.setEnabled(editable);
        tvUniversity.setEnabled(editable);

        if(editable){
            enableEditing(tvName);
            enableEditing(tvAge);
            enableEditing(tvCourse);
            enableEditing(tvUniversity);
        } else {
            disableEditing(tvName);
            disableEditing(tvAge);
            disableEditing(tvCourse);
            disableEditing(tvUniversity);
        }
    }

    private void enableEditing(EditText tv) {
        tv.setFocusable(true);
        tv.setFocusableInTouchMode(true);
        tv.setClickable(true);
        tv.setCursorVisible(true);
        tv.setBackgroundResource(R.drawable.edit_text_bg); // Show background when editable
    }

    private void disableEditing(EditText tv) {
        tv.setFocusable(false);
        tv.setFocusableInTouchMode(false);
        tv.setClickable(false);
        tv.setCursorVisible(false);
        tv.setBackgroundResource(R.drawable.edit_text_bg); // Keep background consistent
    }

    private void loadUserProfile() {
        db.collection("users").document(currentUser.getUid())
                .get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        String name = documentSnapshot.getString("name");
                        String age = documentSnapshot.getString("age");
                        String course = documentSnapshot.getString("course");
                        String university = documentSnapshot.getString("university");

                        if (name != null) tvName.setText(name);
                        if (age != null) tvAge.setText(age);
                        if (course != null) tvCourse.setText(course);
                        if (university != null) tvUniversity.setText(university);
                    }
                })
                .addOnFailureListener(e -> Toast.makeText(ProfileActivity.this, "Failed to load profile", Toast.LENGTH_SHORT).show());
    }

    private void saveUserProfile() {
        String name = tvName.getText().toString().trim();
        String age = tvAge.getText().toString().trim();
        String course = tvCourse.getText().toString().trim();
        String university = tvUniversity.getText().toString().trim();

        if (name.isEmpty() || age.isEmpty() || course.isEmpty() || university.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Object> profile = new HashMap<>();
        profile.put("name", name);
        profile.put("age", age);
        profile.put("course", course);
        profile.put("university", university);

        db.collection("users").document(currentUser.getUid())
                .set(profile)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(ProfileActivity.this, "Profile updated", Toast.LENGTH_SHORT).show();
                    setEditable(false);
                    editProfileButton.setVisibility(MaterialButton.VISIBLE);
                    saveProfileButton.setVisibility(MaterialButton.GONE);
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(ProfileActivity.this, "Failed to update profile", Toast.LENGTH_SHORT).show();
                });
    }
}
