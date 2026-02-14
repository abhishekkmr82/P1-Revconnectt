package com.revconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.revconnect.util.DBConnection;

public class LikeDao {

    public void likePost(int postId, int userId) throws Exception {
        String sql = "INSERT INTO likes VALUES (like_seq.NEXTVAL, ?, ?)";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, postId);
        ps.setInt(2, userId);

        ps.executeUpdate();
    }

    public void unlikePost(int postId, int userId) throws Exception {
        String sql = "DELETE FROM likes WHERE post_id=? AND user_id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, postId);
        ps.setInt(2, userId);

        ps.executeUpdate();
    }

    public int getLikeCount(int postId) throws Exception {
        String sql = "SELECT COUNT(*) FROM likes WHERE post_id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, postId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getInt(1);
        }
        return 0;
    }
}
