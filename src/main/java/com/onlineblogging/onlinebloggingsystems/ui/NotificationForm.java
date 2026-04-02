package com.onlineblogging.onlinebloggingsystems.ui;

import com.onlineblogging.onlinebloggingsystems.dao.NotificationDAO;
import org.bson.Document;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class NotificationForm extends JPanel {

    private JTextField userField;
    private JTable table;
    private DefaultTableModel model;

    public NotificationForm() {

        setLayout(new BorderLayout());
        setBackground(new Color(250,250,252));

        JLabel title = new JLabel("Notifications", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        add(title, BorderLayout.NORTH);

        userField = new JTextField();
        JButton loadBtn = new JButton("Load Notifications");

        loadBtn.setBackground(new Color(200,220,255));
        loadBtn.setFocusPainted(false);

        model = new DefaultTableModel(new String[]{
                "Notification ID", "Type", "Message", "Read", "Created At"
        }, 0);

        table = new JTable(model);

        JPanel top = new JPanel(new BorderLayout(10,10));
        top.setBorder(BorderFactory.createEmptyBorder(10,120,10,120));
        top.setBackground(new Color(250,250,252));

        top.add(new JLabel("User ID:"), BorderLayout.WEST);
        top.add(userField, BorderLayout.CENTER);
        top.add(loadBtn, BorderLayout.EAST);

        add(top, BorderLayout.CENTER);

        JScrollPane tablePane = new JScrollPane(table);
        tablePane.setBorder(BorderFactory.createEmptyBorder(20,120,30,120));

        add(tablePane, BorderLayout.SOUTH);

        loadBtn.addActionListener(e -> loadNotifications());
    }

    private void loadNotifications() {

        model.setRowCount(0);
        String userId = userField.getText().trim();

        NotificationDAO dao = new NotificationDAO();
        List<Document> notifications = dao.fetchNotificationsByUser(userId);

        for (Document doc : notifications) {
            model.addRow(new Object[]{
                    doc.getObjectId("_id"),
                    doc.getString("type"),
                    doc.getString("message"),
                    doc.getBoolean("read", false),
                    doc.getString("createdAt")
            });
        }
    }
}