package com.example.myapplicationlab5;

public class TextNote extends Note {
    public String little; // ตาม Diagram

    public TextNote(String title, String content, String createdDate, String little) {
        super(title, content, createdDate);
        this.little = little;
    }

    @Override
    public void getSummary() {
        // พ่นข้อมูลออกมา
    }
}
