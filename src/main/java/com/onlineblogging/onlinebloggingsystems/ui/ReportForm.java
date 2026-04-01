package com.onlineblogging.onlinebloggingsystems.ui;

import com.onlineblogging.onlinebloggingsystems.dao.ReportDAO;

import javax.swing.*;
import java.awt.*;

public class ReportForm extends JFrame {

    private JTextField reporterField;
    private JTextField postField;
    private JTextField reasonField;
    private JTextArea descriptionArea;

    public ReportForm() {
        setTitle("Report Post");
        setSize(550, 350);
        setLocationRelativeTo(null);

        reporterField = new JTextField();
        postField = new JTextField();
        reasonField = new JTextField();
        descriptionArea = new JTextArea(5, 20);

        JButton submitBtn = new JButton("Submit Report");
        submitBtn.addActionListener(e -> submitReport());

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.add(new JLabel("Reporter ID:"));
        form.add(reporterField);
        form.add(new JLabel("Post ID:"));
        form.add(postField);
        form.add(new JLabel("Reason:"));
        form.add(reasonField);
        form.add(new JLabel("Description:"));
        form.add(new JScrollPane(descriptionArea));

        JPanel wrapper = new JPanel(new BorderLayout(10, 10));
        wrapper.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        wrapper.add(form, BorderLayout.CENTER);
        wrapper.add(submitBtn, BorderLayout.SOUTH);

        add(wrapper);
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
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error submitting report: " + ex.getMessage());
        }
    }
}