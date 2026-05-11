/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilidades;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author vict1
 */
public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/Tro_Store";
    private static final String USER = "root";
    private static final String PASSWORD = "osaru97768%haku";
    
    public static Connection conectar() {
        try {
            Connection conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("conexion exitosa a Mysql");
            return conexion;
        }catch (SQLException e) {
            System.out.println("Error al conectar: " + e.getMessage());
            return null;
        }
    }
}
