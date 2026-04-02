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

    public void createUser(Document user) {
        collection.insertOne(user);
    }
}