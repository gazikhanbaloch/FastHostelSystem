package com.fasthostel.models;

public class Student {
    private int studentId;
    private String name;
    private String rollNumber;
    private String email;
    private String phone;
    private String password;
    private String department;
    private int semester;

    public Student() {}

    public Student(int studentId, String name, String rollNumber,
                   String email, String phone, String password,
                   String department, int semester) {
        this.studentId  = studentId;
        this.name       = name;
        this.rollNumber = rollNumber;
        this.email      = email;
        this.phone      = phone;
        this.password   = password;
        this.department = department;
        this.semester   = semester;
    }

    public int getStudentId()            { return studentId; }
    public void setStudentId(int id)     { this.studentId = id; }
    public String getName()              { return name; }
    public void setName(String name)     { this.name = name; }
    public String getRollNumber()        { return rollNumber; }
    public void setRollNumber(String r)  { this.rollNumber = r; }
    public String getEmail()             { return email; }
    public void setEmail(String e)       { this.email = e; }
    public String getPhone()             { return phone; }
    public void setPhone(String p)       { this.phone = p; }
    public String getPassword()          { return password; }
    public void setPassword(String pw)   { this.password = pw; }
    public String getDepartment()        { return department; }
    public void setDepartment(String d)  { this.department = d; }
    public int getSemester()             { return semester; }
    public void setSemester(int s)       { this.semester = s; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %-20s | Roll: %-15s | Dept: %-5s | Sem: %d",
                studentId, name, rollNumber, department, semester);
    }
}