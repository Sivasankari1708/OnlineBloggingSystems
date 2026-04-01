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

public class ReportDAO {

    private final MongoCollection<Document> reportCollection;
    private final MongoCollection<Document> postCollection;

    public ReportDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        reportCollection = db.getCollection("reports");
        postCollection = db.getCollection("posts");
    }

    public void createReport(String reporterId, String postId, String reason, String description) {

        if (!ObjectId.isValid(postId)) {
            System.out.println("Invalid post ID format.");
            return;
        }

        Document post = postCollection.find(eq("_id", new ObjectId(postId))).first();
        if (post == null) {
            System.out.println("Post not found.");
            return;
        }

        Document report = new Document("reporterId", reporterId)
                .append("postId", postId)
                .append("reason", reason)
                .append("description", description)
                .append("status", "PENDING")
                .append("reviewedBy", null)
                .append("reviewedAt", null)
                .append("reportedAt", Instant.now().toString());

        reportCollection.insertOne(report);
        System.out.println("Report created successfully!");
    }

    public void getReportsByPost(String postId) {
        FindIterable<Document> reports = reportCollection
                .find(eq("postId", postId))
                .sort(descending("reportedAt"));

        boolean found = false;

        for (Document report : reports) {
            found = true;
            System.out.println(report.toJson());
        }

        if (!found) {
            System.out.println("No reports found for this post.");
        }
    }

    public void getPendingReports() {
        FindIterable<Document> reports = reportCollection
                .find(eq("status", "PENDING"))
                .sort(descending("reportedAt"));

        boolean found = false;

        for (Document report : reports) {
            found = true;
            System.out.println(report.toJson());
        }

        if (!found) {
            System.out.println("No pending reports found.");
        }
    }

    public void updateReportStatus(String reportId, String newStatus, String reviewedBy) {
        try {
            if (!ObjectId.isValid(reportId)) {
                System.out.println("Invalid report ID format.");
                return;
            }

            Document report = reportCollection.find(eq("_id", new ObjectId(reportId))).first();

            if (report == null) {
                System.out.println("Report not found.");
                return;
            }

            reportCollection.updateOne(
                    eq("_id", new ObjectId(reportId)),
                    new Document("$set", new Document("status", newStatus)
                            .append("reviewedBy", reviewedBy)
                            .append("reviewedAt", Instant.now().toString()))
            );

            System.out.println("Report status updated successfully!");
        } catch (Exception e) {
            System.out.println("Error while updating report status.");
        }
    }
}