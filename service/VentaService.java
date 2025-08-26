package com.burger.service;
import com.burger.dao.*;
import com.burger.model.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.*;

public class VentaService {
    private final VentaDAO dao = new VentaDAO();
    private final HamburguesaDAO hamDao = new HamburguesaDAO();

    public int registrarVenta(int clienteId, int empleadoId, Map<Integer,Integer> hamb) throws SQLException {
        List<DetalleVenta> detalles = new ArrayList<>();
        for (var e : hamb.entrySet()) {
            BigDecimal p = hamDao.getPrecio(e.getKey());
            detalles.add(new DetalleVenta(e.getKey(), e.getValue(),
                    p.multiply(BigDecimal.valueOf(e.getValue()))));
        }
        return dao.save(new Venta(0, clienteId, empleadoId, null, detalles));
    }
}