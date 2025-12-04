package com.library.db;

import com.library.model.Book;
import java.util.ArrayList;

public class Database {
    public static ArrayList<Book> books = new ArrayList<>();

    static {
        books.add(new Book(1, "Rich Dad Poor Dad", "Robert Kiyosaki", 10));
        books.add(new Book(2, "Atomic Habits", "James Clear", 5));
        books.add(new Book(3, "Think and Grow Rich", "Napoleon Hill", 3));
    }
}
