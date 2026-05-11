/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author vict1
 */
public class Pedidos {
    private int idPedidos;
    private Date fecha;
    private int idCliente;
    private BigDecimal total;
    
    public Pedidos() {
    }
    
    public Pedidos(int idPedidos, Date fecha, int idCliente, BigDecimal total) {
        this.idPedidos = idPedidos;
        this.fecha = fecha;
        this.idCliente = idCliente;
        this.total = total;
    }

    public int getIdPedidos() {
        return idPedidos;
    }

    public void setIdPedidos(int idPedidos) {
        this.idPedidos = idPedidos;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
      
}
