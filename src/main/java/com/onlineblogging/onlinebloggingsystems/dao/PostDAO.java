package com.onlineblogging.onlinebloggingsystems.dao;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.onlineblogging.onlinebloggingsystems.db.MongoConnection;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Filters.and;
import static com.mongodb.client.model.Sorts.descending;
import static com.mongodb.client.model.Updates.set;

public class PostDAO {

    private final MongoCollection<Document> postCollection;

    public PostDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        postCollection = db.getCollection("posts");
    }

    public void createPost(String authorId,
                           String title,
                           String content,
                           String excerpt,
                           List<String> tags,
                           String categoryName,
                           String coverImageURL,
                           boolean published) {

        Instant now = Instant.now();

        List<Document> media = new ArrayList<>();
        List<Document> commentsPreview = new ArrayList<>();

        Document post = new Document("authorId", authorId)
                .append("title", title)
                .append("content", content)
                .append("excerpt", excerpt)
                .append("media", media)
                .append("tags", tags)
                .append("categoryName", categoryName)
                .append("coverImageURL", coverImageURL)
                .append("likesCount", 0)
                .append("viewsCount", 0)
                .append("sharesCount", 0)
                .append("commentsCount", 0)
                .append("commentsPreview", commentsPreview)
                .append("published", published)
                .append("deleted", false)
                .append("createdDate", now.toString())
                .append("updatedDate", now.toString())
                .append("publishedDate", published ? now.toString() : null);

        postCollection.insertOne(post);
        System.out.println("Post inserted successfully!");
    }

    public void getAllPosts() {
        FindIterable<Document> posts = postCollection.find();

        for (Document post : posts) {
            System.out.println(post.toJson());
        }
    }

    public void getPostById(String postId) {
        try {
            Document post = postCollection.find(eq("_id", new ObjectId(postId))).first();

            if (post != null) {
                System.out.println("Post found:");
                System.out.println(post.toJson());
            } else {
                System.out.println("Post not found.");
            }
        } catch (Exception e) {
            System.out.println("Invalid post ID format.");
        }
    }

    public void getPostsByAuthor(String authorId) {
        FindIterable<Document> posts = postCollection
                .find(and(eq("authorId", authorId), eq("deleted", false)))
                .sort(descending("createdDate"));

        boolean found = false;

        for (Document post : posts) {
            found = true;
            System.out.println(post.toJson());
        }

        if (!found) {
            System.out.println("No posts found for this author.");
        }
    }

    public void getPublishedPosts() {
        FindIterable<Document> posts = postCollection
                .find(and(eq("published", true), eq("deleted", false)))
                .sort(descending("publishedDate"));

        boolean found = false;

        for (Document post : posts) {
            found = true;
            System.out.println(post.toJson());
        }

        if (!found) {
            System.out.println("No published posts found.");
        }
    }

    public void updatePost(String postId,
                           String newTitle,
                           String newContent,
                           String newExcerpt,
                           List<String> newTags,
                           String newCategoryName,
                           String newCoverImageURL) {

        try {
            Instant now = Instant.now();

            Document post = postCollection.find(eq("_id", new ObjectId(postId))).first();

            if (post == null) {
                System.out.println("Post not found.");
                return;
            }

            postCollection.updateOne(
                    eq("_id", new ObjectId(postId)),
                    new Document("$set", new Document("title", newTitle)
                            .append("content", newContent)
                            .append("excerpt", newExcerpt)
                            .append("tags", newTags)
                            .append("categoryName", newCategoryName)
                            .append("coverImageURL", newCoverImageURL)
                            .append("updatedDate", now.toString()))
            );

            System.out.println("Post updated successfully!");
        } catch (Exception e) {
            System.out.println("Invalid post ID format.");
        }
    }

    public void softDeletePost(String postId) {
        try {
            Document post = postCollection.find(eq("_id", new ObjectId(postId))).first();

            if (post == null) {
                System.out.println("Post not found.");
                return;
            }

            postCollection.updateOne(
                    eq("_id", new ObjectId(postId)),
                    set("deleted", true)
            );

            System.out.println("Post soft deleted successfully!");
        } catch (Exception e) {
            System.out.println("Invalid post ID format.");
        }
    }
    
    public java.util.List<org.bson.Document> fetchAllPosts() {
    java.util.List<org.bson.Document> posts = new java.util.ArrayList<>();
    for (org.bson.Document doc : postCollection.find()) {
        posts.add(doc);
    }
    return posts;
}
}