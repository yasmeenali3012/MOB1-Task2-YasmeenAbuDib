package com.example.affirmations;

public class Affirmation {

    private int image;
    private String text;

    public Affirmation(int image, String text) {
        this.image = image;
        this.text = text;
    }

    public int getImage() {
        return image;
    }

    public String getText() {
        return text;
    }
}