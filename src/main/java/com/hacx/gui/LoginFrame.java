package com.library.gui;

import javax.swing.*;
import java.awt.*;
import com.library.service.UserService;

public class LoginFrame extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public LoginFrame() {
        setTitle("Library Management - Login");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JPanel panel = new JPanel();
        panel.setBackground(Colors.LIGHT);
        panel.setBounds(0, 0, 400, 350);
        panel.setLayout(null);
        add(panel);

        JLabel title = new JLabel("Library Login");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBounds(110, 20, 300, 40);
        title.setForeground(Colors.DARK);
        panel.add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 100, 100, 25);
        panel.add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(150, 100, 180, 25);
        panel.add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 150, 100, 25);
        panel.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 150, 180, 25);
        panel.add(passwordField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(140, 220, 100, 35);
        loginBtn.setBackground(Colors.PRIMARY);
        loginBtn.setForeground(Color.white);
        loginBtn.setFocusPainted(false);

        loginBtn.addActionListener(e -> doLogin());
        panel.add(loginBtn);

        setVisible(true);
    }

    private void doLogin() {
        String user = usernameField.getText();
        String pass = String.valueOf(passwordField.getPassword());

        if (UserService.login(user, pass)) {
            new Dashboard();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Credentials");
        }
    }
}
