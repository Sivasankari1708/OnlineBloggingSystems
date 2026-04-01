package com.onlineblogging.onlinebloggingsystems.main;

import com.onlineblogging.onlinebloggingsystems.dao.DraftDAO;
import com.onlineblogging.onlinebloggingsystems.dao.PostDAO;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        PostDAO postDAO = new PostDAO();
        DraftDAO draftDAO = new DraftDAO();

        draftDAO.createDraft(
                "Kaarunya",
                "Draft on MongoDB Indexing",
                "This is my draft content.",
                "A draft about indexing.",
                Arrays.asList("mongodb", "indexing"),
                "Database",
                "https://example.com/draft-cover.jpg"
        );

        System.out.println("\n--- ALL DRAFTS BEFORE PUBLISH ---");
        draftDAO.getAllDrafts();

        // Replace with a real draft id from MongoDB output
        // draftDAO.publishDraftToPost("PUT_REAL_DRAFT_ID_HERE");

        System.out.println("\n--- ALL POSTS AFTER PUBLISH ---");
        postDAO.getAllPosts();

        System.out.println("\n--- ALL DRAFTS AFTER PUBLISH ---");
        draftDAO.getAllDrafts();
    }
}