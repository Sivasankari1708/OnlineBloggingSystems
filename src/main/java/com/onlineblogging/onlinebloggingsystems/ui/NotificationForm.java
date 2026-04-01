package com.onlineblogging.onlinebloggingsystems.ui;

import com.onlineblogging.onlinebloggingsystems.dao.NotificationDAO;
import org.bson.Document;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class NotificationForm extends JFrame {

    private JTextField userField;
    private JTable table;
    private DefaultTableModel model;

    public NotificationForm() {
        setTitle("Notifications");
        setSize(850, 400);
        setLocationRelativeTo(null);

        userField = new JTextField();
        JButton loadBtn = new JButton("Load Notifications");

        model = new DefaultTableModel(new String[]{
                "Notification ID", "Type", "Message", "Read", "Created At"
        }, 0);

        table = new JTable(model);

        loadBtn.addActionListener(e -> loadNotifications());

        JPanel top = new JPanel(new BorderLayout(10, 10));
        top.add(new JLabel("User ID:"), BorderLayout.WEST);
        top.add(userField, BorderLayout.CENTER);
        top.add(loadBtn, BorderLayout.EAST);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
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