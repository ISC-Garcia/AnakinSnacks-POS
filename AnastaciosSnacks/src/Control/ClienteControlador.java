/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import Model.Cliente;
import Model.ConexionBaseDatos;
import Model.Empleado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

/**
 *
 * @author Tikroo
 */
public class ClienteControlador {
    private ConexionBaseDatos conectar;
    private JTextField usuario;
    private JPasswordField contra;
    private Cliente clientito;
    public ClienteControlador(){
        //this.conectar = new ConexionBaseDatos();
    }
    public Cliente verificarCliente(String id_cliente) {
        String consultaSQL = "SELECT * FROM cliente WHERE IdCliente = ?";
        this.conectar = new ConexionBaseDatos();

        try (Connection conexion = conectar.conectar(); 
            PreparedStatement stmt = conexion.prepareStatement(consultaSQL)) {

            // Convierte id_empleado a un entero
            int idEmpleado = Integer.parseInt(id_cliente);  // Convierte el ID a entero

            // Establece los parámetros para la consulta
            stmt.setString(1, id_cliente);  // Establece el valor del segundo parámetro (contrasena)

            // Ejecuta la consulta
            ResultSet resultado = stmt.executeQuery();

            if (resultado.next()) {  // Si hay un registro que coincide
                return new Cliente(
                    resultado.getString("IdCliente"),
                    resultado.getString("Nombre"),
                    resultado.getString("ApellidoPaterno"),
                    resultado.getString("ApellidoMaterno"),
                    resultado.getString("NumeroTelefono"),
                    resultado.getString("Correo")
                ); // Credenciales válidas
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar credenciales: " + e.getMessage());
        } catch (NumberFormatException e) {
            // Si no se puede convertir el ID a entero, se maneja la excepción
            System.err.println("Error: El ID del cliente no es válido. " + e.getMessage());
        } finally {
            // Cierra la conexión (esto ya está siendo manejado por try-with-resources)
            // conectar.cerrarConexion();
        }

        return null;  // Si no se encuentra un registro con esas credenciales, retorna null
    }
    public boolean verificarClienteExistente(String idCliente) {
        String query = "SELECT 1 FROM Cliente WHERE IdCliente = ?";
        this.conectar = new ConexionBaseDatos(); // Clase de conexión a la base de datos

        try (Connection conn = conectar.conectar();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, idCliente);
            try (ResultSet rs = pstmt.executeQuery()) {
                // Si el ResultSet tiene un registro, el cliente existe
                return rs.next();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al verificar el cliente: " + ex.getMessage());
            return false; // Se devuelve false si ocurre un error
        }
    }
    
}
