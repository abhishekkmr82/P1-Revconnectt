package com.revconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.revconnect.util.DBConnection;

public class CommentDao {

    public void addComment(int postId, int userId, String content) throws Exception {
        String sql = "INSERT INTO comments VALUES (comment_seq.NEXTVAL, ?, ?, ?)";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, postId);
        ps.setInt(2, userId);
        ps.setString(3, content);

        ps.executeUpdate();
    }

    public void viewComments(int postId) throws Exception {
        String sql =
                "SELECT u.username, c.content FROM comments c " +
                        "JOIN users u ON c.user_id = u.user_id " +
                        "WHERE c.post_id=? ORDER BY c.comment_id";

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, postId);
        ResultSet rs = ps.executeQuery();

        System.out.println("---- Comments ----");
        while (rs.next()) {
            System.out.println(rs.getString("username") + ": "
                    + rs.getString("content"));
        }
    }
}
