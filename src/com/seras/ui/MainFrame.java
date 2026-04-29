package com.seras.ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    JPanel cPanel;
    CardLayout cLayout;
    public String currentRole;

    public MainFrame() {
        setTitle("SERAS Dashboard");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel sBar = new JPanel();
        sBar.setPreferredSize(new Dimension(200, 600));
        sBar.setBackground(new Color(18, 24, 38));
        sBar.setLayout(null);
        add(sBar, BorderLayout.WEST);

        JLabel lgo = new JLabel("SERAS");
        lgo.setForeground(Color.WHITE);
        lgo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lgo.setBounds(50, 20, 100, 30);
        sBar.add(lgo);

        cLayout = new CardLayout();
        cPanel = new JPanel(cLayout);
        add(cPanel, BorderLayout.CENTER);
        cPanel.add(new LoginPanel(this), "login");

        JButton dBtn = mkBtn("Dashboard", 80);
        JButton rBtn = mkBtn("Resources", 130);
        JButton eBtn = mkBtn("Events", 180);
        JButton elBtn = mkBtn("View Events", 230);
        JButton reqBtn = mkBtn("Requests", 280);
        JButton nBtn = mkBtn("Notifications", 330);
        JButton outBtn = mkBtn("Logout", 500);

        sBar.add(dBtn);
        sBar.add(rBtn);
        sBar.add(eBtn);
        sBar.add(elBtn);
        sBar.add(reqBtn);
        sBar.add(nBtn);
        sBar.add(outBtn);

        hoverFX(dBtn);
        hoverFX(rBtn);
        hoverFX(eBtn);
        hoverFX(elBtn);
        hoverFX(reqBtn);
        hoverFX(nBtn);
        hoverFX(outBtn);

        dBtn.addActionListener(e -> showPanel("admin"));
        rBtn.addActionListener(e -> showPanel("admin"));
        eBtn.addActionListener(e -> showPanel("event"));
        elBtn.addActionListener(e -> showPanel("eventList"));
        reqBtn.addActionListener(e -> showPanel("requests"));
        nBtn.addActionListener(e -> showPanel("notifications"));
        outBtn.addActionListener(e -> showPanel("login"));

        cLayout.show(cPanel, "login");
        setVisible(true);
    }

    public void setRole(String role) {
        this.currentRole = role;
    }

    public void showPanel(String name) {
        cPanel.removeAll();
        switch (name) {
            case "admin":
                cPanel.add(new AdminPanel(this), "admin");
                break;
            case "organizer":
                cPanel.add(new OrganizerDashboard(), "organizer");
                break;
            case "event":
                cPanel.add(new EventPanel(this, currentRole), "event");
                break;
            case "eventList":
                cPanel.add(new EventListPanel(this), "eventList");
                break;
            case "requests":
                cPanel.add(new RequestPanel(this), "requests");
                break;
            case "notifications":
                cPanel.add(new NotificationPanel(this), "notifications");
                break;
            case "login":
            default:
                cPanel.add(new LoginPanel(this), "login");
                break;
        }
        cLayout.show(cPanel, name);
        cPanel.revalidate();
        cPanel.repaint();
    }

    private JButton mkBtn(String text, int y) {
        JButton b = new JButton(text);
        b.setBounds(20, y, 160, 40);
        b.setFocusPainted(false);
        b.setBackground(new Color(18, 24, 38));
        b.setForeground(Color.WHITE);
        b.setBorder(BorderFactory.createEmptyBorder());
        b.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return b;
    }

    private void hoverFX(JButton b) {
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                b.setBackground(new Color(40, 60, 90));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                b.setBackground(new Color(18, 24, 38));
            }
        });
    }
}