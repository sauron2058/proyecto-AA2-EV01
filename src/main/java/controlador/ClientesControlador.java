/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import modelo.Clientes;
import modelo.Dao.ClientesDao;
import vista.FrmClientes;

/**
 *
 * @author vict1
 */
public class ClientesControlador implements ActionListener {
    private ClientesDao clientesDao;
    private FrmClientes vista;
    
    public ClientesControlador(FrmClientes vista, ClientesDao clientesDao) {
        this.vista = vista;
        this.clientesDao = clientesDao;
        
        this.vista.getBtnGuardar().addActionListener(this);
        this.vista.getBtnListar().addActionListener(this);
        this.vista.getBtnActualizar().addActionListener(this);
        this.vista.getBtnEliminar().addActionListener(this);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.getBtnGuardar()) {

            guardarCliente();
        }

        if (e.getSource() == vista.getBtnListar()) {

            listarCliente();
        }

        if (e.getSource() == vista.getBtnActualizar()) {

            actualizarCliente();
        }

        if (e.getSource() == vista.getBtnEliminar()) {

            eliminarCliente();
        }
    }
     
     public void guardarCliente() {
        String nombre = vista.getTxtnombrecliente().getText().trim();
        String correo = vista.getTxtcorreo().getText().trim();
        String telefono = vista.getTxttelefono().getText().trim();
        String direccion = vista.getTxtdireccion().getText().trim();
        
      Clientes cliente = new Clientes();

        cliente.setNombre(nombre);
        cliente.setCorreo(correo);
        cliente.setTelefono(telefono);
        cliente.setDireccion(direccion);

        clientesDao.guardarCliente(cliente);

        System.out.println("Cliente guardado correctamente"); 
        
         limpiarCampos();

        listarCliente();
    } 
    
    public void listarCliente() {
        try {
            ResultSet rs = clientesDao.listarClientes();
      
            System.out.println("--- LISTA DE CLIENTES ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id_cliente") + " | " + rs.getString("nombre"));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
    }

    public void actualizarCliente() {
        try {
            String idStr = vista.getTxtidCliente().getText().trim();
            if (idStr.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Debe ingresar el ID para actualizar");
                return;
            }

            int idCliente = Integer.parseInt(idStr);
            Clientes cliente = new Clientes();
            cliente.setIdCliente(idCliente);
            cliente.setNombre(vista.getTxtnombrecliente().getText());
            cliente.setCorreo(vista.getTxtcorreo().getText());
            cliente.setTelefono(vista.getTxttelefono().getText());
            cliente.setDireccion(vista.getTxtdireccion().getText());

            clientesDao.actualizarCliente(cliente);
            limpiarCampos();
            listarCliente(); // Refrescar lista
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "El ID debe ser un número válido");
        }
    }

    public void eliminarCliente() {
        try {
            String idStr = vista.getTxtidCliente().getText().trim();
            if (idStr.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Debe ingresar el ID para eliminar");
                return;
            }

            int idCliente = Integer.parseInt(idStr);
            int confirmar = JOptionPane.showConfirmDialog(vista, "¿Está seguro de eliminar este cliente?");
            
            if (confirmar == JOptionPane.YES_OPTION) {
                clientesDao.eliminarCliente(idCliente);
                limpiarCampos();
                listarCliente(); // Refrescar lista
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "El ID debe ser un número válido");
        }
    }

    public void limpiarCampos() {
        vista.getTxtidCliente().setText("");
        vista.getTxtnombrecliente().setText("");
        vista.getTxtcorreo().setText("");
        vista.getTxttelefono().setText("");
        vista.getTxtdireccion().setText("");
    }

}
