package com.fasthostel.dao;

import com.fasthostel.models.Complaint;
import com.fasthostel.utils.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ComplaintDAO {

    public boolean addComplaint(Complaint complaint) {
        String sql = "INSERT INTO complaints (student_id, title, description, status, submitted_date) VALUES (?, ?, ?, ?, ?)";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, complaint.getStudentId());
            ps.setString(2, complaint.getTitle());
            ps.setString(3, complaint.getDescription());
            ps.setString(4, complaint.getStatus());
            ps.setDate(5, complaint.getSubmittedDate());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error adding complaint: " + e.getMessage());
            return false;
        }
    }

    public List<Complaint> getAllComplaints() {
        List<Complaint> complaints = new ArrayList<>();
        String sql = "SELECT c.*, s.name as student_name FROM complaints c " +
                "JOIN students s ON c.student_id = s.student_id";
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                complaints.add(extractComplaint(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching complaints: " + e.getMessage());
        }
        return complaints;
    }

    public List<Complaint> getComplaintsByStudent(int studentId) {
        List<Complaint> complaints = new ArrayList<>();
        String sql = "SELECT c.*, s.name as student_name FROM complaints c " +
                "JOIN students s ON c.student_id = s.student_id " +
                "WHERE c.student_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                complaints.add(extractComplaint(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching student complaints: " + e.getMessage());
        }
        return complaints;
    }

    public boolean updateComplaintStatus(int complaintId, String status) {
        String sql = "UPDATE complaints SET status = ? WHERE complaint_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, complaintId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating complaint: " + e.getMessage());
            return false;
        }
    }

    private Complaint extractComplaint(ResultSet rs) throws SQLException {
        Complaint c = new Complaint(
                rs.getInt("complaint_id"),
                rs.getInt("student_id"),
                rs.getString("title"),
                rs.getString("description"),
                rs.getString("status"),
                rs.getDate("submitted_date")
        );
        c.setStudentName(rs.getString("student_name"));
        return c;
    }
}