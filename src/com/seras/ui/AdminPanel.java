package com.seras.ui;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.JTableHeader;
import com.seras.dao.ResourceDAO;
import com.seras.dao.EventDAO;
import com.seras.model.Resource;
import java.awt.*;
import java.util.ArrayList;

public class AdminPanel extends JPanel {
    JTable dataTab;
    MainFrame mainF;

    public AdminPanel(MainFrame frame) {
        this.mainF = frame;
        setLayout(null);
        setBackground(new Color(245, 247, 250));

        JLabel tLbl = new JLabel("Dashboard");
        tLbl.setFont(new Font("Arial", Font.BOLD, 22));
        tLbl.setBounds(30, 20, 200, 30);
        add(tLbl);

        ResourceDAO rd = new ResourceDAO();
        EventDAO ed = new EventDAO();

        JPanel c1 = mkCard("Total Resources", String.valueOf(rd.getTotalResources()));
        c1.setBounds(30, 70, 180, 80);
        add(c1);

        JPanel c2 = mkCard("Events", String.valueOf(ed.getTotalEvents()));
        c2.setBounds(230, 70, 180, 80);
        add(c2);

        JPanel c3 = mkCard("Conflicts", String.valueOf(ed.getConflictCount()));
        c3.setBounds(430, 70, 180, 80);
        add(c3);

        JButton aBtn = new JButton("Add Resource");
        aBtn.setBounds(30, 170, 150, 30);
        add(aBtn);

        JButton eBtn = new JButton("Create Event");
        eBtn.setBounds(200, 170, 150, 30);
        add(eBtn);

        JButton dBtn = new JButton("Delete Resource");
        dBtn.setBounds(370, 170, 150, 30);
        add(dBtn);

        dataTab = new JTable();
        dataTab.setRowHeight(28);
        dataTab.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        dataTab.setShowGrid(false);
        dataTab.setIntercellSpacing(new Dimension(0, 0));

        JTableHeader th = dataTab.getTableHeader();
        th.setFont(new Font("Segoe UI", Font.BOLD, 14));
        th.setBackground(new Color(240, 240, 240));

        setupTab();

        JScrollPane sp = new JScrollPane(dataTab);
        sp.setBounds(30, 220, 600, 250);
        add(sp);

        aBtn.addActionListener(e -> {
            String n = JOptionPane.showInputDialog("Enter Resource Name:");
            if (n == null || n.isEmpty()) return;
            String ty = JOptionPane.showInputDialog("Enter Type (Hall/Lab/Equipment)");
            new ResourceDAO().addResource(n, ty);
            JOptionPane.showMessageDialog(null, "Added!");
            mainF.showPanel("admin");
        });

        dBtn.addActionListener(e -> {
            int r = dataTab.getSelectedRow();
            if (r == -1) {
                JOptionPane.showMessageDialog(null, "Select a row first!");
                return;
            }
            int id = Integer.parseInt(dataTab.getValueAt(r, 0).toString());
            int c = JOptionPane.showConfirmDialog(null, "Delete this resource?");
            if (c == JOptionPane.YES_OPTION) {
                new ResourceDAO().deleteResource(id);
                JOptionPane.showMessageDialog(null, "Deleted!");
                mainF.showPanel("admin");
            }
        });

        eBtn.addActionListener(e -> mainF.showPanel("event"));

        fillTab();
    }

    private JPanel mkCard(String t, String v) {
        JPanel p = new JPanel();
        p.setLayout(null);
        p.setBackground(Color.WHITE);
        p.setBorder(new LineBorder(Color.LIGHT_GRAY, 1, true));

        JLabel tl = new JLabel(t);
        tl.setBounds(10, 10, 150, 20);

        JLabel vl = new JLabel(v);
        vl.setBounds(10, 35, 150, 30);
        vl.setFont(new Font("Arial", Font.BOLD, 18));

        p.add(tl);
        p.add(vl);
        return p;
    }

    private void setupTab() {
        dataTab.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object val, boolean sel, boolean foc, int r, int c) {
                Component comp = super.getTableCellRendererComponent(t, val, sel, foc, r, c);
                if (!sel) comp.setBackground(r % 2 == 0 ? Color.WHITE : new Color(245, 247, 250));
                return comp;
            }
        });
    }

    public void refreshDashboard() {
        removeAll();
        setLayout(null);

        JLabel tLbl = new JLabel("Dashboard");
        tLbl.setFont(new Font("Arial", Font.BOLD, 22));
        tLbl.setBounds(30, 20, 200, 30);
        add(tLbl);

        ResourceDAO rd = new ResourceDAO();
        EventDAO ed = new EventDAO();

        JPanel c1 = mkCard("Total Resources", String.valueOf(rd.getTotalResources()));
        c1.setBounds(30, 70, 180, 80);
        add(c1);

        JPanel c2 = mkCard("Events", String.valueOf(ed.getTotalEvents()));
        c2.setBounds(230, 70, 180, 80);
        add(c2);

        JPanel c3 = mkCard("Conflicts", String.valueOf(ed.getConflictCount()));
        c3.setBounds(430, 70, 180, 80);
        add(c3);

        JScrollPane sp = new JScrollPane(dataTab);
        sp.setBounds(30, 220, 600, 250);
        add(sp);

        fillTab();

        revalidate();
        repaint();
    }

    private void fillTab() {
        ArrayList<Resource> ls = new ResourceDAO().getAllResources();
        String[][] d = new String[ls.size()][3];
        for (int i = 0; i < ls.size(); i++) {
            d[i][0] = String.valueOf(ls.get(i).getId());
            d[i][1] = ls.get(i).getName();
            d[i][2] = ls.get(i).getType();
        }
        String[] cols = {"ID", "Name", "Type"};
        dataTab.setModel(new javax.swing.table.DefaultTableModel(d, cols));
    }
}