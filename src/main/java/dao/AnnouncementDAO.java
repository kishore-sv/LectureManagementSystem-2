package dao;

import db.DBConnection;
import model.Announcement;

import java.sql.*;
import java.util.*;

public class AnnouncementDAO {

    public boolean addAnnouncement(int teacherId, String title, String content) {
        String sql = "INSERT INTO announcements (teacher_id, title, content) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, teacherId);
            ps.setString(2, title);
            ps.setString(3, content);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public List<Announcement> getAllAnnouncements() {
        List<Announcement> list = new ArrayList<>();
        String sql = "SELECT a.*, u.name AS teacher_name FROM announcements a " +
                     "JOIN users u ON a.teacher_id = u.user_id " +
                     "ORDER BY a.posted_on DESC";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Announcement ann = new Announcement();
                ann.setAnnId(rs.getInt("ann_id"));
                ann.setTeacherId(rs.getInt("teacher_id"));
                ann.setTeacherName(rs.getString("teacher_name"));
                ann.setTitle(rs.getString("title"));
                ann.setContent(rs.getString("content"));
                ann.setPostedOn(rs.getTimestamp("posted_on"));
                list.add(ann);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean deleteAnnouncement(int annId) {
        String sql = "DELETE FROM announcements WHERE ann_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, annId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
}
