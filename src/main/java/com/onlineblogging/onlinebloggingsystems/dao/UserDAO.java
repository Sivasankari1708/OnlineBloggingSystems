package com.onlineblogging.onlinebloggingsystems.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.onlineblogging.onlinebloggingsystems.db.MongoConnection;
import org.bson.Document;

import java.util.Date;

public class UserDAO {

    private MongoCollection<Document> collection;

    public UserDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        collection = db.getCollection("users");
    }

    public void createUser(String userId, String username, String email,
                           String passwordHash, String name, String pronouns,
                           String shortBio, String aboutPageContent,
                           String profileImageURL, String customDomain,
                           String role) {

        Document user = new Document()
                .append("userId", userId)
                .append("username", username)
                .append("email", email)
                .append("passwordHash", passwordHash)
                .append("name", name)
                .append("pronouns", pronouns)
                .append("shortBio", shortBio)
                .append("aboutPageContent", aboutPageContent)
                .append("profileImageURL", profileImageURL)
                .append("customDomain", customDomain)
                .append("joinedDate", new Date())
                .append("lastLoginAt", new Date())
                .append("isActive", true)
                .append("role", role);

        collection.insertOne(user);
    }
}