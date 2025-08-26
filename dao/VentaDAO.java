package com.burger.dao;
import com.burger.db.DBManager;
import com.burger.model.*;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;

public class VentaDAO {
    public int save(Venta v) throws SQLException {
        Connection c = DBManager.getConnection();
        c.setAutoCommit(false);
        try {
            PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO ventas(cliente_id,empleado_id) VALUES (?,?)",
                    Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, v.clienteId());
            ps.setInt(2, v.empleadoId());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            int ventaId = rs.getInt(1);

            ProductoDAO prodDao = new ProductoDAO();
            for (DetalleVenta d : v.detalles()) {
                ps = c.prepareStatement(
                        "INSERT INTO detalle_ventas(venta_id,hamburguesa_id,cantidad,subtotal) VALUES (?,?,?,?)");
                ps.setInt(1, ventaId);
                ps.setInt(2, d.hamburguesaId());
                ps.setInt(3, d.cantidad());
                ps.setBigDecimal(4, d.subtotal());
                ps.executeUpdate();
                prodDao.subtractIngredientsFor(c, d.hamburguesaId(), d.cantidad());
            }
            c.commit();
            return ventaId;
        } catch (Exception ex) {
            c.rollback();
            throw ex;
        } finally {
            c.setAutoCommit(true);
        }
    }

    public List<Venta> findByPeriod(LocalDateTime from, LocalDateTime to) throws SQLException {
        List<Venta> list = new ArrayList<>();
        String sql = """
            SELECT v.id, v.cliente_id, v.empleado_id, v.fecha,
                   d.hamburguesa_id, d.cantidad, d.subtotal
            FROM ventas v
            JOIN detalle_ventas d ON v.id = d.venta_id
            WHERE v.fecha BETWEEN ? AND ?
            ORDER BY v.id
            """;
        try (Connection c = DBManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setTimestamp(1, Timestamp.valueOf(from));
            ps.setTimestamp(2, Timestamp.valueOf(to));
            ResultSet rs = ps.executeQuery();
            Map<Integer, Venta> map = new LinkedHashMap<>();
            while (rs.next()) {
                int vid = rs.getInt("id");
                Venta venta = map.computeIfAbsent(vid, k -> new Venta(
                        k,
                        rs.getInt("cliente_id"),
                        rs.getInt("empleado_id"),
                        rs.getTimestamp("fecha").toLocalDateTime(),
                        new ArrayList<>()
                ));
                venta.detalles().add(new DetalleVenta(
                        rs.getInt("hamburguesa_id"),
                        rs.getInt("cantidad"),
                        rs.getBigDecimal("subtotal")));
            }
            list.addAll(map.values());
        }
        return list;
    }
}