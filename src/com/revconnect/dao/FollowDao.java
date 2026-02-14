package com.revconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.revconnect.util.DBConnection;

public class FollowDao {

    public void followUser(int followerId, int followedId) throws Exception {
        String sql = "INSERT INTO follows VALUES (?, ?)";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, followerId);
        ps.setInt(2, followedId);

        ps.executeUpdate();
    }

    public void unfollowUser(int followerId, int followedId) throws Exception {
        String sql = "DELETE FROM follows WHERE follower_id=? AND followed_id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, followerId);
        ps.setInt(2, followedId);

        ps.executeUpdate();
    }

    public void viewFollowing(int userId) throws Exception {
        String sql =
                "SELECT u.user_id, u.username FROM users u " +
                        "JOIN follows f ON u.user_id = f.followed_id " +
                        "WHERE f.follower_id=?";

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(rs.getInt("user_id") +
                    " - " +
                    rs.getString("username"));
        }
    }
}
