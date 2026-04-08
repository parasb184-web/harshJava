package com.seras.ui;

import javax.swing.*;

import com.seras.dao.UserDAO;
import com.seras.model.User;

public class LoginPanel extends JPanel {

    MainFrame frame;

    public LoginPanel(MainFrame frame) {

        this.frame = frame;
        setLayout(null);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(200, 100, 100, 30);
        add(userLabel);

        JTextField userField = new JTextField();
        userField.setBounds(300, 100, 150, 30);
        add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(200, 150, 100, 30);
        add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(300, 150, 150, 30);
        add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(260, 220, 120, 30);
        add(loginBtn);

        // 🔥 LOGIN ACTION
        loginBtn.addActionListener(e -> {

            String username = userField.getText();
            String password = new String(passField.getPassword());

            User user = new UserDAO().login(username, password);

            if (user != null) {

                JOptionPane.showMessageDialog(null, "Login Successful: " + user.getRole());

                if (user.getRole().equalsIgnoreCase("ADMIN")) {
                    frame.showPanel("admin"); // 🔥 SWITCH PANEL
                } else {
                    JOptionPane.showMessageDialog(null, "Organizer panel coming next");
                }

            } else {
                JOptionPane.showMessageDialog(null, "Invalid Credentials");
            }
        });
    }
}