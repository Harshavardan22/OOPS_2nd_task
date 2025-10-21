package com.oops;

public class Library {
    private Book[] books;
    private int count;

    public Library(int size) {
        books = new Book[size];
        count = 0;
    }

    public void addBook(Book book) {
        if (count < books.length) {
            books[count++] = book;
            System.out.println("Book added successfully!");
        } else {
            System.out.println("Library is full!");
        }
    }

    public void removeBook(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookID() == id) {
                books[i] = books[count - 1];
                books[count - 1] = null;
                count--;
                System.out.println("Book removed successfully!");
                return;
            }
        }
        System.out.println("Book not found!");
    }
    
    public void searchBook(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookID() == id) {
                System.out.println("Book Found:");
                books[i].displayInfo();
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public void displayBooks() {
        if (count == 0) {
            System.out.println("No books available in the library.");
        } else {
            System.out.println("Library Books:");
            for (int i = 0; i < count; i++) {
                books[i].displayInfo();
            }
        }
    }
}
