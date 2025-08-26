package com.burger.dao;
import com.burger.db.DBManager;
import java.sql.*;

public class ProductoDAO {
    public int insert(String nombre, int stock) throws SQLException {
        String sql = "INSERT INTO productos(nombre,stock) VALUES (?,?)";
        try (Connection c = DBManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre);
            ps.setInt(2, stock);
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            return rs.getInt(1);
        }
    }

    public boolean isEmpty() throws SQLException {
        try (Connection c = DBManager.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM productos")) {
            rs.next();
            return rs.getInt(1) == 0;
        }
    }

    public void subtractIngredientsFor(Connection c, int hambId, int qty) throws SQLException {
        String sql = """
            UPDATE productos p
            JOIN receta r ON p.id = r.producto_id
            SET p.stock = p.stock - (r.cantidad * ?)
            WHERE r.hamburguesa_id = ?
            """;
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, qty);
            ps.setInt(2, hambId);
            ps.executeUpdate();
        }
    }
}