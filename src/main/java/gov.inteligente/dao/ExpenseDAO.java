package gov.inteligente.dao;

import gov.inteligente.model.Expense;
import gov.inteligente.util.DB;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO {
    public List<Expense> findRecent(int limit) throws SQLException {
        String sql = "SELECT id, date, category, description, valor FROM despesas ORDER BY date DESC LIMIT ?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, limit);
            ResultSet rs = ps.executeQuery();
            List<Expense> list = new ArrayList<>();
            while (rs.next()) {
                Expense e = new Expense();
                e.setId(rs.getInt("id"));
                e.setDate(rs.getDate("date").toLocalDate());
                e.setCategory(rs.getString("category"));
                e.setDescription(rs.getString("description"));
                e.setValor(rs.getDouble("valor"));
                list.add(e);
            }
            return list;
        }
    }
}
