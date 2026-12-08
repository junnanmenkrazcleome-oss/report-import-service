package com.northstar.reports;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class H2SmokeTest {
    @Test
    void insertsAndReadsRowFromH2() throws Exception {
        try (Connection conn = DriverManager.getConnection("jdbc:h2:mem:smoke", "sa", "")) {
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("CREATE TABLE report_item (id INT PRIMARY KEY, label VARCHAR(100))");
            }
            try (PreparedStatement insert = conn.prepareStatement("INSERT INTO report_item (id, label) VALUES (?, ?)")) {
                insert.setInt(1, 1);
                insert.setString(2, "first-item");
                insert.executeUpdate();
            }
            try (PreparedStatement query = conn.prepareStatement("SELECT label FROM report_item WHERE id = ?")) {
                query.setInt(1, 1);
                try (ResultSet rs = query.executeQuery()) {
                    assertTrue(rs.next());
                    assertEquals("first-item", rs.getString("label"));
                }
            }
        }
    }
}
