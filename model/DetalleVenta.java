package com.burger.model;
import java.math.BigDecimal;
public record DetalleVenta(int hamburguesaId, int cantidad, BigDecimal subtotal) {}