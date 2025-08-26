package com.burger.dao;
import com.burger.db.DBManager;
import java.sql.*;

public class EmpleadoDAO {
    public int insert(String nombre, String cargo) throws SQLException {
        String sql = "INSERT INTO empleados(nombre,cargo) VALUES (?,?)";
        try (Connection c = DBManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre);
            ps.setString(2, cargo);
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            return rs.getInt(1);
        }
    }
}