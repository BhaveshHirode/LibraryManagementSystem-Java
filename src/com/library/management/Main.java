package com.library.management;

import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        System.out.println("=====================================");
        System.out.println("       WELCOME TO THE LIBRARY        ");
        System.out.println("=====================================");

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        System.out.println("Date & Time: " + now.format(formatter));

        Scanner scanner = new Scanner(System.in);
        System.out.print(" Please Enter Your Name: ");
        String userName = scanner.nextLine();
        System.out.println(" Hello, " + userName + "! Enjoy your reading experience.\n");


        library.addBook(new Book(101, "JAVA", "James Gosling"));
        library.addBook(new Book(102, "C Programming", "Dennis Ritchie"));
        library.addBook(new Book(103, "C++", "Bjarne Stroustrup"));
        library.addBook(new Book(104, "Python", "Guido van Rossum"));
        library.addBook(new Book(105, "SQL", "Donald D. Chamberlin and Raymond F. Boyce"));

        int choice;

        do {
            System.out.println("=======  Library Menu =======");
            System.out.println("1. Show All Books");
            System.out.println("2. Issue a Book");
            System.out.println("3. Return a Book");
            System.out.println("4. Search Book by Title");
            System.out.println("5. Search Book by Author");
            System.out.println("6. Exit");
            System.out.print(" Enter Your Choice: ");

            while (!scanner.hasNextInt()) {
                System.out.print(" Invalid input. Please enter a number: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    library.showAllBooks();
                    break;
                case 2:
                    System.out.print(" Enter Book ID to Issue: ");
                    int issueId = scanner.nextInt();
                    scanner.nextLine();
                    library.issueBook(issueId);
                    break;
                case 3:
                    System.out.print(" Enter Book ID to Return: ");
                    int returnId = scanner.nextInt();
                    scanner.nextLine();
                    library.returnBook(returnId);
                    break;
                case 4:
                    System.out.print(" Enter Book Title to Search: ");
                    String title = scanner.nextLine();
                    library.searchBookByTitle(title);
                    break;
                case 5:
                    System.out.print(" Enter Author Name to Search: ");
                    String author = scanner.nextLine();
                    library.searchBookByAuthor(author);
                    break;
                case 6:
                    System.out.println(" Goodbye, " + userName + "! Thanks for using the Library System.");
                    break;
                default:
                    System.out.println(" Invalid choice. Please try again.");
            }

            System.out.println();

        } while (choice != 6);

        scanner.close();
    }
}
