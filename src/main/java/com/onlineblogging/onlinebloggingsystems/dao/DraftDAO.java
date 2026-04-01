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
import static com.mongodb.client.model.Sorts.descending;

public class DraftDAO {

    private final MongoCollection<Document> draftCollection;

    public DraftDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        draftCollection = db.getCollection("drafts");
    }

    public void createDraft(String authorId,
                            String title,
                            String content,
                            String excerpt,
                            List<String> tags,
                            String categoryName,
                            String coverImageURL) {

        Instant now = Instant.now();

        List<Document> media = new ArrayList<>();

        Document draft = new Document("authorId", authorId)
                .append("title", title)
                .append("content", content)
                .append("excerpt", excerpt)
                .append("media", media)
                .append("tags", tags)
                .append("categoryName", categoryName)
                .append("coverImageURL", coverImageURL)
                .append("createdAt", now.toString())
                .append("lastSavedAt", now.toString());

        draftCollection.insertOne(draft);
        System.out.println("Draft inserted successfully!");
    }

    public void getAllDrafts() {
        FindIterable<Document> drafts = draftCollection.find();

        for (Document draft : drafts) {
            System.out.println(draft.toJson());
        }
    }

    public void getDraftById(String draftId) {
        try {
            Document draft = draftCollection.find(eq("_id", new ObjectId(draftId))).first();

            if (draft != null) {
                System.out.println("Draft found:");
                System.out.println(draft.toJson());
            } else {
                System.out.println("Draft not found.");
            }
        } catch (Exception e) {
            System.out.println("Invalid draft ID format.");
        }
    }

    public void getDraftsByAuthor(String authorId) {
        FindIterable<Document> drafts = draftCollection
                .find(eq("authorId", authorId))
                .sort(descending("lastSavedAt"));

        boolean found = false;

        for (Document draft : drafts) {
            found = true;
            System.out.println(draft.toJson());
        }

        if (!found) {
            System.out.println("No drafts found for this author.");
        }
    }

    public void updateDraft(String draftId,
                            String newTitle,
                            String newContent,
                            String newExcerpt,
                            List<String> newTags,
                            String newCategoryName,
                            String newCoverImageURL) {

        try {
            Instant now = Instant.now();

            Document draft = draftCollection.find(eq("_id", new ObjectId(draftId))).first();

            if (draft == null) {
                System.out.println("Draft not found.");
                return;
            }

            draftCollection.updateOne(
                    eq("_id", new ObjectId(draftId)),
                    new Document("$set", new Document("title", newTitle)
                            .append("content", newContent)
                            .append("excerpt", newExcerpt)
                            .append("tags", newTags)
                            .append("categoryName", newCategoryName)
                            .append("coverImageURL", newCoverImageURL)
                            .append("lastSavedAt", now.toString()))
            );

            System.out.println("Draft updated successfully!");
        } catch (Exception e) {
            System.out.println("Invalid draft ID format.");
        }
    }

    public void deleteDraft(String draftId) {
        try {
            Document draft = draftCollection.find(eq("_id", new ObjectId(draftId))).first();

            if (draft == null) {
                System.out.println("Draft not found.");
                return;
            }

            draftCollection.deleteOne(eq("_id", new ObjectId(draftId)));
            System.out.println("Draft deleted successfully!");
        } catch (Exception e) {
            System.out.println("Invalid draft ID format.");
        }
    }
    public void publishDraftToPost(String draftId) {
    try {
        Document draft = draftCollection.find(eq("_id", new ObjectId(draftId))).first();

        if (draft == null) {
            System.out.println("Draft not found.");
            return;
        }

        MongoDatabase db = MongoConnection.getDatabase();
        MongoCollection<Document> postCollection = db.getCollection("posts");

        Instant now = Instant.now();

        Document post = new Document("authorId", draft.getString("authorId"))
                .append("title", draft.getString("title"))
                .append("content", draft.getString("content"))
                .append("excerpt", draft.getString("excerpt"))
                .append("media", draft.get("media"))
                .append("tags", draft.get("tags"))
                .append("categoryName", draft.getString("categoryName"))
                .append("coverImageURL", draft.getString("coverImageURL"))
                .append("likesCount", 0)
                .append("viewsCount", 0)
                .append("sharesCount", 0)
                .append("commentsCount", 0)
                .append("commentsPreview", new ArrayList<Document>())
                .append("published", true)
                .append("deleted", false)
                .append("createdDate", now.toString())
                .append("updatedDate", now.toString())
                .append("publishedDate", now.toString());

        postCollection.insertOne(post);

        draftCollection.deleteOne(eq("_id", new ObjectId(draftId)));

        System.out.println("Draft published successfully!");
    } catch (Exception e) {
        System.out.println("Invalid draft ID format.");
    }
}
}