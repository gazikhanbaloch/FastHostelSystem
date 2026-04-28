package com.fasthostel.dao;

import com.fasthostel.models.Booking;
import com.fasthostel.utils.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    public boolean addBooking(Booking booking) {
        String sql = "INSERT INTO bookings (student_id, room_id, booking_date, check_in, check_out, status) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, booking.getStudentId());
            ps.setInt(2, booking.getRoomId());
            ps.setDate(3, booking.getBookingDate());
            ps.setDate(4, booking.getCheckIn());
            ps.setDate(5, booking.getCheckOut());
            ps.setString(6, booking.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error adding booking: " + e.getMessage());
            return false;
        }
    }

    public List<Booking> getAllBookings() {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT b.*, s.name as student_name, r.room_number " +
                "FROM bookings b " +
                "JOIN students s ON b.student_id = s.student_id " +
                "JOIN rooms r ON b.room_id = r.room_id";
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                bookings.add(extractBooking(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching bookings: " + e.getMessage());
        }
        return bookings;
    }

    public List<Booking> getBookingsByStudent(int studentId) {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT b.*, s.name as student_name, r.room_number " +
                "FROM bookings b " +
                "JOIN students s ON b.student_id = s.student_id " +
                "JOIN rooms r ON b.room_id = r.room_id " +
                "WHERE b.student_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                bookings.add(extractBooking(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching student bookings: " + e.getMessage());
        }
        return bookings;
    }

    public boolean updateBookingStatus(int bookingId, String status) {
        String sql = "UPDATE bookings SET status = ? WHERE booking_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, bookingId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating booking: " + e.getMessage());
            return false;
        }
    }

    private Booking extractBooking(ResultSet rs) throws SQLException {
        Booking b = new Booking(
                rs.getInt("booking_id"),
                rs.getInt("student_id"),
                rs.getInt("room_id"),
                rs.getDate("booking_date"),
                rs.getDate("check_in"),
                rs.getDate("check_out"),
                rs.getString("status")
        );
        b.setStudentName(rs.getString("student_name"));
        b.setRoomNumber(rs.getString("room_number"));
        return b;
    }
}