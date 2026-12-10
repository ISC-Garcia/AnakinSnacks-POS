/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Tikroo
 */
public class Cliente {
    private String id_cliente;
    private String nombre;
    private String apellido_paterno;
    private String apellido_materno;
    private String numerotelefono;
    private String correo;

    public Cliente(String id_cliente, String nombre, String apellido_paterno, String apellido_materno, String numerotelefono, String correo) {
        this.id_cliente = id_cliente;
        this.nombre = nombre;
        this.apellido_paterno = apellido_paterno;
        this.apellido_materno = apellido_materno;
        this.numerotelefono = numerotelefono;
        this.correo = correo;
    }
    public Cliente(){}
    public void setId_cliente(String id_cliente) {this.id_cliente = id_cliente;}
    public void setNombre(String nombre) {this.nombre = nombre;}
    public void setApellido_paterno(String apellido_paterno) {this.apellido_paterno = apellido_paterno;}
    public void setApellido_materno(String apellido_materno) {this.apellido_materno = apellido_materno;}
    public void setNumerotelefono(String numerotelefono) {this.numerotelefono = numerotelefono;}
    public void setCorreo(String correo) {this.correo = correo;}
    public String getId_cliente() {return id_cliente;}
    public String getNombre() {return nombre;}
    public String getApellido_paterno() {return apellido_paterno;}
    public String getApellido_materno() {return apellido_materno;}
    public String getNumerotelefono() {return numerotelefono;}
    public String getCorreo() {return correo;}
    
}
