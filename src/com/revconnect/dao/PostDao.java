package com.revconnect.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.revconnect.util.DBConnection;

public class PostDao {

    // =========================
    // CREATE POST (PROCEDURE)
    // =========================
    public void createPost(int userId, String content) throws Exception {

        Connection con = DBConnection.getConnection();

        CallableStatement cs =
                con.prepareCall("{ call post_pkg.add_post(?, ?) }");

        cs.setInt(1, userId);
        cs.setString(2, content);

        cs.execute();
    }

    // =========================
    // VIEW MY POSTS
    // =========================
    public void viewMyPosts(int userId) throws Exception {

        String sql =
                "SELECT post_id, content " +
                        "FROM posts " +
                        "WHERE user_id = ? " +
                        "ORDER BY post_id DESC";

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        System.out.println("---- My Posts ----");

        while (rs.next()) {
            System.out.println("Post ID: " + rs.getInt("post_id"));
            System.out.println("Content: " + rs.getString("content"));
            System.out.println("------------------");
        }
    }

    // =========================
    // VIEW FEED
    // =========================
    public void viewFeed(int userId) throws Exception {

        String sql =
                "SELECT p.post_id, p.content, u.username " +
                        "FROM posts p " +
                        "JOIN follows f ON p.user_id = f.followed_id " +
                        "JOIN users u ON u.user_id = p.user_id " +
                        "WHERE f.follower_id = ? " +
                        "ORDER BY p.post_id DESC";

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        System.out.println("---- Feed ----");

        while (rs.next()) {
            System.out.println("Post ID: " + rs.getInt("post_id"));
            System.out.println(rs.getString("username") + ": " + rs.getString("content"));
            System.out.println("------------------");
        }
    }

    // =========================
    // GET POST OWNER (FOR NOTIFICATION)
    // =========================
    public int getPostOwnerId(int postId) throws Exception {

        String sql = "SELECT user_id FROM posts WHERE post_id = ?";

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, postId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getInt("user_id");
        }
        return 0;
    }
}
