package com.revconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.revconnect.util.DBConnection;

public class NotificationDao {

    public void addNotification(int userId, String message) throws Exception {
        String sql =
                "INSERT INTO notifications VALUES (notif_seq.NEXTVAL, ?, ?)";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, userId);
        ps.setString(2, message);

        ps.executeUpdate();
    }

    public void viewNotifications(int userId) throws Exception {
        String sql =
                "SELECT notification_id, message FROM notifications " +
                        "WHERE user_id=? ORDER BY notification_id DESC";

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();

        System.out.println("---- Notifications ----");
        while (rs.next()) {
            System.out.println("• " + rs.getString("message"));
        }
    }

    public void clearNotifications(int userId) throws Exception {
        String sql = "DELETE FROM notifications WHERE user_id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, userId);
        ps.executeUpdate();
    }
}
