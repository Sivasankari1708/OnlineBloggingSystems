package com.onlineblogging.onlinebloggingsystems.ui;

import com.onlineblogging.onlinebloggingsystems.dao.PostDAO;
import org.bson.Document;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewPostsForm extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public ViewPostsForm() {
        setTitle("View Posts");
        setSize(950, 400);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(new String[]{
                "Post ID", "Author ID", "Title", "Category", "Likes", "Comments", "Published"
        }, 0);

        table = new JTable(model);
        loadPosts();

        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void loadPosts() {
        model.setRowCount(0);

        PostDAO dao = new PostDAO();
        List<Document> posts = dao.fetchAllPosts();

        for (Document post : posts) {
            model.addRow(new Object[]{
                    post.getObjectId("_id"),
                    post.getString("authorId"),
                    post.getString("title"),
                    post.getString("categoryName"),
                    post.getInteger("likesCount", 0),
                    post.getInteger("commentsCount", 0),
                    post.getBoolean("published", false)
            });
        }
    }
}