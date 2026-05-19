package com.papei.library.model;

public class Book extends LibraryItem{
    private String author;
    private String ISBN;

    // Constructor, handles setter error with default values.
    public Book(String a_code, String a_title, int a_year, String a_author, String a_ISBN) {
        super(a_code, a_title, a_year);
        this.setAuthor("No Author");
        this.setISBN("No ISBN");

        this.setAuthor(a_author);
        this.setISBN(a_ISBN);
    }


    // Getters:
    public String getAuthor() {
        return author;
    }

    public String getISBN() {
        return ISBN;
    }

    // Setters:
    public void setAuthor(String a_author) {
        if (!a_author.isEmpty()) {
            this.author = a_author;
        }
        else {
            System.out.println("Invalid author: author cannot be null, default value added");
        }
    }

    public void setISBN(String a_ISBN) {
        if (!a_ISBN.isEmpty()) {
            this.ISBN = a_ISBN;
        }
        else {
            System.out.println("Invalid ISBN: ISBN cannot be null, default value added");
        }
    }

    @Override
    public String getDescription() {
        return "Code: "+ this.getCode() + "\nTitle: " + this.getTitle() + "\nYear: " + this.getYear() + "\nAuthor: " + this.getAuthor() + "\nISBN: " + this.getISBN();
    }
}
