package com.seras.ui;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.JTableHeader;
import java.awt.Dimension;
import com.seras.dao.ResourceDAO;
import com.seras.model.Resource;

import java.awt.*;
import java.util.ArrayList;

public class AdminPanel extends JPanel {

    JTable table;
    MainFrame frame;

    public AdminPanel(MainFrame frame) {

        this.frame = frame;
        setLayout(null);
        setBackground(new Color(245, 247, 250));

        // 🔥 TITLE
        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(30, 20, 200, 30);
        add(title);

        // 🔥 CARD 1
        JPanel card1 = createCard("Total Resources", "0");
        card1.setBounds(30, 70, 180, 80);
        add(card1);

        // 🔥 CARD 2
        JPanel card2 = createCard("Events", "0");
        card2.setBounds(230, 70, 180, 80);
        add(card2);

        // 🔥 CARD 3
        JPanel card3 = createCard("Conflicts", "0");
        card3.setBounds(430, 70, 180, 80);
        add(card3);

        // 🔥 BUTTONS
        JButton addBtn = new JButton("Add Resource");
        addBtn.setBounds(30, 170, 150, 30);
        add(addBtn);

        JButton eventBtn = new JButton("Create Event");
        eventBtn.setBounds(200, 170, 150, 30);
        add(eventBtn);

        // 🔥 TABLE
        table = new JTable();

     	// 🔥 STYLE TABLE
     	table.setRowHeight(28);
     	table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
     	table.setShowGrid(false);
     	table.setIntercellSpacing(new Dimension(0, 0));

     	// 🔥 HEADER STYLE
     	JTableHeader header = table.getTableHeader();
     	header.setFont(new Font("Segoe UI", Font.BOLD, 14));
     	header.setBackground(new Color(240, 240, 240));
     	header.setForeground(Color.BLACK);
     	header.setReorderingAllowed(false);

    	styleTable();
     
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 220, 600, 250);
        add(scrollPane);

        // 🔥 ACTIONS
        addBtn.addActionListener(e -> {

            String name = JOptionPane.showInputDialog("Enter Resource Name:");
            if (name == null || name.isEmpty()) return;

            String type = JOptionPane.showInputDialog("Enter Type (Hall/Lab):");

            new ResourceDAO().addResource(name, type);

            JOptionPane.showMessageDialog(null, "Added!");
            loadTable();
        });

        eventBtn.addActionListener(e -> frame.showPanel("event"));

        loadTable();
    }

    // 🔥 CARD UI METHOD
    private JPanel createCard(String title, String value) {

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        panel.setBorder(new LineBorder(Color.LIGHT_GRAY, 1, true));

        JLabel t = new JLabel(title);
        t.setBounds(10, 10, 150, 20);
        t.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel v = new JLabel(value);
        v.setBounds(10, 35, 150, 30);
        v.setFont(new Font("Arial", Font.BOLD, 18));

        panel.add(t);
        panel.add(v);

        return panel;
    }
    
    private void styleTable() {

        table.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {

                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 247, 250));
                }

                return c;
            }
        });
    }

    // 🔥 LOAD TABLE
    private void loadTable() {

        ArrayList<Resource> list = new ResourceDAO().getAllResources();

        String[][] data = new String[list.size()][3];

        for (int i = 0; i < list.size(); i++) {
            data[i][0] = String.valueOf(list.get(i).getId());
            data[i][1] = list.get(i).getName();
            data[i][2] = list.get(i).getType();
        }

        String[] columns = {"ID", "Name", "Type"};
        table.setModel(new javax.swing.table.DefaultTableModel(data, columns));
    }
}