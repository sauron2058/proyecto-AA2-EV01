/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package sena.app;

import controlador.ClientesControlador;
import modelo.Dao.ClientesDao;
import vista.FrmClientes;

/**
 *
 * @author vict1
 */
public class Tro_Store {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        FrmClientes vista = new FrmClientes();
        ClientesDao clientesDao = new ClientesDao();
        
        ClientesControlador controlador = new ClientesControlador(vista, clientesDao);
        
        vista.setVisible(true);
    }
}
