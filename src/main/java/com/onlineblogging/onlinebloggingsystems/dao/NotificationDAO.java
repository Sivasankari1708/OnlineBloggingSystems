package com.onlineblogging.onlinebloggingsystems.dao;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.onlineblogging.onlinebloggingsystems.db.MongoConnection;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.time.Instant;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Filters.and;
import static com.mongodb.client.model.Sorts.descending;
import static com.mongodb.client.model.Updates.set;

public class NotificationDAO {

    private final MongoCollection<Document> notificationCollection;

    public NotificationDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        notificationCollection = db.getCollection("notifications");
    }

    public void createNotification(String userId, String type, String referenceId, String message) {

        Document notification = new Document("userId", userId)
                .append("type", type)
                .append("referenceId", referenceId)
                .append("message", message)
                .append("read", false)
                .append("createdAt", Instant.now().toString());

        notificationCollection.insertOne(notification);
        System.out.println("Notification created successfully!");
    }

    public void getNotificationsByUser(String userId) {
        FindIterable<Document> notifications = notificationCollection
                .find(eq("userId", userId))
                .sort(descending("createdAt"));

        boolean found = false;

        for (Document notification : notifications) {
            found = true;
            System.out.println(notification.toJson());
        }

        if (!found) {
            System.out.println("No notifications found for this user.");
        }
    }

    public void getUnreadNotificationsByUser(String userId) {
        FindIterable<Document> notifications = notificationCollection
                .find(and(eq("userId", userId), eq("read", false)))
                .sort(descending("createdAt"));

        boolean found = false;

        for (Document notification : notifications) {
            found = true;
            System.out.println(notification.toJson());
        }

        if (!found) {
            System.out.println("No unread notifications found for this user.");
        }
    }

    public void markAsRead(String notificationId) {
        try {
            if (!ObjectId.isValid(notificationId)) {
                System.out.println("Invalid notification ID format.");
                return;
            }

            Document notification = notificationCollection.find(eq("_id", new ObjectId(notificationId))).first();

            if (notification == null) {
                System.out.println("Notification not found.");
                return;
            }

            notificationCollection.updateOne(
                    eq("_id", new ObjectId(notificationId)),
                    set("read", true)
            );

            System.out.println("Notification marked as read successfully!");
        } catch (Exception e) {
            System.out.println("Error while marking notification as read.");
        }
    }
    
    public java.util.List<org.bson.Document> fetchNotificationsByUser(String userId) {
    java.util.List<org.bson.Document> notifications = new java.util.ArrayList<>();
    for (org.bson.Document doc : notificationCollection.find(eq("userId", userId)).sort(descending("createdAt"))) {
        notifications.add(doc);
    }
    return notifications;
}
}