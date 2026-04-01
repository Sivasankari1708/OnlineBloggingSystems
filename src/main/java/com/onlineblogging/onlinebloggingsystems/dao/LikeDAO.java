package com.onlineblogging.onlinebloggingsystems.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.onlineblogging.onlinebloggingsystems.db.MongoConnection;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.time.Instant;

import static com.mongodb.client.model.Filters.and;
import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Updates.inc;

public class LikeDAO {

    private final MongoCollection<Document> likeCollection;
    private final MongoCollection<Document> postCollection;

    public LikeDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        likeCollection = db.getCollection("likes");
        postCollection = db.getCollection("posts");
    }

    public void likePost(String userId, String postId) {

        if (!ObjectId.isValid(postId)) {
            System.out.println("Invalid post ID format.");
            return;
        }

        Document post = postCollection.find(eq("_id", new ObjectId(postId))).first();
        if (post == null) {
            System.out.println("Post not found.");
            return;
        }

        Document existing = likeCollection.find(
                and(eq("userId", userId), eq("postId", postId))
        ).first();

        if (existing != null) {
            System.out.println("Already liked.");
            return;
        }

        Document like = new Document("userId", userId)
                .append("postId", postId)
                .append("createdAt", Instant.now().toString());

        likeCollection.insertOne(like);

        postCollection.updateOne(
                eq("_id", new ObjectId(postId)),
                inc("likesCount", 1)
        );

        System.out.println("Post liked successfully!");
    }

    public void unlikePost(String userId, String postId) {

        if (!ObjectId.isValid(postId)) {
            System.out.println("Invalid post ID format.");
            return;
        }

        Document existing = likeCollection.find(
                and(eq("userId", userId), eq("postId", postId))
        ).first();

        if (existing == null) {
            System.out.println("Like not found.");
            return;
        }

        likeCollection.deleteOne(
                and(eq("userId", userId), eq("postId", postId))
        );

        postCollection.updateOne(
                eq("_id", new ObjectId(postId)),
                inc("likesCount", -1)
        );

        System.out.println("Post unliked successfully!");
    }

    public void isLiked(String userId, String postId) {
        Document existing = likeCollection.find(
                and(eq("userId", userId), eq("postId", postId))
        ).first();

        if (existing != null) {
            System.out.println("User has liked this post.");
        } else {
            System.out.println("User has NOT liked this post.");
        }
    }
}