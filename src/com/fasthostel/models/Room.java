package com.fasthostel.models;

public class Room {
    private int roomId;
    private String roomNumber;
    private String roomType;
    private int capacity;
    private int occupied;
    private double feePerMonth;
    private String status;

    public Room() {}

    public Room(int roomId, String roomNumber, String roomType,
                int capacity, int occupied, double feePerMonth, String status) {
        this.roomId      = roomId;
        this.roomNumber  = roomNumber;
        this.roomType    = roomType;
        this.capacity    = capacity;
        this.occupied    = occupied;
        this.feePerMonth = feePerMonth;
        this.status      = status;
    }

    public int getRoomId()                { return roomId; }
    public void setRoomId(int id)         { this.roomId = id; }
    public String getRoomNumber()         { return roomNumber; }
    public void setRoomNumber(String r)   { this.roomNumber = r; }
    public String getRoomType()           { return roomType; }
    public void setRoomType(String t)     { this.roomType = t; }
    public int getCapacity()              { return capacity; }
    public void setCapacity(int c)        { this.capacity = c; }
    public int getOccupied()              { return occupied; }
    public void setOccupied(int o)        { this.occupied = o; }
    public double getFeePerMonth()        { return feePerMonth; }
    public void setFeePerMonth(double f)  { this.feePerMonth = f; }
    public String getStatus()             { return status; }
    public void setStatus(String s)       { this.status = s; }

    @Override
    public String toString() {
        return String.format("ID: %d | Room: %-5s | Type: %-8s | Capacity: %d | Occupied: %d | Fee: %.0f/month | Status: %s",
                roomId, roomNumber, roomType, capacity, occupied, feePerMonth, status);
    }
}