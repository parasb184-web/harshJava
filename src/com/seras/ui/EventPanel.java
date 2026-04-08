package com.seras.ui;

import javax.swing.*;
import javax.swing.border.LineBorder;

import com.seras.dao.EventDAO;
import com.seras.dao.ResourceDAO;
import com.seras.model.Resource;

import java.awt.*;
import java.util.ArrayList;

public class EventPanel extends JPanel {

    MainFrame frame;

    public EventPanel(MainFrame frame) {

        this.frame = frame;
        setLayout(null);
        setBackground(new Color(245, 247, 250));

        // 🔥 TITLE
        JLabel title = new JLabel("Schedule Event");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setBounds(30, 20, 200, 30);
        add(title);

        // 🔥 CARD PANEL
        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(Color.WHITE);
        card.setBorder(new LineBorder(Color.LIGHT_GRAY, 1, true));
        card.setBounds(100, 80, 450, 350);
        add(card);

        // 🔥 INPUTS
        JLabel nameLabel = new JLabel("Event Name");
        nameLabel.setBounds(30, 20, 200, 20);
        card.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(30, 40, 350, 30);
        card.add(nameField);

        JLabel resLabel = new JLabel("Resource");
        resLabel.setBounds(30, 80, 200, 20);
        card.add(resLabel);

        JComboBox<String> resourceBox = new JComboBox<>();
        resourceBox.setBounds(30, 100, 350, 30);
        card.add(resourceBox);

        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD)");
        dateLabel.setBounds(30, 140, 200, 20);
        card.add(dateLabel);

        JTextField dateField = new JTextField();
        dateField.setBounds(30, 160, 350, 30);
        card.add(dateField);

        JLabel timeLabel = new JLabel("Time (HH:MM - HH:MM)");
        timeLabel.setBounds(30, 200, 200, 20);
        card.add(timeLabel);

        JTextField startField = new JTextField();
        startField.setBounds(30, 220, 160, 30);
        card.add(startField);

        JTextField endField = new JTextField();
        endField.setBounds(220, 220, 160, 30);
        card.add(endField);

        // 🔥 BUTTONS
        JButton createBtn = new JButton("Create Event");
        createBtn.setBounds(30, 270, 150, 35);
        createBtn.setBackground(new Color(33, 115, 255));
        createBtn.setForeground(Color.WHITE);
        card.add(createBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(200, 270, 100, 35);
        card.add(backBtn);

        // 🔥 LOAD RESOURCES
        loadResources(resourceBox);

        // 🔥 ACTION
        createBtn.addActionListener(e -> {

            String name = nameField.getText();
            String resourceText = (String) resourceBox.getSelectedItem();

            if (name.isEmpty() || resourceText == null) {
                JOptionPane.showMessageDialog(null, "Fill all fields!");
                return;
            }

            int resourceId = Integer.parseInt(resourceText.split(" - ")[0]);

            String date = dateField.getText();
            String start = startField.getText();
            String end = endField.getText();

            try {
                new EventDAO().addEvent(name, resourceId, date, start, end);
                JOptionPane.showMessageDialog(null, "Event Created!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        backBtn.addActionListener(e -> frame.showPanel("admin"));
    }

    private void loadResources(JComboBox<String> box) {

        box.removeAllItems();

        ArrayList<Resource> list = new ResourceDAO().getAllResources();

        for (Resource r : list) {
            box.addItem(r.getId() + " - " + r.getName());
        }
    }
}