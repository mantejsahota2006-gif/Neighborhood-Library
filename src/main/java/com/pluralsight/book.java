package com.pluralsight;
import java.util.Scanner;
public class book {

    static class Book {
        int id;
        String isbn;
        String title;
        boolean isCheckedOut;
        String checkedOutTo;

        public Book(int id, String isbn, String title) {
            this.id = id;
            this.isbn = isbn;
            this.title = title;
            this.isCheckedOut = false;
            this.checkedOutTo = "";

        }

        public void checkOut(String name) {
            isCheckedOut = true;
            checkedOutTo = name;
        }


        public void checkIn() {
            isCheckedOut = false;
            checkedOutTo = "";
        }
    }

    public class BookStore {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            Book[] books = new Book[20];


            for (int i = 0; i < books.length; i++) {
                books[i] = new Book(i + 1, "ISBN" + (1000 + i), "Book " + (i + 1));
            }

            boolean running = true;

            while (running) {
                System.out.println("\n--- Book Store ---");
                System.out.println("1. Show Available Books");
                System.out.println("2. Show Checked Out Books");
                System.out.println("3. Exit");
                System.out.print("Choose: ");
                String choice = input.nextLine();


                if (choice.equals("1")) {
                    System.out.println("\nAvailable Books:");
                    for (Book b : books) {
                        if (!b.isCheckedOut) {
                            System.out.println(b.id + ". " + b.title + " (" + b.isbn + ")");
                        }
                    }

                    System.out.print("\nEnter book ID to check out (or X to go back): ");
                    String pick = input.nextLine();
                    if (pick.equalsIgnoreCase("X")) continue;

                    try {
                        int id = Integer.parseInt(pick);


                        if (id > 0 && id <= books.length && !books[id - 1].isCheckedOut) {
                            System.out.print("Enter your name: ");
                            String name = input.nextLine();
                            books[id - 1].checkOut(name);
                            System.out.println("You checked out " + books[id - 1].title);
                        } else {
                            System.out.println("Invalid choice.");
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid input.");
                    }


                } else if (choice.equals("2")) {
                    System.out.println("\nChecked Out Books:");
                    for (Book b : books) {
                        if (b.isCheckedOut) {
                            System.out.println(b.id + ". " + b.title + " (" + b.isbn + ") - " + b.checkedOutTo);
                        }
                    }

                    System.out.print("\nEnter book ID to check in (or X to go back): ");
                    String pick = input.nextLine();
                    if (pick.equalsIgnoreCase("X")) continue;

                    try {
                        int id = Integer.parseInt(pick);


                        if (id > 0 && id <= books.length && books[id - 1].isCheckedOut) {
                            books[id - 1].checkIn();
                            System.out.println("Book checked in successfully.");
                        } else {
                            System.out.println("Invalid choice.");
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid input.");
                    }


                } else if (choice.equals("3")) {
                    running = false;
                    System.out.println("Goodbye!");
                } else {
                    System.out.println("Invalid option.");
                }
            }

            input.close();
        }
    }
}
