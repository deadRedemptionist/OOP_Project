package com.papei.library.model;

import com.papei.library.model.LibraryItem;
import com.papei.library.model.Member;
import com.papei.library.model.Loan;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Library {
    private List<LibraryItem> items;
    private List<Member> members;
    private List<Loan> loans;

    Scanner input = new Scanner(System.in);

    // Constructor
    public Library() {
        this.items = new ArrayList<>();
        this.members = new ArrayList<>();
        this.loans = new ArrayList<>();
    }

    // Methods for addition

    public void addBook(String a_code, String a_title, int a_year, String a_author, String a_ISBN) {
        items.add(new Book(a_code, a_title, a_year, a_author, a_ISBN));
        System.out.println("Successfully added.");
    }

    public void addMagazine(String a_code, String a_title, int a_year, int a_volume) {
        items.add(new Magazine(a_code, a_title, a_year, a_volume));
        System.out.println("Successfully added.");
    }

    public void addDigitalBook(String a_code, String a_title, int a_year, double a_fileSize, String a_fileType) {
        items.add(new DigitalBook(a_code, a_title, a_year, a_fileSize, a_fileType));
        System.out.println("Successfully added.");
    }

    public void addMember(int a_id, String a_name, String a_email, int a_loansLeft) {
        members.add(new Member(a_id, a_name, a_email, a_loansLeft));
        System.out.println("Successfully added.");
    }

    // Search Methods
    public Member findMemberById(int a_id) {
        for (Member current : members) {
            if (current.getId() == a_id) {
                return current;
            }
        }
        return null;
    }

    public LibraryItem findItemByCode(String a_code) {
        for (LibraryItem current : items) {
            if (current.getCode().equals(a_code)) {
                return current;
            }
        }
        return null;
    }

    public Member findMemberWhoHasLoanedItem(LibraryItem a_item) {
        for (Loan loan : loans) {
            if (loan.getItem() == a_item) {
                return loan.getMember();
            }
        }
        return null;
    }

    // Loan Logic:
    public void processLoan(int a_memberId, String a_itemCode) {
        LibraryItem item = findItemByCode(a_itemCode);
        Member member = findMemberById(a_memberId);

        if (item != null && member != null) {
            if (item.borrowTo(member, item)) {
                loans.add(new Loan(member, item));
                System.out.println("Loan Successful");
            }
        }
        else {
            System.out.println("Item or member does not exist");
        }
    }

    public void processReturn(String a_itemCode) {
        LibraryItem item = findItemByCode(a_itemCode);
        Member member = findMemberWhoHasLoanedItem(item);

        if (item != null && member != null) {
            if (item.returnFrom(member, item)) {
                loans.removeIf(loan -> loan.getItem() == item);
                System.out.println("Return Successful");
            }
        }
        else {
            System.out.println("Item is not currently loaned out");
        }
    }

    // Getters for Library info:
    public int getTotalItems() {
        return items.size();
    }

    public int getTotalMembers() {
        return members.size();
    }

    public int getActiveLoansCount() {
        return loans.size();
    }

    public void showAllLoans() {
        for (Member member : members) {
            for (Loan loan : loans) {
                if (loan.getMember() == member) {
                    System.out.println("Member ID: " + member.getId() + " has loaned item with code: " + loan.getItem().getCode());
                }
            }
        }
    }

    // Helper functions to get arguments from user:

    public String getCodeInput() {
        System.out.println("Enter code: ");
        return input.nextLine();
    }

    public String getTitleInput() {
        System.out.println("Enter title: ");
        return input.nextLine();
    }

    public int getYearInput() {
        System.out.println("Enter year: ");
        return Integer.parseInt(input.nextLine());
    }

    public String getAuthorInput() {
        System.out.println("Enter author: ");
        return input.nextLine();
    }

    public String getISBNInput() {
        System.out.println("Enter ISBN: ");
        return input.nextLine();
    }

    public int getVolumeInput() {
        System.out.println("Enter Volume: ");
        return Integer.parseInt(input.nextLine());
    }

    public double getFileSizeInput() {
        System.out.println("Enter file size: ");
        return Double.parseDouble(input.nextLine());
    }

    public String getFileTypeInput() {
        System.out.println("Enter file type: ");
        return input.nextLine();
    }

    public int getIdInput() {
        System.out.println("Enter member ID: ");
        return Integer.parseInt(input.nextLine());
    }

    public String getNameInput() {
        System.out.println("Enter name: ");
        return input.nextLine();
    }

    public String getEmailInput() {
        System.out.println("Enter email: ");
        return input.nextLine();
    }

    public int getLoansLeft() {
        System.out.println("Enter loans left: ");
        return Integer.parseInt(input.nextLine());
    }
}
