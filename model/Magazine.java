package com.papei.library.model;

public class Magazine extends LibraryItem{
    private int volume;

    // Constructor, handles setter error with default values.
    public Magazine(String a_code, String a_title, int a_year, int a_volume) {
        super(a_code, a_title, a_year);
        this.volume = 0;

        this.setVolume(a_volume);
    }

    // Getter:
    public int getVolume() {
        return volume;
    }

    // Setter:
    public void setVolume(int a_volume) {
        if (a_volume > 0) {
            this.volume = a_volume;
        }
        else {
            System.out.println("Invalid volume: volume must be positive, default value added");
        }
    }

    @Override
    public String getDescription() {
        return "Code: "+ this.getCode() + "\nTitle: " + this.getTitle() + "\nYear: " + this.getYear() + "\nVolume: " + this.getVolume();
    }

}
