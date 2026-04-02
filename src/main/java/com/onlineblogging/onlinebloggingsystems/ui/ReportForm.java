package com.onlineblogging.onlinebloggingsystems.ui;

import com.onlineblogging.onlinebloggingsystems.dao.ReportDAO;

import javax.swing.*;
import java.awt.*;

public class ReportForm extends JPanel {

    private JTextField reporterField;
    private JTextField postField;
    private JTextField reasonField;
    private JTextArea descriptionArea;

    public ReportForm() {

        setLayout(new BorderLayout());
        setBackground(new Color(250,250,252));

        JLabel title = new JLabel("Report Post", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        add(title, BorderLayout.NORTH);

        reporterField = new JTextField();
        postField = new JTextField();
        reasonField = new JTextField();
        descriptionArea = new JTextArea(5,20);

        JPanel form = new JPanel(new GridLayout(4,2,15,15));
        form.setBorder(BorderFactory.createEmptyBorder(30,120,30,120));
        form.setBackground(new Color(250,250,252));

        form.add(new JLabel("Reporter ID:"));
        form.add(reporterField);

        form.add(new JLabel("Post ID:"));
        form.add(postField);

        form.add(new JLabel("Reason:"));
        form.add(reasonField);

        form.add(new JLabel("Description:"));
        form.add(new JScrollPane(descriptionArea));

        add(form, BorderLayout.CENTER);

        JButton submitBtn = new JButton("Submit Report");
        submitBtn.setBackground(new Color(200,220,255));
        submitBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        submitBtn.setFocusPainted(false);

        submitBtn.addActionListener(e -> submitReport());

        JPanel bottom = new JPanel();
        bottom.setBackground(new Color(250,250,252));
        bottom.add(submitBtn);

        add(bottom, BorderLayout.SOUTH);
    }

    private void submitReport() {

        try {

            new ReportDAO().createReport(
                    reporterField.getText().trim(),
                    postField.getText().trim(),
                    reasonField.getText().trim(),
                    descriptionArea.getText().trim()
            );

            JOptionPane.showMessageDialog(this, "Report submitted successfully!");

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, "Error submitting report: " + ex.getMessage());

        }
    }
}