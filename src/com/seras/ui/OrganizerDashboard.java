package com.seras.ui;

import javax.swing.*;

public class OrganizerDashboard extends JFrame {

    public OrganizerDashboard() {
        setTitle("Organizer Dashboard");
        setSize(500, 400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("Welcome Organizer!");
        label.setBounds(160, 50, 200, 30);
        add(label);

        setVisible(true);
    }
}