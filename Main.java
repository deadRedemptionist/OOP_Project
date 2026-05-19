package com.papei.library;

import com.papei.library.model.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean running = true;
        Library library = new Library();
        int choice;
        String code;
        String title;
        int year;
        String author;
        String ISBN;
        int volume;
        String fileType;
        double fileSize;
        int id;
        String name;
        String email;
        int loansLeft;
        LibraryItem foundItem;

        while (running) {
            System.out.println("=== University Library ===\n" +
                    "1. Προσθήκη υλικού βιβλιοθήκης\n" +
                    "2. Προσθήκη μέλους\n" +
                    "3. Αναζήτηση υλικού βιβλιοθήκης\n" +
                    "4. Δανεισμός υλικού βιβλιοθήκης\n" +
                    "5. Επιστροφή υλικού βιβλιοθήκης\n" +
                    "6. Εμφάνιση ενεργών δανεισμών\n" +
                    "7. Στατιστικά βιβλιοθήκης\n" +
                    "0. Έξοδος\n" +
                    "Επιλογή: ");

            choice = Integer.parseInt(input.nextLine());

            if (choice == 1) {
                System.out.println("1. Βιβλίο\n 2. Περιοδικό\n 3. Ψηφιακό βιβλίο\n Επιλογή: ");
                choice = Integer.parseInt(input.nextLine());

                if (choice != 1 && choice != 2 && choice != 3) {
                    System.out.println("Invalid");
                    continue;
                }

                code = library.getCodeInput();
                title = library.getTitleInput();
                year = library.getYearInput();
                if (choice == 1) {
                    author = library.getAuthorInput();
                    ISBN = library.getISBNInput();

                    library.addBook(code, title, year, author, ISBN);
                }

                else if (choice == 2) {
                    volume = library.getVolumeInput();

                    library.addMagazine(code, title, year, volume);
                }

                else {
                    fileSize = library.getFileSizeInput();
                    fileType = library.getFileTypeInput();

                    library.addDigitalBook(code, title, year, fileSize, fileType);
                }

            }

            else if (choice == 2) {
                id = library.getIdInput();
                name = library.getNameInput();
                email = library.getEmailInput();
                loansLeft = library.getLoansLeft();

                library.addMember(id, name, email, loansLeft);
            }

            else if (choice == 3) {
                code = library.getCodeInput();
                foundItem = library.findItemByCode(code);
                if (foundItem != null) {
                    System.out.println("Code: " + foundItem.getCode());
                    System.out.println("Title: " + foundItem.getTitle());
                    System.out.println("Year: " + foundItem.getYear());

                    if (foundItem.getIsAvailable()) {
                        System.out.println("Available: Yes");
                    }
                    else {
                        System.out.println("Available: No");
                    }

                    if (foundItem instanceof com.papei.library.model.Book) {
                        System.out.println("Author: " + ((Book) foundItem).getAuthor());
                        System.out.println("ISBN: " + ((Book) foundItem).getISBN());
                    }

                    else if (foundItem instanceof com.papei.library.model.Magazine) {
                        System.out.println("Volume: " + ((Magazine) foundItem).getVolume());
                    }

                    else {
                        System.out.println("File size: " + ((DigitalBook) foundItem).getFileSize());
                        System.out.println("File type: " + ((DigitalBook) foundItem).getFileType());
                    }
                }
                else {
                    System.out.println("Item not found");
                }
            }

            else if (choice == 4) {
                id = library.getIdInput();
                code = library.getCodeInput();

                library.processLoan(id, code);
            }

            else if (choice == 5) {
                code = library.getCodeInput();

                library.processReturn(code);
            }

            else if (choice == 6) {
                library.showAllLoans();
            }
            else if (choice == 7) {
                System.out.println("Number of items: " + library.getTotalItems());
                System.out.println("Number of members: " + library.getTotalMembers());
                System.out.println("Number of active loans: " + library.getActiveLoansCount());
            }

            else if (choice == 0) {
                running = false;
            }
        }
    }
}
