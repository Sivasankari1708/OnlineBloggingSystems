package com.onlineblogging.onlinebloggingsystems.ui;

import com.onlineblogging.onlinebloggingsystems.dao.PostDAO;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;

public class CreatePostForm extends JPanel {

    private JTextField authorField;
    private JTextField titleField;
    private JTextArea contentArea;
    private JTextField excerptField;
    private JTextField tagsField;
    private JTextField categoryField;
    private JTextField coverImageField;
    private JCheckBox publishedCheckBox;

    public CreatePostForm() {

        setLayout(new BorderLayout());
        setBackground(new Color(250,250,252));

        JLabel title = new JLabel("Create Post", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        add(title, BorderLayout.NORTH);

        authorField = new JTextField();
        titleField = new JTextField();
        contentArea = new JTextArea(5,20);
        excerptField = new JTextField();
        tagsField = new JTextField();
        categoryField = new JTextField();
        coverImageField = new JTextField();
        publishedCheckBox = new JCheckBox("Published");

        JPanel form = new JPanel(new GridLayout(8,2,15,15));
        form.setBackground(new Color(250,250,252));
        form.setBorder(BorderFactory.createEmptyBorder(20,120,20,120));

        form.add(new JLabel("Author ID:"));
        form.add(authorField);

        form.add(new JLabel("Title:"));
        form.add(titleField);

        form.add(new JLabel("Content:"));
        form.add(new JScrollPane(contentArea));

        form.add(new JLabel("Excerpt:"));
        form.add(excerptField);

        form.add(new JLabel("Tags (comma separated):"));
        form.add(tagsField);

        form.add(new JLabel("Category:"));
        form.add(categoryField);

        form.add(new JLabel("Cover Image URL:"));
        form.add(coverImageField);

        form.add(publishedCheckBox);
        form.add(new JLabel(""));

        add(form, BorderLayout.CENTER);

        JButton submitBtn = new JButton("Create Post");
        submitBtn.setBackground(new Color(200,220,255));
        submitBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        submitBtn.setFocusPainted(false);

        submitBtn.addActionListener(e -> createPost());

        JPanel bottom = new JPanel();
        bottom.setBackground(new Color(250,250,252));
        bottom.add(submitBtn);

        add(bottom, BorderLayout.SOUTH);
    }

    private void createPost() {

        try {

            String authorId = authorField.getText().trim();
            String title = titleField.getText().trim();
            String content = contentArea.getText().trim();
            String excerpt = excerptField.getText().trim();

            List<String> tags = Arrays.stream(tagsField.getText().split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .toList();

            String categoryName = categoryField.getText().trim();
            String coverImageURL = coverImageField.getText().trim();
            boolean published = publishedCheckBox.isSelected();

            PostDAO dao = new PostDAO();
            dao.createPost(authorId, title, content, excerpt, tags, categoryName, coverImageURL, published);

            JOptionPane.showMessageDialog(this,"Post created successfully!");

            clearForm();

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(this,"Error creating post: "+ex.getMessage());

        }
    }

    private void clearForm(){

        authorField.setText("");
        titleField.setText("");
        contentArea.setText("");
        excerptField.setText("");
        tagsField.setText("");
        categoryField.setText("");
        coverImageField.setText("");
        publishedCheckBox.setSelected(false);

    }
}