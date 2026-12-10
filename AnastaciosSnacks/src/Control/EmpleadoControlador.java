package Control;

import Model.ConexionBaseDatos;
import Model.Empleado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class EmpleadoControlador {
    private ConexionBaseDatos conectar;
    private JTextField usuario;
    private JTextField txt_contrasena;
    
      private JPasswordField contra;
    ValidarEntradasTextField val;
    public EmpleadoControlador(){
        //this.conectar = new ConexionBaseDatos();
        val = new ValidarEntradasTextField();
    }
     public JTextField getUsuario() {return usuario;}
    public void setUsuario(JTextField usuario) {this.usuario = usuario;}
    public JPasswordField getContra() {return contra;}
    public void setContra(JPasswordField contra) {this.contra = contra;}
    public String validarCampos() {
    // Convertir la contraseña ingresada a String
    char[] contrasenaArray = this.contra.getPassword();
    String contrasenaIngresada = new String(contrasenaArray).trim();


    // Validar que los campos no estén vacíos
    if (usuario.getText().trim().isEmpty() || contrasenaIngresada.trim().isEmpty()) {
        return "Por favor, ingrese todos los datos.";
    }

    // Validar que no sean valores predeterminados
    if (usuario.getText().equals("Ingrese su número de empleado ...") || contrasenaIngresada.equals("*************")) {
        return "Ingrese datos válidos.";
    }

    try {
        // Verificar credenciales en la base de datos
        Empleado empleado = verificarCredenciales(usuario.getText().trim(), contrasenaIngresada);

        if (empleado != null) {
            return "Inicio de sesión exitoso";
        } else {
            return "Usuario o contraseña incorrectos.";
        }
    } catch (NumberFormatException ex) {
        return "El ID del empleado debe ser un número válido.";
    } catch (Exception ex) {
        System.err.println("Error al validar credenciales: " + ex.getMessage());
        return "Ocurrió un error inesperado.";
    }
}

    
    /*-------------------------------------------------------------------------------------*/
    
    /*----------------------------------------------------------------------------*/
   public Empleado verificarCredenciales(String id_empleado, String contrasenaIngresada) {
    String consultaSQL = "SELECT * FROM empleado WHERE IdEmpleado = ?";
    this.conectar = new ConexionBaseDatos();

    Connection intento = conectar.conectar();
    if (intento == null) {
        return null;
    }
    try (Connection conexion = intento;
         PreparedStatement stmt = conexion.prepareStatement(consultaSQL)) {

        // Convertir y establecer el ID del empleado
        int idEmpleado = Integer.parseInt(id_empleado);
        stmt.setInt(1, idEmpleado);

        // Ejecutar la consulta
        ResultSet resultado = stmt.executeQuery();
        if (resultado.next()) {
            // Obtener el hash almacenado en la base de datos
            String hashedPassword = resultado.getString("Contrasena");  // Obtener el hash desde la BD


            // Comparar la contraseña ingresada con el hash almacenado
            if (PasswordUtils.verifyPassword(contrasenaIngresada, hashedPassword)) {
                return new Empleado(
                    resultado.getString("IdEmpleado"),
                    resultado.getString("Nombre"),
                    resultado.getString("ApellidoPaterno"),
                    resultado.getString("ApellidoMaterno"),
                    resultado.getString("Tipo"),
                    resultado.getBoolean("Permisos"),
                    hashedPassword
                );
            }
        }
    } catch (SQLException e) {
        System.err.println("Error al verificar credenciales: " + e.getMessage());
    } catch (NumberFormatException e) {
        System.err.println("Error: El ID del empleado no es válido. " + e.getMessage());
    }

    return null; // Credenciales inválidas
}

   /*--------------------------------------------------------------------*/
    public boolean verificar_permisos_e_ingresar_fondo(String idEmpleado, String clave, double cantidad) {
        if (!Double.isFinite(cantidad) || cantidad < 400) {
            JOptionPane.showMessageDialog(null, "La cantidad de fondo ingresado debe ser de al menos $400.");
            return false;
        }
        Empleado responsable = verificarCredenciales(idEmpleado, clave);
        if (!puedeAutorizar(responsable)) {
            JOptionPane.showMessageDialog(null, "Credenciales inválidas o sin permiso para ingresar fondos.");
            return false;
        }
        boolean registrado = new ConexionBaseDatos().ingresarFondo(Integer.parseInt(responsable.getId_empleado()), cantidad);
        JOptionPane.showMessageDialog(null, registrado ? "Fondo registrado." : "No se pudo registrar el fondo.");
        return registrado;
    }

    public boolean verificar_gerente_encargado(String idEmpleado, String clave) {
        return puedeAutorizar(verificarCredenciales(idEmpleado, clave));
    }

    public static boolean puedeAutorizar(Empleado empleado) {
        return empleado != null && empleado.isPermiso()
                && ("Gerente".equalsIgnoreCase(empleado.getTipo()) || "Encargado".equalsIgnoreCase(empleado.getTipo()));
    }
}
