package com.burger.dao;
import com.burger.db.DBManager;
import com.burger.model.Cliente;
import java.sql.*;

public class ClienteDAO {
    public int insert(String nombre, String dir, String tel) throws SQLException {
        String sql = "INSERT INTO clientes(nombre,direccion,telefono) VALUES (?,?,?)";
        try (Connection c = DBManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre);
            ps.setString(2, dir);
            ps.setString(3, tel);
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            return rs.getInt(1);
        }
    }
}