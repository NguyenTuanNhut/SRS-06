package com.example.model;

public class Course {
    private String code;
    private String name;
    private String level;
    private double price;
    private String description;
    private String instructor;
    private int duration;
    private boolean isFull;
    private int studentCount;

    public Course() {}

    public Course(String code, String name, String level, double price, String description, String instructor, int duration, boolean isFull, int studentCount) {
        this.code = code;
        this.name = name;
        this.level = level;
        this.price = price;
        this.description = description;
        this.instructor = instructor;
        this.duration = duration;
        this.isFull = isFull;
        this.studentCount = studentCount;
    }

    // Getters and Setters
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
    public boolean isFull() { return isFull; }
    public void setFull(boolean full) { isFull = full; }
    public int getStudentCount() { return studentCount; }
    public void setStudentCount(int studentCount) { this.studentCount = studentCount; }
}
