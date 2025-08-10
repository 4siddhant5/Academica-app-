 package com.siddhant.acadex;

public class Reminder {
    private String id;         // Firestore document ID
    private String title;
    private String description;
    private String dueDate;    // e.g., "2025-08-10"
    private String dueTime;    // e.g., "14:30"

    // Required empty constructor for Firestore
    public Reminder() {
    }

    public Reminder(String title, String description, String dueDate, String dueTime) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.dueTime = dueTime;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getDueTime() {
        return dueTime;
    }

    public void setDueTime(String dueTime) {
        this.dueTime = dueTime;
    }
}
