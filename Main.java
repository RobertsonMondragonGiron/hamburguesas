package com.burger;

import com.burger.db.Bootstrap;
import com.burger.db.DBManager;
import com.burger.service.VentaService;
import com.burger.service.ReportService;

import java.sql.SQLException;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            DBManager.initSchema();
            Bootstrap.run(); // datos iniciales (solo la 1ª vez)
            VentaService vs = new VentaService();
            ReportService rs = new ReportService();
            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("""
                    === Hamburguesas App ===
                    1. Nueva venta
                    2. Reporte diario
                    3. Salir
                    """);
                switch (sc.nextInt()) {
                    case 1 -> nuevaVenta(sc, vs);
                    case 2 -> rs.printDailyReport();
                    case 3 -> { return; }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void nuevaVenta(Scanner sc, VentaService vs) throws SQLException {
        System.out.print("Id cliente: "); int c = sc.nextInt();
        System.out.print("Id empleado: "); int e = sc.nextInt();
        System.out.print("¿Cuántas Hamburguesas Especiales? "); int qty = sc.nextInt();
        int id = vs.registrarVenta(c, e, Map.of(1, qty));
        System.out.println("Venta registrada con id " + id);
    }
}