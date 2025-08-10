package com.siddhant.acadex;

public class TimetableEntry {
    private String id;
    private String subject;
    private String day;
    private String startTime;
    private String endTime;

    public TimetableEntry() {}

    public TimetableEntry(String id, String subject, String day, String startTime, String endTime) {
        this.id = id;
        this.subject = subject;
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    // ✅ Getter & Setter for ID
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    // ✅ Getters
    public String getSubject() {
        return subject;
    }

    public String getDay() {
        return day;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }
}
