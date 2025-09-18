package gov.inteligente.util;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import java.io.File;
import java.sql.Connection;
import java.sql.SQLException;

public class DB {
    private static HikariDataSource ds;

    static {
        try {
            // Print inicial para confirmar que entrou no bloco static
            System.err.println("[DB] Iniciando bloco static...");

            // Diretório seguro para armazenar o banco
            String userDir = System.getProperty("user.home");
            File dataDir = new File(userDir, "governo-data");
            if (!dataDir.exists()) {
                boolean created = dataDir.mkdirs();
                System.err.println("[DB] Pasta de dados criada? " + created + " -> " + dataDir.getAbsolutePath());
            } else {
                System.err.println("[DB] Pasta de dados já existe: " + dataDir.getAbsolutePath());
            }

            // Configuração HikariCP

            HikariConfig cfg = new HikariConfig();
            String jdbcUrl = "jdbc:h2:" + new File(dataDir, "governo").getAbsolutePath() + ";AUTO_SERVER=TRUE;MODE=PostgreSQL";
            cfg.setJdbcUrl(jdbcUrl);
            cfg.setUsername("sa");
            cfg.setPassword("");
            cfg.setMaximumPoolSize(10);
            cfg.setPoolName("HikariPool-Governo");
            cfg.setDriverClassName("org.h2.Driver");
            // Inicializa o pool
            ds = new HikariDataSource(cfg);
            System.err.println("[DB] HikariCP inicializado com sucesso!");

            // Teste rápido de conexão
            try (Connection conn = ds.getConnection()) {
                System.err.println("[DB] Conexão de teste estabelecida com sucesso!");
            }

        } catch (SQLException e) {
            System.err.println("[DB] Erro ao conectar no banco:");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("[DB] Erro inesperado ao inicializar o pool:");
            e.printStackTrace();
        }
    }

    // Retorna conexão do pool
    public static Connection getConnection() throws SQLException {
        if (ds == null) {
            throw new SQLException("HikariDataSource não foi inicializado!");
        }
        return ds.getConnection();
    }

    // Retorna o DataSource
    public static DataSource getDataSource() {
        return ds;
    }
}
