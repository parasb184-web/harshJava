package com.seras.ui;

import javax.swing.*;
import javax.swing.border.LineBorder;
import com.seras.dao.EventDAO;
import com.seras.dao.ResourceDAO;
import com.seras.model.Resource;
import com.toedter.calendar.JDateChooser;
import java.awt.*;
import java.util.ArrayList;
import java.text.SimpleDateFormat;

public class EventPanel extends JPanel {
    MainFrame mFrame;
    String rle;

    public EventPanel(MainFrame frame, String role) {
        this.mFrame = frame;
        this.rle = role;
        setLayout(null);
        setBackground(new Color(245, 247, 250));

        JLabel tl = new JLabel("Schedule Event");
        tl.setFont(new Font("Segoe UI", Font.BOLD, 20));
        tl.setBounds(30, 20, 200, 30);
        add(tl);

        JPanel c = new JPanel();
        c.setLayout(null);
        c.setBackground(Color.WHITE);
        c.setBorder(new LineBorder(Color.LIGHT_GRAY, 1, true));
        c.setBounds(100, 80, 450, 420);
        add(c);

        JLabel nL = new JLabel("Event Name");
        nL.setBounds(30, 20, 200, 20);
        c.add(nL);

        JTextField nF = new JTextField();
        nF.setBounds(30, 40, 350, 30);
        c.add(nF);

        JLabel resL = new JLabel("Resource");
        resL.setBounds(30, 80, 200, 20);
        c.add(resL);

        JComboBox<String> rBox = new JComboBox<>();
        rBox.setBounds(30, 100, 350, 30);
        c.add(rBox);

        JLabel dL = new JLabel("Select Date");
        dL.setBounds(30, 140, 200, 20);
        c.add(dL);

        JDateChooser dc = new JDateChooser();
        dc.setBounds(30, 160, 350, 30);
        c.add(dc);

        JLabel timeL = new JLabel("Time");
        timeL.setBounds(30, 200, 200, 20);
        c.add(timeL);

        SpinnerDateModel sMod = new SpinnerDateModel();
        JSpinner sSpin = new JSpinner(sMod);
        sSpin.setBounds(30, 220, 160, 30);
        JSpinner.DateEditor sEd = new JSpinner.DateEditor(sSpin, "HH:mm");
        sSpin.setEditor(sEd);
        c.add(sSpin);

        SpinnerDateModel eMod = new SpinnerDateModel();
        JSpinner eSpin = new JSpinner(eMod);
        eSpin.setBounds(220, 220, 160, 30);
        JSpinner.DateEditor eEd = new JSpinner.DateEditor(eSpin, "HH:mm");
        eSpin.setEditor(eEd);
        c.add(eSpin);

        JLabel pLbl = new JLabel("Priority");
        pLbl.setBounds(30, 260, 200, 20);
        c.add(pLbl);

        String[] pts = {"HIGH", "MEDIUM", "LOW"};
        JComboBox<String> pBox = new JComboBox<>(pts);
        pBox.setBounds(30, 280, 200, 30);
        c.add(pBox);

        if (rle.equalsIgnoreCase("USER")) {
            pBox.setSelectedItem("LOW");
            pBox.setEnabled(false);
        }

        JButton crBtn = new JButton("Create Event");
        crBtn.setBounds(30, 330, 150, 35);
        crBtn.setBackground(new Color(33, 115, 255));
        crBtn.setForeground(Color.WHITE);
        c.add(crBtn);

        JButton bkBtn = new JButton("Back");
        bkBtn.setBounds(200, 330, 100, 35);
        c.add(bkBtn);

        loadRes(rBox);

        crBtn.addActionListener(e -> {
            String nm = nF.getText();
            String rText = (String) rBox.getSelectedItem();

            if (dc.getDate() == null) {
                JOptionPane.showMessageDialog(null, "Select a date!");
                return;
            }

            SimpleDateFormat dFmt = new SimpleDateFormat("yyyy-MM-dd");
            String dt = dFmt.format(dc.getDate());

            SimpleDateFormat tFmt = new SimpleDateFormat("HH:mm");
            String st = tFmt.format(sSpin.getValue());
            String en = tFmt.format(eSpin.getValue());

            String prio = pBox.getSelectedItem().toString();

            if (nm.isEmpty() || rText == null) {
                JOptionPane.showMessageDialog(null, "Fill all fields!");
                return;
            }

            int rId = Integer.parseInt(rText.split(" - ")[0]);
            EventDAO dao = new EventDAO();

            try {
                String stts = rle.equalsIgnoreCase("USER") ? "PENDING" : "APPROVED";
                dao.addEvent(nm, rId, dt, st, en, prio, stts);

                if (rle.equalsIgnoreCase("USER")) {
                    JOptionPane.showMessageDialog(null, "Request Sent to Admin!");
                } else {
                    JOptionPane.showMessageDialog(null, "Event Created!");
                }

                nF.setText("");
                dc.setDate(null);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        bkBtn.addActionListener(e -> {
            if (rle.equalsIgnoreCase("ADMIN")) {
                mFrame.showPanel("admin");
            } else {
                mFrame.showPanel("organizer");
            }
        });
    }

    private void loadRes(JComboBox<String> bx) {
        bx.removeAllItems();
        ArrayList<Resource> ls = new ResourceDAO().getAllResources();
        for (Resource rs : ls) {
            bx.addItem(rs.getId() + " - " + rs.getName());
        }
    }
}