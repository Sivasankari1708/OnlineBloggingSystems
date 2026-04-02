package com.onlineblogging.onlinebloggingsystems.ui;

import com.onlineblogging.onlinebloggingsystems.dao.CommentDAO;
import org.bson.Document;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class CommentForm extends JPanel {

    JTextField txtPostId;
    JTextField txtUserId;
    JTextArea txtContent;
    JTextField txtParentCommentId;

    JButton btnAddComment;

    public CommentForm() {

        setLayout(new BorderLayout());
        setBackground(new Color(250,250,252));

        JLabel title = new JLabel("Add Comment", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(4,2,15,15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30,100,30,100));
        formPanel.setBackground(new Color(250,250,252));

        txtPostId = new JTextField();
        txtUserId = new JTextField();
        txtContent = new JTextArea(3,20);
        txtParentCommentId = new JTextField();

        formPanel.add(new JLabel("Post ID"));
        formPanel.add(txtPostId);

        formPanel.add(new JLabel("User ID"));
        formPanel.add(txtUserId);

        formPanel.add(new JLabel("Content"));
        formPanel.add(new JScrollPane(txtContent));

        formPanel.add(new JLabel("Parent Comment ID"));
        formPanel.add(txtParentCommentId);

        add(formPanel, BorderLayout.CENTER);

        btnAddComment = new JButton("Add Comment");
        btnAddComment.setBackground(new Color(200,220,255));
        btnAddComment.setFocusPainted(false);
        btnAddComment.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JPanel bottom = new JPanel();
        bottom.setBackground(new Color(250,250,252));
        bottom.add(btnAddComment);

        add(bottom, BorderLayout.SOUTH);

        btnAddComment.addActionListener(e -> addComment());
    }

    private void addComment() {

        try {

            CommentDAO dao = new CommentDAO();

            Document comment = new Document("postId", txtPostId.getText())
                    .append("userId", txtUserId.getText())
                    .append("content", txtContent.getText())
                    .append("parentCommentId", txtParentCommentId.getText())
                    .append("createdAt", new Date());

            dao.addComment(comment);

            JOptionPane.showMessageDialog(this,"Comment Added Successfully");

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage());

        }
    }
}