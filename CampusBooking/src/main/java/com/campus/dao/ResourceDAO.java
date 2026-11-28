package com.campus.dao;

import com.campus.model.Resource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResourceDAO {
    public List<Resource> getAll() throws SQLException {
        List<Resource> list = new ArrayList<>();
        String sql = "SELECT id, name, type, capacity, location FROM resources ORDER BY name";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Resource r = new Resource();
                r.setId(rs.getInt("id"));
                r.setName(rs.getString("name"));
                r.setType(rs.getString("type"));
                r.setCapacity(rs.getInt("capacity"));
                r.setLocation(rs.getString("location"));
                list.add(r);
            }
        }
        return list;
    }

    public void add(Resource r) throws SQLException {
        String sql = "INSERT INTO resources (name, type, capacity, location) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, r.getName());
            ps.setString(2, r.getType());
            ps.setInt(3, r.getCapacity());
            ps.setString(4, r.getLocation());
            ps.executeUpdate();
        }
    }
}
