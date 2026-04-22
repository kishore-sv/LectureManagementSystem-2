package dao;

import db.DBConnection;
import model.Material;

import java.sql.*;
import java.util.*;

public class MaterialDAO {

    public boolean addMaterial(int lectureId, String fileName, String filePath) {
        String sql = "INSERT INTO materials (lecture_id, file_name, file_path) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, lectureId);
            ps.setString(2, fileName);
            ps.setString(3, filePath);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public List<Material> getMaterialsByLecture(int lectureId) {
        List<Material> list = new ArrayList<>();
        String sql = "SELECT * FROM materials WHERE lecture_id = ? ORDER BY uploaded_on DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, lectureId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<Material> getAllMaterials() {
        List<Material> list = new ArrayList<>();
        String sql = "SELECT m.*, l.title AS lecture_title FROM materials m " +
                     "JOIN lectures l ON m.lecture_id = l.lecture_id " +
                     "ORDER BY m.uploaded_on DESC";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Material m = mapRow(rs);
                m.setLectureTitle(rs.getString("lecture_title"));
                list.add(m);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean deleteMaterial(int materialId) {
        String sql = "DELETE FROM materials WHERE material_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, materialId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public Material getMaterialById(int materialId) {
        String sql = "SELECT * FROM materials WHERE material_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, materialId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    private Material mapRow(ResultSet rs) throws SQLException {
        Material m = new Material();
        m.setMaterialId(rs.getInt("material_id"));
        m.setLectureId(rs.getInt("lecture_id"));
        m.setFileName(rs.getString("file_name"));
        m.setFilePath(rs.getString("file_path"));
        m.setUploadedOn(rs.getTimestamp("uploaded_on"));
        return m;
    }
}
