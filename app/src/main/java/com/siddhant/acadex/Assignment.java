package com.siddhant.acadex;

public class Assignment {
    private String id;
    private String subject;
    private String title;
    private String description;
    private String dueDate;
    private String status; // "Pending" or "Submitted"

    public Assignment() {} // Needed for Firestore

    public Assignment(String id, String subject, String title, String description, String dueDate, String status) {
        this.id = id;
        this.subject = subject;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.status = status;
    }

    public String getId() { return id; }
    public String getSubject() { return subject; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getDueDate() { return dueDate; }
    public String getStatus() { return status; }

    public void setId(String id) { this.id = id; }
    public void setSubject(String subject) { this.subject = subject; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    public void setStatus(String status) { this.status = status; }
}
