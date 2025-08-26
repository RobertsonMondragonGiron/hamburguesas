package com.burger.dao;
import com.burger.db.DBManager;
import java.sql.*;

public class RecetaDAO {
    public void insert(int hamId, int prodId, int cant) throws SQLException {
        String sql = "INSERT INTO receta(hamburguesa_id,producto_id,cantidad) VALUES (?,?,?)";
        try (Connection c = DBManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, hamId);
            ps.setInt(2, prodId);
            ps.setInt(3, cant);
            ps.executeUpdate();
        }
    }
}