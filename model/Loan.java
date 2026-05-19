package com.papei.library.model;

public class Loan {
    private Member member;
    private LibraryItem item;

    // Constructor
    public Loan(Member a_member, LibraryItem a_item) {
        this.setMember(a_member);
        this.setItem(a_item);
    }

    // Getters
    public Member getMember() {
        return member;
    }

    public LibraryItem getItem() {
        return item;
    }

    // Setters
    public void setMember(Member a_member) {
        this.member = a_member;
    }

    public void setItem(LibraryItem a_item) {
        this.item = a_item;
    }
}
