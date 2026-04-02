package com.onlineblogging.onlinebloggingsystems.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.FindIterable;
import com.onlineblogging.onlinebloggingsystems.db.MongoConnection;
import org.bson.Document;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class CommentDAO {

    private MongoCollection<Document> collection;

    public CommentDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        collection = db.getCollection("comments");
    }

    // Add a comment or reply
    public void addComment(Document comment) {
        collection.insertOne(comment);
    }

    // Get all comments for a post
    public List<Document> getCommentsForPost(String postId) {

        List<Document> comments = new ArrayList<>();

        FindIterable<Document> result =
                collection.find(new Document("postId", postId));

        for (Document doc : result) {
            comments.add(doc);
        }

        return comments;
    }

    // Get replies for a comment
    public List<Document> getReplies(String parentCommentId) {

        List<Document> replies = new ArrayList<>();

        FindIterable<Document> result =
                collection.find(new Document("parentCommentId", parentCommentId));

        for (Document doc : result) {
            replies.add(doc);
        }

        return replies;
    }
}