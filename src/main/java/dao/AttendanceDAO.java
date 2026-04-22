package dao;

import db.DBConnection;
import model.Attendance;

import java.sql.*;
import java.util.*;

public class AttendanceDAO {

    public void markAttendance(int lectureId, Map<Integer, String> attendanceMap) {
        String sql = "INSERT INTO attendance (lecture_id, student_id, status) VALUES (?, ?, ?) " +
                     "ON DUPLICATE KEY UPDATE status = VALUES(status)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            for (Map.Entry<Integer, String> entry : attendanceMap.entrySet()) {
                ps.setInt(1, lectureId);
                ps.setInt(2, entry.getKey());
                ps.setString(3, entry.getValue());
                ps.addBatch();
            }
            ps.executeBatch();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Attendance> getAttendanceByStudent(int studentId) {
        List<Attendance> list = new ArrayList<>();
        String sql = "SELECT a.*, l.title AS lecture_title FROM attendance a " +
                     "JOIN lectures l ON a.lecture_id = l.lecture_id " +
                     "WHERE a.student_id = ? ORDER BY a.marked_on DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Attendance att = new Attendance();
                att.setAttId(rs.getInt("att_id"));
                att.setLectureId(rs.getInt("lecture_id"));
                att.setLectureTitle(rs.getString("lecture_title"));
                att.setStudentId(rs.getInt("student_id"));
                att.setStatus(rs.getString("status"));
                att.setMarkedOn(rs.getTimestamp("marked_on"));
                list.add(att);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<Attendance> getAttendanceByLecture(int lectureId) {
        List<Attendance> list = new ArrayList<>();
        String sql = "SELECT a.*, u.name AS student_name FROM attendance a " +
                     "JOIN users u ON a.student_id = u.user_id " +
                     "WHERE a.lecture_id = ? ORDER BY u.name";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, lectureId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Attendance att = new Attendance();
                att.setAttId(rs.getInt("att_id"));
                att.setStudentId(rs.getInt("student_id"));
                att.setStudentName(rs.getString("student_name"));
                att.setStatus(rs.getString("status"));
                att.setMarkedOn(rs.getTimestamp("marked_on"));
                list.add(att);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public double getAttendancePercentage(int studentId) {
        String sql = "SELECT COUNT(*) AS total, " +
                     "SUM(CASE WHEN status = 'Present' THEN 1 ELSE 0 END) AS present " +
                     "FROM attendance WHERE student_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int total   = rs.getInt("total");
                int present = rs.getInt("present");
                return total == 0 ? 0.0 : (present * 100.0 / total);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return 0.0;
    }
}
