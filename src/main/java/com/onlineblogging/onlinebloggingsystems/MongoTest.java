package com.onlineblogging.onlinebloggingsystems;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoTest {
    public static void main(String[] args) {
        try (MongoClient client = MongoClients.create("mongodb://127.0.0.1:27017")) {
            MongoDatabase db = client.getDatabase("blogging_system");
            System.out.println("Connected successfully!");
            System.out.println("DB Name: " + db.getName());
        }
    }
}