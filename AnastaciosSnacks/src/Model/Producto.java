/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JTable;

/**
 *
 * @author Tikroo
 */
public class Producto {
    private String id_producto;
    private String nombre;
    private double precioEmpleado;
    private double precioInvitado;
    private int stock;
    private Date fechaCaducidad;
    private String categoria;
    // Setters
    public void setId_producto(String id_producto) { this.id_producto = id_producto; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPrecioEmpleado(double precioEmpleado) { this.precioEmpleado = precioEmpleado; }
    public void setPrecioInvitado(double precioInvitado) { this.precioInvitado = precioInvitado; }
    public void setStock(int stock) { this.stock = stock; }
    public void setFechaCaducidad(Date fechaCaducidad) { this.fechaCaducidad = fechaCaducidad; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    // Getters
    public String getId_producto() { return id_producto; }
    public String getNombre() { return nombre; }
    public double getPrecioEmpleado() { return precioEmpleado; }
    public double getPrecioInvitado() { return precioInvitado; }
    public int getStock() { return stock; }
    public Date getFechaCaducidad() { return fechaCaducidad; }
    public String getCategoria() { return categoria; }
    // Constructor
    public Producto(){}
    public Producto(String id_producto, String nombre, double precioEmpleado, double precioInvitado, 
                    int stock, Date fechaCaducidad, String categoria) {
        this.id_producto = id_producto;
        this.nombre = nombre;
        this.precioEmpleado = precioEmpleado;
        this.precioInvitado = precioInvitado;
        this.stock = stock;
        this.fechaCaducidad = fechaCaducidad;
        this.categoria = categoria;
    }
    public Producto(String nombre, double precioEmpleado, int stock) {
        this.nombre = nombre;
        this.precioEmpleado = precioEmpleado;
         this.stock = stock;
    }
    public Producto(String id_producto, String nombre, double precioEmpleado, Date fechaCaducidad, int stock) {
        this.id_producto = id_producto;
        this.nombre = nombre;
        this.precioEmpleado = precioEmpleado;
        this.fechaCaducidad = fechaCaducidad;
        this.stock = stock;
    }

    public Producto(String nombre, Date fechaCaducidad, int stock) {
        this.nombre = nombre;
        this.fechaCaducidad = fechaCaducidad;
        this.stock = stock;
    } 
    
}
