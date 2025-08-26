package com.burger.dao;
import com.burger.db.DBManager;
import java.math.BigDecimal;
import java.sql.*;

public class HamburguesaDAO {
    public int insert(String nombre, BigDecimal precio) throws SQLException {
        String sql = "INSERT INTO tipo_hamburguesa(nombre,precio) VALUES (?,?)";
        try (Connection c = DBManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre);
            ps.setBigDecimal(2, precio);
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            return rs.getInt(1);
        }
    }

    public BigDecimal getPrecio(int id) throws SQLException {
        String sql = "SELECT precio FROM tipo_hamburguesa WHERE id=?";
        try (Connection c = DBManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getBigDecimal(1);
        }
    }
}