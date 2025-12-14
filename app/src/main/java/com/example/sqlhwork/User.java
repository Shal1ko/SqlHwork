package com.example.sqlhwork;

public class User {
    private String name, phoneNumber;
    private long ID;

    public User(long ID, String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.ID = ID;
    }

    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
