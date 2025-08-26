package com.burger.model;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
public record Venta(int id, int clienteId, int empleadoId,
                    LocalDateTime fecha, List<DetalleVenta> detalles) {
    public BigDecimal total() {
        return detalles.stream()
                .map(DetalleVenta::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
