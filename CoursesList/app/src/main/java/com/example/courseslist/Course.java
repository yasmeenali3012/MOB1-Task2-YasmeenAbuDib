package com.example.courseslist;

public class Course {

    private int image;
    private String name;
    private int count;

    public Course(int image, String name, int count) {
        this.image = image;
        this.name = name;
        this.count = count;
    }

    public int getImage() {
        return image;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }
}