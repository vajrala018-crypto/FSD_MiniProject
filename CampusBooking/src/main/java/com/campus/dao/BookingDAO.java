package com.campus.dao;

import com.campus.model.Booking;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    /** True if an active booking overlaps the requested slot. Two slots overlap when newStart < oldEnd AND newEnd > oldStart. */
    public boolean isClash(int resourceId, Date date, Time start, Time end) throws SQLException {
        String sql = "SELECT COUNT(*) FROM bookings WHERE resource_id = ? AND booking_date = ? "
                   + "AND status NOT IN ('REJECTED','CANCELLED') AND ? < end_time AND ? > start_time";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, resourceId);
            ps.setDate(2, date);
            ps.setTime(3, start);
            ps.setTime(4, end);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }

    public void add(Booking b) throws SQLException {
        String sql = "INSERT INTO bookings (user_id, resource_id, booking_date, start_time, end_time, purpose, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, 'PENDING')";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, b.getUserId());
            ps.setInt(2, b.getResourceId());
            ps.setDate(3, b.getBookingDate());
            ps.setTime(4, b.getStartTime());
            ps.setTime(5, b.getEndTime());
            ps.setString(6, b.getPurpose());
            ps.executeUpdate();
        }
    }

    public List<Booking> getByUser(int userId) throws SQLException {
        String sql = "SELECT b.*, r.name AS resource_name FROM bookings b "
                   + "JOIN resources r ON b.resource_id = r.id WHERE b.user_id = ? "
                   + "ORDER BY b.booking_date DESC, b.start_time";
        List<Booking> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs, false));
            }
        }
        return list;
    }

    public List<Booking> getAll() throws SQLException {
        String sql = "SELECT b.*, r.name AS resource_name, u.name AS user_name FROM bookings b "
                   + "JOIN resources r ON b.resource_id = r.id JOIN users u ON b.user_id = u.id "
                   + "ORDER BY FIELD(b.status,'PENDING','APPROVED','REJECTED','CANCELLED'), b.booking_date, b.start_time";
        List<Booking> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs, true));
        }
        return list;
    }

    public void updateStatus(int id, String status) throws SQLException {
        String sql = "UPDATE bookings SET status = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void cancel(int bookingId, int userId) throws SQLException {
        String sql = "UPDATE bookings SET status = 'CANCELLED' WHERE id = ? AND user_id = ? "
                   + "AND status IN ('PENDING','APPROVED')";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            ps.setInt(2, userId);
            ps.executeUpdate();
        }
    }

    private Booking map(ResultSet rs, boolean withUser) throws SQLException {
        Booking b = new Booking();
        b.setId(rs.getInt("id"));
        b.setUserId(rs.getInt("user_id"));
        b.setResourceId(rs.getInt("resource_id"));
        b.setBookingDate(rs.getDate("booking_date"));
        b.setStartTime(rs.getTime("start_time"));
        b.setEndTime(rs.getTime("end_time"));
        b.setPurpose(rs.getString("purpose"));
        b.setStatus(rs.getString("status"));
        b.setResourceName(rs.getString("resource_name"));
        if (withUser) b.setUserName(rs.getString("user_name"));
        return b;
    }
}
