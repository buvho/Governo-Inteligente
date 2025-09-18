package gov.inteligente.dao;

import gov.inteligente.model.Agendamento;
import gov.inteligente.util.DB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AgendamentoDAO {

    public void save(Agendamento a) throws SQLException {
        String sql = """
            INSERT INTO agendamentos 
            (nome, email, servico, data, cep, endereco, cidade, uf)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, a.getNome());
            ps.setString(2, a.getEmail());
            ps.setString(3, a.getServico());
            ps.setDate(4, Date.valueOf(a.getData()));
            ps.setString(5, a.getCep());
            ps.setString(6, a.getEndereco());
            ps.setString(7, a.getCidade());
            ps.setString(8, a.getUf());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    a.setId(rs.getInt(1));
                }
            }
        }
    }

    public Agendamento findById(int id) throws SQLException {
        String sql = "SELECT * FROM agendamentos WHERE id = ?";
        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return map(rs);
                }
            }
        }
        return null;
    }

    public List<Agendamento> findAll() throws SQLException {
        List<Agendamento> list = new ArrayList<>();
        String sql = "SELECT * FROM agendamentos ORDER BY data DESC";

        try (Connection conn = DB.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    private Agendamento map(ResultSet rs) throws SQLException {
        Agendamento a = new Agendamento();
        a.setId(rs.getInt("id"));
        a.setNome(rs.getString("nome"));
        a.setEmail(rs.getString("email"));
        a.setServico(rs.getString("servico"));
        a.setData(rs.getDate("data").toLocalDate());
        a.setCep(rs.getString("cep"));
        a.setEndereco(rs.getString("endereco"));
        a.setCidade(rs.getString("cidade"));
        a.setUf(rs.getString("uf"));
        return a;
    }
}
