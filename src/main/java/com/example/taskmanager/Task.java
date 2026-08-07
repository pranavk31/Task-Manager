package com.example.taskmanager;

public class Task {
    private int id;
    private String title;

    // This EXACT empty constructor MUST exist for Spring to accept data
    public Task() {
    }

    public Task(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}