package org.example;

import org.example.repository.BookRepository;

import java.util.ArrayList;

public class Library {
    private final ArrayList<Book> books;
    private final BookRepository bookRepository;

    public Library(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
        books = new ArrayList<>(this.bookRepository.findAll());
    }

    public void addBook(Book book) {
        books.add(book);
        if(bookRepository != null){
            bookRepository.save(book);
        }
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public void showBooksTable() {
        if (books.isEmpty()) {
            System.out.println("Library is empty.");
            return;
        }

        System.out.printf("%-25s %-25s %-15s %-25s %-15s %-15s%n",
                "Title", "Author", "Type", "Series", "Format", "Status");

        System.out.println("----------------------------------------------------------------------------------------------------------------");

        for (Book book : books) {
            System.out.printf("%-25s %-25s %-15s %-25s %-15s %-15s%n",
                    book.getTitle(),
                    book.getAuthor(),
                    book.getType(),
                    book.getSeriesInfo(),
                    book.getFormat(),
                    book.getStatus());
        }
    }
}