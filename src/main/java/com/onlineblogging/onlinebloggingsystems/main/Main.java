package com.onlineblogging.onlinebloggingsystems.main;

import com.onlineblogging.onlinebloggingsystems.dao.ReportDAO;
public class Main {
    public static void main(String[] args) {
ReportDAO reportDAO = new ReportDAO();

// Replace with real postId from MongoDB
String postId = "69cce481d130461aa942e441";

reportDAO.createReport(
        "user999",
        postId,
        "SPAM",
        "This post looks misleading or spammy."
);

System.out.println("\n--- REPORTS BY POST ---");
reportDAO.getReportsByPost(postId);

System.out.println("\n--- PENDING REPORTS ---");
reportDAO.getPendingReports();

// Replace with real report id from MongoDB output
// reportDAO.updateReportStatus("PUT_REAL_REPORT_ID_HERE", "REVIEWED", "admin001");
    }
}