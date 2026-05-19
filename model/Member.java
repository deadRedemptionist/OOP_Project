package com.papei.library.model;

public class Member {
    private int id;
    private String name;
    private String email;
    private int loansLeft;

    //Constructor with default values for invalid inputs:
    public Member(int a_id, String a_name, String a_email, int a_loansLeft) {
        this.id = 0;
        this.name = "Unknown";
        this.email = "Unknown";
        this.loansLeft = 0;

        this.setId(a_id);
        this.setName(a_name);
        this.setEmail(a_email);
        this.setLoansLeft(a_loansLeft);
    }

    // Getters:
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getLoansLeft() {
        return loansLeft;
    }

    // Setters:

    public void setId(int a_id) {
        if (a_id > 0) {
            this.id = a_id;
        }
        else {
            System.out.println("Invalid ID: ID must be positive");
        }
    }

    public void setName(String a_name) {
        if (!a_name.isEmpty()) {
            this.name = a_name;
        }
        else {
            System.out.println("Invalid name: name must not be null, default value added");
        }
    }

    public void setEmail(String a_email) {
        if (a_email.contains("@")) {
            this.email = a_email;
        }
        else {
            System.out.println("Invalid email: email must contain @, default value added");
        }
    }

    public void setLoansLeft(int a_loansLeft) {
        if (a_loansLeft >= 0) {
            this.loansLeft = a_loansLeft;
        }
        else {
            System.out.println("Invalid loansLeft: loansLeft must be non-negative, default value added");
        }
    }
}
