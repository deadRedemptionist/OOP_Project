package com.papei.library.model;

import com.papei.library.contracts.Borrowable;

import java.time.Year;

public abstract class LibraryItem implements Borrowable {
    private String code;
    private String title;
    private int year;
    private boolean isAvailable;

    // Constructor, with default values
    public LibraryItem(String a_code, String a_title, int a_year) {
        this.code = "Unknown";
        this.title = "Unknown";
        this.year = 1983;
        this.isAvailable = true;

        this.setCode(a_code);
        this.setTitle(a_title);
        this.setYear(a_year);
    }

    // Getters:
    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }

    // Setters:
    public void setCode(String a_code) {
        if (!a_code.isEmpty()) {
            this.code = a_code;
        }
        else {
            System.out.println("Invalid code: code cannot be null");
        }
    }

    public void setTitle(String a_title) {
        if (!a_title.isEmpty()) {
            this.title = a_title;
        }
        else {
            System.out.println("Invalid title: title cannot be null");
        }
    }

    public void setYear(int a_year) {
        if (a_year > 0 && a_year <= Year.now().getValue()) {
            this.year = a_year;
        }
        else {
            System.out.println("Invalid year");
        }
    }

    public void setIsAvailable (boolean a_isAvailable) {
        this.isAvailable = a_isAvailable;
    }

    public abstract String getDescription();
}
