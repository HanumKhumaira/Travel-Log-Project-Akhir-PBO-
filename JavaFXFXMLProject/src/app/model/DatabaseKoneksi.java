package app.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseKoneksi {
    // Sesuaikan user dan password postgres kamu!
    private static final String URL = "jdbc:postgresql://localhost:5432/travel_db";
    private static final String USER = "postgres"; 
    private static final String PASSWORD = "151515"; 

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void initDatabase() {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("✓ Berhasil terhubung ke database PostgreSQL!");
                createTableIfNotExists(conn);
            }
        } catch (SQLException e) {
            System.err.println("✗ Gagal koneksi: " + e.getMessage());
        }
    }

    private static void createTableIfNotExists(Connection conn) {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS travels (" +
                "id SERIAL PRIMARY KEY," +
                "travel_type VARCHAR(50)," +
                "name VARCHAR(255)," +
                "travel_date VARCHAR(50)," +
                "place VARCHAR(255)," +
                "duration VARCHAR(100)," +
                "mood VARCHAR(50)," +
                "weather VARCHAR(50)," +
                "expectation TEXT," +
                "reality TEXT," +
                "rating INTEGER," +
                "note TEXT," +
                "photo_path VARCHAR(500)" +
                ");";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(createTableSQL);
            System.out.println("✓ Tabel 'travels' siap digunakan!");
        } catch (SQLException e) {
            System.err.println("✗ Gagal membuat tabel: " + e.getMessage());
        }
    }
}