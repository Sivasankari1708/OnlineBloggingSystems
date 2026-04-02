package com.onlineblogging.onlinebloggingsystems.db;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;

public class Neo4jConnection {

    private static Driver driver;

    static {
        driver = GraphDatabase.driver(
                "bolt://localhost:7687",
                AuthTokens.basic("neo4j", "harini2005")
        );
    }

    public static Driver getDriver() {
        return driver;
    }
}