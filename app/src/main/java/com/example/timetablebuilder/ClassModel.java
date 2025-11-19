package com.example.timetablebuilder;

public class ClassModel {
    private String subject, startTime, endTime, teacher, room, day;

    public ClassModel() { }

    public ClassModel(String subject, String startTime, String endTime, String teacher, String room, String day) {
        this.subject = subject;
        this.startTime = startTime;
        this.endTime = endTime;
        this.teacher = teacher;
        this.room = room;
        this.day = day;
    }

    // Getters
    public String getSubject() { return subject; }
    public String getStartTime() { return startTime; }
    public String getEndTime() { return endTime; }
    public String getTeacher() { return teacher; }
    public String getRoom() { return room; }
    public String getDay() { return day; }
}
