package com.onlineblogging.onlinebloggingsystems;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;
import org.neo4j.driver.Session;

public class Neo4jTest {

    public static void main(String[] args) {

        Driver driver = GraphDatabase.driver(
                "bolt://localhost:7687",
                AuthTokens.basic("neo4j", "harini2005")
        );

        try (Session session = driver.session()) {

            session.run(
                    "CREATE (u:User {id:'U1'})"
            );

            System.out.println("Neo4j connection successful!");
        }

        driver.close();
    }
}