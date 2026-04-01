package com.onlineblogging.onlinebloggingsystems.ui;

import com.onlineblogging.onlinebloggingsystems.dao.PostDAO;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;

public class CreatePostForm extends JFrame {

    private JTextField authorField;
    private JTextField titleField;
    private JTextArea contentArea;
    private JTextField excerptField;
    private JTextField tagsField;
    private JTextField categoryField;
    private JTextField coverImageField;
    private JCheckBox publishedCheckBox;

    public CreatePostForm() {
        setTitle("Create Post");
        setSize(650, 500);
        setLocationRelativeTo(null);

        authorField = new JTextField();
        titleField = new JTextField();
        contentArea = new JTextArea(5, 20);
        excerptField = new JTextField();
        tagsField = new JTextField();
        categoryField = new JTextField();
        coverImageField = new JTextField();
        publishedCheckBox = new JCheckBox("Published");

        JButton submitBtn = new JButton("Create Post");
        submitBtn.addActionListener(e -> createPost());

        JPanel form = new JPanel(new GridLayout(8, 2, 10, 10));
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
        form.add(submitBtn);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        wrapper.add(form, BorderLayout.CENTER);

        add(wrapper);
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

            JOptionPane.showMessageDialog(this, "Post created successfully!");
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error creating post: " + ex.getMessage());
        }
    }
}