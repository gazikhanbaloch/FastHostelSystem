package com.fasthostel.models;

public class Admin {
    private int adminId;
    private String username;
    private String password;
    private String name;

    public Admin() {}

    public Admin(int adminId, String username, String password, String name) {
        this.adminId  = adminId;
        this.username = username;
        this.password = password;
        this.name     = name;
    }

    public int getAdminId()            { return adminId; }
    public void setAdminId(int id)     { this.adminId = id; }
    public String getUsername()        { return username; }
    public void setUsername(String u)  { this.username = u; }
    public String getPassword()        { return password; }
    public void setPassword(String p)  { this.password = p; }
    public String getName()            { return name; }
    public void setName(String n)      { this.name = n; }

    @Override
    public String toString() {
        return String.format("ID: %d | Username: %-15s | Name: %s",
                adminId, username, name);
    }
}