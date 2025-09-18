package gov.inteligente.dao;

import gov.inteligente.model.ContactMessage;
import gov.inteligente.util.DB;

import java.sql.*;
import java.time.LocalDateTime;

public class ContactDAO {
    public void save(ContactMessage m) throws SQLException {
        String sql = "INSERT INTO contatos (name, email, subject, message, created_at) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, m.getName());
            ps.setString(2, m.getEmail());
            ps.setString(3, m.getSubject());
            ps.setString(4, m.getMessage());
            ps.setTimestamp(5, Timestamp.valueOf(m.getCreatedAt()));
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) m.setId(rs.getInt(1));
        }
    }
}
