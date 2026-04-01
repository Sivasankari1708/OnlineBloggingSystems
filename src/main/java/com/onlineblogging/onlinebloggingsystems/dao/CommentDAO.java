package com.onlineblogging.onlinebloggingsystems.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.onlineblogging.onlinebloggingsystems.db.MongoConnection;
import org.bson.Document;

import java.util.Date;

public class CommentDAO {public class FollowDAO {


    private MongoCollection<Document> collection;

    public FollowDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        collection = db.getCollection("follows");
    }

    public void followUser(String followerId, String followingId) {

        Document follow = new Document()
                .append("followerId", followerId)
                .append("followingId", followingId)
                .append("followedAt", new Date());

        collection.insertOne(follow);
    }
}