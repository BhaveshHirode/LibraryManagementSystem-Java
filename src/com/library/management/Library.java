package com.library.management;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private final List<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void issueBook(int bookId) {
        for (Book book : books) {
            if (book.getId() == bookId && !book.isIssued()) {
                book.issue();
                System.out.println(" Book Issued Successfully.");
                return;
            }
        }
        System.out.println(" Book Not Found or Already Issued.");
    }

    public void returnBook(int bookId) {
        for (Book book : books) {
            if (book.getId() == bookId && book.isIssued()) {
                book.returnBook();
                System.out.println(" Book Returned Successfully.");
                return;
            }
        }
        System.out.println(" Book Not Found or Not Issued.");
    }

    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println(" No Books in the Library.");
        } else {
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }

    public void searchBookByTitle(String title) {
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println(" No Book Found with the Title \"" + title + "\".");
        }
    }

    public void searchBookByAuthor(String author) {
        boolean found = false;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println(" No Book Found by Author \"" + author + "\".");
        }
    }
}
