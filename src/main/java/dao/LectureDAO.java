package dao;

import db.DBConnection;
import model.Lecture;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LectureDAO {

    public List<Lecture> getLecturesByTeacher(int teacherId) {
        List<Lecture> list = new ArrayList<>();
        String sql = "SELECT * FROM lectures WHERE teacher_id = ? ORDER BY lecture_date DESC, lecture_time DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, teacherId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<Lecture> getAllLectures() {
        List<Lecture> list = new ArrayList<>();
        String sql = "SELECT l.*, u.name AS teacher_name FROM lectures l " +
                     "JOIN users u ON l.teacher_id = u.user_id " +
                     "ORDER BY l.lecture_date DESC, l.lecture_time DESC";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Lecture l = mapRow(rs);
                l.setTeacherName(rs.getString("teacher_name"));
                list.add(l);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public Lecture getLectureById(int id) {
        String sql = "SELECT l.*, u.name AS teacher_name FROM lectures l " +
                     "JOIN users u ON l.teacher_id = u.user_id WHERE l.lecture_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Lecture l = mapRow(rs);
                l.setTeacherName(rs.getString("teacher_name"));
                return l;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public boolean addLecture(Lecture l) {
        String sql = "INSERT INTO lectures (title, subject, description, teacher_id, lecture_date, lecture_time) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, l.getTitle());
            ps.setString(2, l.getSubject());
            ps.setString(3, l.getDescription());
            ps.setInt(4, l.getTeacherId());
            ps.setDate(5, l.getLectureDate());
            ps.setTime(6, l.getLectureTime());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public boolean updateLecture(Lecture l) {
        String sql = "UPDATE lectures SET title=?, subject=?, description=?, lecture_date=?, lecture_time=? " +
                     "WHERE lecture_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, l.getTitle());
            ps.setString(2, l.getSubject());
            ps.setString(3, l.getDescription());
            ps.setDate(4, l.getLectureDate());
            ps.setTime(5, l.getLectureTime());
            ps.setInt(6, l.getLectureId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public boolean deleteLecture(int lectureId) {
        String sql = "DELETE FROM lectures WHERE lecture_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, lectureId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    private Lecture mapRow(ResultSet rs) throws SQLException {
        return new Lecture(
            rs.getInt("lecture_id"),
            rs.getString("title"),
            rs.getString("subject"),
            rs.getString("description"),
            rs.getInt("teacher_id"),
            rs.getDate("lecture_date"),
            rs.getTime("lecture_time")
        );
    }
}
