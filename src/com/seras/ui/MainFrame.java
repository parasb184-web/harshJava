package com.seras.ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    CardLayout cardLayout;
    JPanel contentPanel;

    public MainFrame() {

        setTitle("SERAS Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // 🔥 SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setBounds(0, 0, 200, 600);
        sidebar.setBackground(new Color(18, 24, 38)); // deep navy
        sidebar.setLayout(null);
        add(sidebar);

        // 🔥 LOGO / TITLE
        JLabel logo = new JLabel("SERAS");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        logo.setBounds(50, 20, 100, 30);
        sidebar.add(logo);

        // 🔥 CONTENT PANEL (RIGHT SIDE)
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBounds(200, 0, 700, 600);
        add(contentPanel);

        // 🔥 ADD PANELS
        contentPanel.add(new LoginPanel(this), "login");
        contentPanel.add(new AdminPanel(this), "admin");
        contentPanel.add(new EventPanel(this), "event");
        contentPanel.add(new EventListPanel(this), "eventList");

        // 🔥 SIDEBAR BUTTONS
        JButton dashboardBtn = createSidebarButton("Dashboard", 80);
        JButton resourceBtn = createSidebarButton("Resources", 130);
        JButton eventBtn = createSidebarButton("Events", 180);
        JButton eventListBtn = createSidebarButton("View Events", 230);
        JButton logoutBtn = createSidebarButton("Logout", 500);

        sidebar.add(dashboardBtn);
        sidebar.add(resourceBtn);
        sidebar.add(eventBtn);
        sidebar.add(eventListBtn);
        sidebar.add(logoutBtn);
        
        addHoverEffect(dashboardBtn);
        addHoverEffect(resourceBtn);
        addHoverEffect(eventBtn);
        addHoverEffect(eventListBtn);
        addHoverEffect(logoutBtn);

        // 🔥 BUTTON ACTIONS
        dashboardBtn.addActionListener(e -> showPanel("admin"));
        resourceBtn.addActionListener(e -> showPanel("admin"));
        eventBtn.addActionListener(e -> showPanel("event"));
        eventListBtn.addActionListener(e -> showPanel("eventList"));
        logoutBtn.addActionListener(e -> showPanel("login"));

        // START
        cardLayout.show(contentPanel, "login");

        setVisible(true);
    }
    
    private void addHoverEffect(JButton btn) {

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(40, 60, 90));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(18, 24, 38));
            }
        });
    }
    
    private JButton createSidebarButton(String text, int y) {

        JButton btn = new JButton(text);
        btn.setBounds(20, y, 160, 40);

        btn.setFocusPainted(false);
        btn.setBackground(new Color(18, 24, 38));
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder());

        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        return btn;
    }
    
    public void showPanel(String name) {
        cardLayout.show(contentPanel, name);
    }
}