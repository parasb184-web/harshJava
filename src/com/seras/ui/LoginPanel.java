package com.seras.ui;

import javax.swing.*;

public class LoginPanel extends JPanel {
    MainFrame mf;

    public LoginPanel(MainFrame frame) {
        this.mf = frame;
        setLayout(null);

        JLabel uLbl = new JLabel("Username:");
        uLbl.setBounds(200, 100, 100, 30);
        add(uLbl);

        JTextField uFld = new JTextField();
        uFld.setBounds(300, 100, 150, 30);
        add(uFld);

        JLabel pLbl = new JLabel("Password:");
        pLbl.setBounds(200, 150, 100, 30);
        add(pLbl);

        JPasswordField pFld = new JPasswordField();
        pFld.setBounds(300, 150, 150, 30);
        add(pFld);

        JLabel rLbl = new JLabel("Login As:");
        rLbl.setBounds(200, 190, 100, 30);
        add(rLbl);

        String[] rs = {"ADMIN", "USER"};
        JComboBox<String> rBox = new JComboBox<>(rs);
        rBox.setBounds(300, 190, 150, 30);
        add(rBox);

        JButton lBtn = new JButton("Login");
        lBtn.setBounds(260, 240, 120, 30);
        add(lBtn);

        lBtn.addActionListener(e -> {
            String u = uFld.getText();
            String p = new String(pFld.getPassword());
            String sr = (String) rBox.getSelectedItem();

            String au = "admin";
            String ap = "123";
            String nu = "user";
            String np = "123";

            if (sr.equalsIgnoreCase("ADMIN")) {
                if (u.equals(au) && p.equals(ap)) {
                    mf.setRole("ADMIN");
                    JOptionPane.showMessageDialog(this, "Admin Login Successful");
                    mf.showPanel("admin");
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Admin Credentials");
                }
            } else if (sr.equalsIgnoreCase("USER")) {
                if (u.equals(nu) && p.equals(np)) {
                    mf.setRole("USER");
                    JOptionPane.showMessageDialog(this, "User Login Successful");
                    mf.showPanel("organizer");
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid User Credentials");
                }
            }
        });
    }
}