package com.fasthostel.models;

import java.sql.Date;

public class Complaint {
    private int complaintId;
    private int studentId;
    private String title;
    private String description;
    private String status;
    private Date submittedDate;
    private String studentName;

    public Complaint() {}

    public Complaint(int complaintId, int studentId, String title,
                     String description, String status, Date submittedDate) {
        this.complaintId   = complaintId;
        this.studentId     = studentId;
        this.title         = title;
        this.description   = description;
        this.status        = status;
        this.submittedDate = submittedDate;
    }

    public int getComplaintId()             { return complaintId; }
    public void setComplaintId(int id)      { this.complaintId = id; }
    public int getStudentId()               { return studentId; }
    public void setStudentId(int id)        { this.studentId = id; }
    public String getTitle()                { return title; }
    public void setTitle(String t)          { this.title = t; }
    public String getDescription()          { return description; }
    public void setDescription(String d)    { this.description = d; }
    public String getStatus()               { return status; }
    public void setStatus(String s)         { this.status = s; }
    public Date getSubmittedDate()          { return submittedDate; }
    public void setSubmittedDate(Date d)    { this.submittedDate = d; }
    public String getStudentName()          { return studentName; }
    public void setStudentName(String n)    { this.studentName = n; }

    @Override
    public String toString() {
        return String.format("ID: %d | Student: %-20s | Title: %-30s | Status: %-10s | Date: %s",
                complaintId, studentName, title, status, submittedDate);
    }
}