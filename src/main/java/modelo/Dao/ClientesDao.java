/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.Clientes;
import utilidades.Conexion;

/**
 *
 * @author vict1
 */
public class ClientesDao {
    
    private Connection conexion;
    
    public ClientesDao() {
        this.conexion = Conexion.conectar();
    }
    
    public void guardarCliente(Clientes cliente) {
        String sql = "INSERT INTO clientes (nombre, correo, telefono, direccion) VALUES(?,?,?,?)";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, cliente.getNombre());
            stmt.setString(2, cliente.getCorreo());
            stmt.setString(3, cliente.getTelefono());
            stmt.setString(4, cliente.getDireccion());
            stmt.executeUpdate();
            System.out.println("Cliente guardado exitosamente");
        
        } catch (SQLException e) {
            System.out.println("Error al guardar el cliente" + e.getMessage());
        }
    }
    
    public ResultSet listarClientes() {

    String sql = "SELECT * FROM clientes";

    try {PreparedStatement stmt = conexion.prepareStatement(sql);

        return stmt.executeQuery();

    } catch (SQLException e) {

        System.out.println("Error al listar clientes: " + e.getMessage());

        return null;
       }
    }
    
    
    public void actualizarCliente(Clientes cliente) {

        String sql =
            "UPDATE clientes " +
            "SET nombre=?, correo=?, telefono=?, direccion=? " +
            "WHERE id_cliente=?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNombre());
            stmt.setString(2, cliente.getCorreo());
            stmt.setString(3, cliente.getTelefono());
            stmt.setString(4, cliente.getDireccion());
            stmt.setInt(5, cliente.getIdCliente());

            stmt.executeUpdate();

            System.out.println("Cliente actualizado correctamente");

        } catch (SQLException e) {

            System.out.println("Error al actualizar cliente" + e.getMessage());
        }
    }
     
      public void eliminarCliente(int idCliente) {

        String sql = "DELETE FROM clientes WHERE id_cliente=?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {

            stmt.setInt(1, idCliente);

            stmt.executeUpdate();

            System.out.println("Cliente eliminado correctamente");

        } catch (SQLException e) {

            System.out.println("Error al eliminar cliente: " + e.getMessage());
        }
    }
}
