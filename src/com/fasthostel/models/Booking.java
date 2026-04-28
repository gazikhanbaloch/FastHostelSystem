package com.fasthostel.models;

import java.sql.Date;

public class Booking {
    private int bookingId;
    private int studentId;
    private int roomId;
    private Date bookingDate;
    private Date checkIn;
    private Date checkOut;
    private String status;
    private String studentName;
    private String roomNumber;

    public Booking() {}

    public Booking(int bookingId, int studentId, int roomId,
                   Date bookingDate, Date checkIn, Date checkOut, String status) {
        this.bookingId   = bookingId;
        this.studentId   = studentId;
        this.roomId      = roomId;
        this.bookingDate = bookingDate;
        this.checkIn     = checkIn;
        this.checkOut    = checkOut;
        this.status      = status;
    }

    public int getBookingId()              { return bookingId; }
    public void setBookingId(int id)       { this.bookingId = id; }
    public int getStudentId()              { return studentId; }
    public void setStudentId(int id)       { this.studentId = id; }
    public int getRoomId()                 { return roomId; }
    public void setRoomId(int id)          { this.roomId = id; }
    public Date getBookingDate()           { return bookingDate; }
    public void setBookingDate(Date d)     { this.bookingDate = d; }
    public Date getCheckIn()               { return checkIn; }
    public void setCheckIn(Date d)         { this.checkIn = d; }
    public Date getCheckOut()              { return checkOut; }
    public void setCheckOut(Date d)        { this.checkOut = d; }
    public String getStatus()              { return status; }
    public void setStatus(String s)        { this.status = s; }
    public String getStudentName()         { return studentName; }
    public void setStudentName(String n)   { this.studentName = n; }
    public String getRoomNumber()          { return roomNumber; }
    public void setRoomNumber(String r)    { this.roomNumber = r; }

    @Override
    public String toString() {
        return String.format("ID: %d | Student: %-20s | Room: %-5s | Check-in: %s | Check-out: %s | Status: %s",
                bookingId, studentName, roomNumber, checkIn, checkOut, status);
    }
}