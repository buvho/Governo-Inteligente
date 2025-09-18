package gov.inteligente.dao;

import gov.inteligente.model.Service;
import gov.inteligente.util.DB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceDAO {

    public List<Service> search(String q) throws SQLException {
        String sql = "SELECT id, name, description FROM servicos " +
                "WHERE LOWER(name) LIKE ? OR LOWER(description) LIKE ? " +
                "ORDER BY name";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            String like = "%" + q.toLowerCase() + "%";
            ps.setString(1, like);
            ps.setString(2, like);

            ResultSet rs = ps.executeQuery();
            List<Service> list = new ArrayList<>();

            while (rs.next()) {
                Service s = new Service();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setDescription(rs.getString("description"));
                list.add(s);
            }

            return list;
        }
    }

    public List<Service> findAll() throws SQLException {
        String sql = "SELECT id, name, description FROM servicos ORDER BY name";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Service> list = new ArrayList<>();

            while (rs.next()) {
                Service s = new Service();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setDescription(rs.getString("description"));
                list.add(s);
            }

            return list;
        }
    }
}
