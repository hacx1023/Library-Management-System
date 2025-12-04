package com.library.gui;

import javax.swing.*;
import java.awt.*;
import com.library.service.BookService;
import com.library.model.Book;

public class Dashboard extends JFrame {

    public Dashboard() {
        setTitle("Library Dashboard");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] columns = {"ID", "Title", "Author", "Quantity"};
        java.util.List<Book> bookList = BookService.getAllBooks();

        String[][] data = new String[bookList.size()][4];
        for (int i = 0; i < bookList.size(); i++) {
            Book b = bookList.get(i);
            data[i][0] = String.valueOf(b.getId());
            data[i][1] = b.getTitle();
            data[i][2] = b.getAuthor();
            data[i][3] = String.valueOf(b.getQuantity());
        }

        JTable table = new JTable(data, columns);
        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);
        setVisible(true);
    }
}
