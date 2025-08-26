package com.burger.db;

import com.burger.dao.*;

import java.math.BigDecimal;
import java.sql.SQLException;

public class Bootstrap {
    public static void run() {
        try {
            if (!new ProductoDAO().isEmpty()) return; // ya inicializado

            ProductoDAO pdao = new ProductoDAO();
            int pan    = pdao.insert("Pan", 100);
            int queso  = pdao.insert("Queso", 45);
            int carne  = pdao.insert("Carne", 60);
            int lechuga= pdao.insert("Lechuga", 20);

            HamburguesaDAO hdao = new HamburguesaDAO();
            int hamId = hdao.insert("Especial", new BigDecimal("120"));

            RecetaDAO rdao = new RecetaDAO();
            rdao.insert(hamId, pan, 1);
            rdao.insert(hamId, queso, 1);
            rdao.insert(hamId, carne, 1);
            rdao.insert(hamId, lechuga, 1);

            ClienteDAO cdao = new ClienteDAO();
            cdao.insert("Cliente Contado", null, null);

            EmpleadoDAO edao = new EmpleadoDAO();
            edao.insert("Juan", "Mesero");
            edao.insert("Ana", "Cajera");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}