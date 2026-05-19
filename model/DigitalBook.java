package com.papei.library.model;

public class DigitalBook extends LibraryItem{
    private double fileSize;
    private String fileType;

    // Constructor. Calls parent constructor and also sets exclusive data.

    public DigitalBook(String a_code, String a_title, int a_year, double a_fileSize, String a_fileType) {
        super(a_code, a_title, a_year);
        this.setFileSize(1);
        this.setFileType("No File Type");

        this.setFileSize(a_fileSize);
        this.setFileType(a_fileType);
    }

    // Getters:
    public double getFileSize() {
        return fileSize;
    }

    public String getFileType() {
        return fileType;
    }

    // Setters:
    public void setFileSize(double a_fileSize) {
        if (a_fileSize > 0) {
            this.fileSize = a_fileSize;
        }
        else {
            System.out.println("Invalid file size: file size must be positive, default value added");
        }
    }

    public void setFileType(String a_fileType) {
        if (!a_fileType.isEmpty()) {
            this.fileType = a_fileType;
        }
        else {
            System.out.println("Invalid file type: file type cannot be null, default value added");
        }
    }

    @Override
    public String getDescription() {
        return "Code: "+ this.getCode() + "\nTitle: " + this.getTitle() + "\nYear: " + this.getYear() + "\nFile Size: " + this.getFileSize() + "\nFile Type: " + this.getFileType();
    }

}
