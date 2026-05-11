/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author vict1
 */
public class Productos {
    private int idProductos;
    private String nombre;
    private double precio; 
    private int stock;
    private int idCategoria;
    
    public Productos() {
    }
    
    public Productos(int idProductos, String nombre, double precio, int stock, int idCategoria) {
        this.idProductos = idProductos;
        this.nombre = nombre; 
        this.precio = precio;
        this.stock = stock;
        this.idCategoria = idCategoria;
    }
    
    public int getIdProductos() { return idProductos; }
    public void setIdProductos(int idProductos) { this.idProductos = idProductos; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    
    public int getIdCategoria() { return idCategoria; }
    public void setIdCategoria(int idCategoria) { this.idCategoria = idCategoria; }
    
}
