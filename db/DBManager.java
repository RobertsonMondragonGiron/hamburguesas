package com.burger.db;

import java.sql.*;

public class DBManager {
    private static final String URL =
            "jdbc:mariadb://127.0.0.1:3306/hamburguesas_db" +
                    "?createDatabaseIfNotExist=true" +
                    "&useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = ""; // cambia si tienes contraseña

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void initSchema() {
        String sql = """
            CREATE TABLE IF NOT EXISTS clientes (
              id_cliente INT AUTO_INCREMENT PRIMARY KEY,
              nombre VARCHAR(100) NOT NULL,
              direccion VARCHAR(150),
              telefono VARCHAR(20)
            );
            CREATE TABLE IF NOT EXISTS empleados (
              id_empleado INT AUTO_INCREMENT PRIMARY KEY,
              nombre VARCHAR(100) NOT NULL,
              cargo VARCHAR(50) NOT NULL
            );
            CREATE TABLE IF NOT EXISTS productos (
              id INT AUTO_INCREMENT PRIMARY KEY,
              nombre VARCHAR(50) NOT NULL,
              stock INT NOT NULL
            );
            CREATE TABLE IF NOT EXISTS tipo_hamburguesa (
              id INT AUTO_INCREMENT PRIMARY KEY,
              nombre VARCHAR(50) NOT NULL,
              precio DECIMAL(10,2) NOT NULL
            );
            CREATE TABLE IF NOT EXISTS ventas (
              id INT AUTO_INCREMENT PRIMARY KEY,
              cliente_id INT,
              empleado_id INT,
              fecha DATETIME DEFAULT CURRENT_TIMESTAMP,
              FOREIGN KEY (cliente_id) REFERENCES clientes(id_cliente),
              FOREIGN KEY (empleado_id) REFERENCES empleados(id_empleado)
            );
            CREATE TABLE IF NOT EXISTS detalle_ventas (
              id INT AUTO_INCREMENT PRIMARY KEY,
              venta_id INT,
              hamburguesa_id INT,
              cantidad INT NOT NULL,
              subtotal DECIMAL(10,2) NOT NULL,
              FOREIGN KEY (venta_id) REFERENCES ventas(id),
              FOREIGN KEY (hamburguesa_id) REFERENCES tipo_hamburguesa(id)
            );
            CREATE TABLE IF NOT EXISTS receta (
              id INT AUTO_INCREMENT PRIMARY KEY,
              hamburguesa_id INT,
              producto_id INT,
              cantidad INT NOT NULL,
              FOREIGN KEY (hamburguesa_id) REFERENCES tipo_hamburguesa(id),
              FOREIGN KEY (producto_id) REFERENCES productos(id)
            );
            """;
        try (Connection c = getConnection(); Statement st = c.createStatement()) {
            for (String s : sql.split(";")) {
                if (!s.trim().isEmpty()) st.execute(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}