package com.onlineblogging.onlinebloggingsystems.dao;

import com.onlineblogging.onlinebloggingsystems.db.Neo4jConnection;
import org.neo4j.driver.Driver;
import org.neo4j.driver.Session;
import org.neo4j.driver.Result;
import org.neo4j.driver.Record;
import org.neo4j.driver.Values;

import java.util.ArrayList;
import java.util.List;

public class FollowGraphDAO {

    private Driver driver;

    public FollowGraphDAO() {
        driver = Neo4jConnection.getDriver();
    }

    // FOLLOW USER
    public void followUser(String followerId, String followingId) {

        try (Session session = driver.session()) {

            session.run(
                "MERGE (a:User {id:$follower}) " +
                "MERGE (b:User {id:$following}) " +
                "MERGE (a)-[:FOLLOWS]->(b)",
                Values.parameters(
                        "follower", followerId,
                        "following", followingId
                )
            );
        }
    }

    // UNFOLLOW USER
    public void unfollowUser(String followerId, String followingId) {

        try (Session session = driver.session()) {

            session.run(
                "MATCH (a:User {id:$follower})-[r:FOLLOWS]->(b:User {id:$following}) DELETE r",
                Values.parameters(
                        "follower", followerId,
                        "following", followingId
                )
            );
        }
    }

    // GET FOLLOWERS
    public List<String> getFollowers(String userId) {

        List<String> followers = new ArrayList<>();

        try (Session session = driver.session()) {

            Result result = session.run(
                    "MATCH (u:User {id:$id})<-[:FOLLOWS]-(f) RETURN f.id",
                    Values.parameters("id", userId)
            );

            while (result.hasNext()) {
                Record record = result.next();
                followers.add(record.get("f.id").asString());
            }
        }

        return followers;
    }

    // GET FOLLOWING
    public List<String> getFollowing(String userId) {

        List<String> following = new ArrayList<>();

        try (Session session = driver.session()) {

            Result result = session.run(
                    "MATCH (u:User {id:$id})-[:FOLLOWS]->(f) RETURN f.id",
                    Values.parameters("id", userId)
            );

            while (result.hasNext()) {
                Record record = result.next();
                following.add(record.get("f.id").asString());
            }
        }

        return following;
    }
}

