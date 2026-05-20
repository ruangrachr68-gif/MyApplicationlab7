package com.example.myapplicationlab5;
import java.util.ArrayList;
import java.util.List;

public class CheckListNote extends Note {
    public List<String> list = new ArrayList<>(); // ตาม Diagram

    public CheckListNote(String title, String content, String createdDate) {
        super(title, content, createdDate);
    }

    @Override
    public void getSummary() {}

    public void addItem(String item) { list.add(item); }
    public void removeItem(int index) { list.remove(index); }
    public float getCompletionPercentage() { return 0; }
}
