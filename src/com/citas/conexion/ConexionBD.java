package com.citas.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    // Configuré los datos
    private static final String URL = "jdbc:mysql://localhost:3306/gestion_citas?serverTimezone=UTC";
    private static final String USER = "root"; // Usuario de MySQL
    private static final String PASSWORD = "Bangtan1234567*"; // 
    
    // Método para obtener la conexión
    public static Connection conectar() {
        Connection conexion = null;
        try {
            // Le decimos a Java qué Driver usar
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Intentamos conectarnos
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("¡Conexión exitosa a la base de datos!");
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el Driver de MySQL.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos: " + e.getMessage());
            e.printStackTrace();
        }
        return conexion;
    }
}