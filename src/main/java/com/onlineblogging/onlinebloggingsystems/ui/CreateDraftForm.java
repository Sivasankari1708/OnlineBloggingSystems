package com.onlineblogging.onlinebloggingsystems.ui;

import com.onlineblogging.onlinebloggingsystems.dao.DraftDAO;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;

public class CreateDraftForm extends JFrame {

    private JTextField authorField;
    private JTextField titleField;
    private JTextArea contentArea;
    private JTextField excerptField;
    private JTextField tagsField;
    private JTextField categoryField;
    private JTextField coverImageField;

    public CreateDraftForm() {
        setTitle("Create Draft");
        setSize(650, 450);
        setLocationRelativeTo(null);

        authorField = new JTextField();
        titleField = new JTextField();
        contentArea = new JTextArea(5, 20);
        excerptField = new JTextField();
        tagsField = new JTextField();
        categoryField = new JTextField();
        coverImageField = new JTextField();

        JButton submitBtn = new JButton("Save Draft");
        submitBtn.addActionListener(e -> createDraft());

        JPanel form = new JPanel(new GridLayout(7, 2, 10, 10));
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

        JPanel wrapper = new JPanel(new BorderLayout(10, 10));
        wrapper.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        wrapper.add(form, BorderLayout.CENTER);
        wrapper.add(submitBtn, BorderLayout.SOUTH);

        add(wrapper);
    }

    private void createDraft() {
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

            DraftDAO dao = new DraftDAO();
            dao.createDraft(authorId, title, content, excerpt, tags, categoryName, coverImageURL);

            JOptionPane.showMessageDialog(this, "Draft saved successfully!");
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error saving draft: " + ex.getMessage());
        }
    }
}