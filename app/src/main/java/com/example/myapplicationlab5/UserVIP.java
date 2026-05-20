package com.example.myapplicationlab5;

public class UserVIP extends User {
    public String vipLevel;
    public double discountRate;

    public UserVIP(String name, String sex, String age, String vipLevel, double discountRate) {
        super(name, sex, age);
        this.vipLevel = vipLevel;
        this.discountRate = discountRate;
    }

    public void displayProfile() {}
}
