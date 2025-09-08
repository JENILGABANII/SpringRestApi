package com.api.book.SpringRestApi.Services;

import com.api.book.SpringRestApi.Entities.Book;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class BookService {


    private static List<Book> list = new ArrayList<>();

    static {
        list.add(new Book(12, "java complete refrence", "jack"));
        list.add(new Book(13, "Head first to java", "xyz"));
        list.add(new Book(14, "Thing in java", "abc"));
    }


    // Get all books
    public List<Book> getBooks() {
        return list;
    }

    // Get single book by id
    public Book getBook(int id) {
        return list.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
    }

    //adding the book
    public Book addBook(Book b) {
        list.add(b);
        return b;
    }

    //FOR DELETING THE BOOK//
    public void deleteBook(int bid) {
        list.removeIf(book -> book.getId() == bid);
    }

    //UPDATE THE BOOK//
    public Book updateBook(Book book, int bookId) {
        Optional<Book> optionalBook = list.stream().filter(b -> b.getId() == bookId).findFirst();
        if (optionalBook.isPresent()) {
            Book existingBook = optionalBook.get();
            existingBook.setTitle(book.getTitle());
            existingBook.setAuthor(book.getAuthor());

            return existingBook;
        }
        return book;
    }
}