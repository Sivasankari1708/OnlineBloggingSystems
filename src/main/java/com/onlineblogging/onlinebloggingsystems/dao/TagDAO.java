package com.onlineblogging.onlinebloggingsystems.dao;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.onlineblogging.onlinebloggingsystems.db.MongoConnection;
import org.bson.Document;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Sorts.descending;
import static com.mongodb.client.model.Updates.inc;

public class TagDAO {

    private final MongoCollection<Document> tagCollection;

    public TagDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        tagCollection = db.getCollection("tags");
    }

    public void createTag(String name) {
        String cleanedName = name.toLowerCase().trim();

        Document existing = tagCollection.find(eq("name", cleanedName)).first();

        if (existing != null) {
            System.out.println("Tag already exists.");
            return;
        }

        Document tag = new Document("name", cleanedName)
                .append("usageCount", 0);

        tagCollection.insertOne(tag);
        System.out.println("Tag created successfully!");
    }

    public void getAllTags() {
        FindIterable<Document> tags = tagCollection.find().sort(descending("usageCount"));

        boolean found = false;

        for (Document tag : tags) {
            found = true;
            System.out.println(tag.toJson());
        }

        if (!found) {
            System.out.println("No tags found.");
        }
    }

    public void getTagByName(String name) {
        Document tag = tagCollection.find(eq("name", name.toLowerCase())).first();

        if (tag != null) {
            System.out.println(tag.toJson());
        } else {
            System.out.println("Tag not found.");
        }
    }

    public void incrementUsage(String name) {
        String cleanedName = name.toLowerCase().trim();

        Document existing = tagCollection.find(eq("name", cleanedName)).first();

        if (existing == null) {
            System.out.println("Tag not found.");
            return;
        }

        tagCollection.updateOne(eq("name", cleanedName), inc("usageCount", 1));
        System.out.println("Tag usage incremented successfully!");
    }
}