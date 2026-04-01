package com.onlineblogging.onlinebloggingsystems.dao;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.onlineblogging.onlinebloggingsystems.db.MongoConnection;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.time.Instant;

import static com.mongodb.client.model.Filters.and;
import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Sorts.descending;

public class BookmarkDAO {

    private final MongoCollection<Document> bookmarkCollection;
    private final MongoCollection<Document> postCollection;

    public BookmarkDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        bookmarkCollection = db.getCollection("bookmarks");
        postCollection = db.getCollection("posts");
    }

    public void bookmarkPost(String userId, String postId) {

        if (!ObjectId.isValid(postId)) {
            System.out.println("Invalid post ID format.");
            return;
        }

        Document post = postCollection.find(eq("_id", new ObjectId(postId))).first();
        if (post == null) {
            System.out.println("Post not found.");
            return;
        }

        Document existing = bookmarkCollection.find(
                and(eq("userId", userId), eq("postId", postId))
        ).first();

        if (existing != null) {
            System.out.println("Post already bookmarked.");
            return;
        }

        Document bookmark = new Document("userId", userId)
                .append("postId", postId)
                .append("savedAt", Instant.now().toString());

        bookmarkCollection.insertOne(bookmark);
        System.out.println("Post bookmarked successfully!");
    }

    public void removeBookmark(String userId, String postId) {

        if (!ObjectId.isValid(postId)) {
            System.out.println("Invalid post ID format.");
            return;
        }

        Document existing = bookmarkCollection.find(
                and(eq("userId", userId), eq("postId", postId))
        ).first();

        if (existing == null) {
            System.out.println("Bookmark not found.");
            return;
        }

        bookmarkCollection.deleteOne(
                and(eq("userId", userId), eq("postId", postId))
        );

        System.out.println("Bookmark removed successfully!");
    }

    public void isBookmarked(String userId, String postId) {
        Document existing = bookmarkCollection.find(
                and(eq("userId", userId), eq("postId", postId))
        ).first();

        if (existing != null) {
            System.out.println("User has bookmarked this post.");
        } else {
            System.out.println("User has NOT bookmarked this post.");
        }
    }

    public void getBookmarksByUser(String userId) {
        FindIterable<Document> bookmarks = bookmarkCollection
                .find(eq("userId", userId))
                .sort(descending("savedAt"));

        boolean found = false;

        for (Document bookmark : bookmarks) {
            found = true;
            System.out.println(bookmark.toJson());
        }

        if (!found) {
            System.out.println("No bookmarks found for this user.");
        }
    }
}