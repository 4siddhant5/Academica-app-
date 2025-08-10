package com.siddhant.acadex;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class CareerTipsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    CareerTipsAdapter adapter;
    List<CareerTip> tipList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_career_tips);

        // Toolbar setup with back arrow
        Toolbar toolbar = findViewById(R.id.careerTipsToolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Show back arrow
            getSupportActionBar().setDisplayShowTitleEnabled(true);
        }

        // Handle back arrow click
        toolbar.setNavigationOnClickListener(v -> finish());

        // RecyclerView and adapter setup
        recyclerView = findViewById(R.id.tipsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        tipList = new ArrayList<>();
        tipList.add(new CareerTip("How to Build a Resume", "Learn how to make your resume stand out to recruiters.", "https://zety.com/resume-tips"));
        tipList.add(new CareerTip("Top Programming Languages in 2025", "Find out which programming languages are trending now.", "https://www.geeksforgeeks.org/top-programming-languages-to-learn-in-2025/"));
        tipList.add(new CareerTip("Internship Hacks", "Strategies to land your dream internship.", "https://internshala.com/internship-tips"));
        tipList.add(new CareerTip("LinkedIn Profile Tips", "Optimize your profile to get more visibility.", "https://www.linkedin.com/help/linkedin/answer/a507663"));
        tipList.add(new CareerTip("Free Courses", "Best free online courses to level up.", "https://www.classcentral.com/"));

        adapter = new CareerTipsAdapter(this, tipList);
        recyclerView.setAdapter(adapter);
    }
}
