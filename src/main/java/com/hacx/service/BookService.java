package com.hacx.service;

import com.hacx.db.Database;
import com.hacx.model.Book;
import java.util.List;

public class BookService {

    public static List<Book> getAllBooks() {
        return Database.books;
    }

    public static void addBook(Book book) {
        Database.books.add(book);
    }
}
