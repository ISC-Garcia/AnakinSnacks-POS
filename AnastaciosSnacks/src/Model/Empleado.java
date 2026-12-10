package Model;
public class Empleado {
    private String id_empleado;
    private String nombre;
    private String apellido_paterno;
    private String apellido_materno;
    private String tipo;
    private boolean permiso;
    private String contrasena;
    public Empleado(String id_empleado, String nombre, String apellido_paterno, String apellido_materno, String tipo, boolean permiso, String contrasena) {
        this.id_empleado = id_empleado;
        this.nombre = nombre;
        this.apellido_paterno = apellido_paterno;
        this.apellido_materno = apellido_materno;
        this.tipo = tipo;
        this.permiso = permiso;
        this.contrasena = contrasena;
    }
    public Empleado(String id_empleado,String contrasena) {
        this.id_empleado = id_empleado;
        this.contrasena = contrasena;
    }
    public Empleado(){}
    //GETTER
    public String getId_empleado() {return id_empleado;}
    public String getNombre() {return nombre;}
    public String getApellido_paterno() {return apellido_paterno;}
    public String getApellido_materno() {return apellido_materno;}
    public String getTipo() {return tipo;}
    public boolean isPermiso() {return permiso;}
    public String getContrasena() {return contrasena;}
    //SETTER
    public void setId_empleado(String id_empleado) {this.id_empleado = id_empleado;}
    public void setNombre(String nombre) {this.nombre = nombre;}
    public void setApellido_paterno(String apellido_paterno) {this.apellido_paterno = apellido_paterno;}
    public void setApellido_materno(String apellido_materno) {this.apellido_materno = apellido_materno;}
    public void setTipo(String tipo) {this.tipo = tipo;}
    public void setPermiso(boolean permiso) {this.permiso = permiso;}
    public void setContrasena(String contrasena) {this.contrasena = contrasena;}
    
}
