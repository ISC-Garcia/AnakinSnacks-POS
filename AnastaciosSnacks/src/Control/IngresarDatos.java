package Control;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import Model.ConexionBaseDatos;
import Model.Empleado;
import View.V_Principal;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class IngresarDatos {
     private ConexionBaseDatos conexionBD = new ConexionBaseDatos();
     
     
     
     
     
    public IngresarDatos(){
        
    }
     // Método para actualizar datos del producto
    public void actualizarProducto(String idProducto, String columna, String nuevoValor) {
        String consultaSQL = "UPDATE producto SET " + columna + " = ? WHERE IdProducto = ?";
        try {
            ejecutarActualizacion(consultaSQL, new String[]{nuevoValor, idProducto});
        } catch (SQLException ex) {
            System.err.println("Error al actualizar el producto: " + ex.getMessage());
        }
    }

    // Método para agregar un nuevo producto
    public void agregarProducto(String nombre, String descripcion, double precio) {
        String consultaSQL = "INSERT INTO producto (nombre, descripcion, precio) VALUES (?, ?, ?)";
        try {
            ejecutarActualizacion(consultaSQL, new String[]{nombre, descripcion, String.valueOf(precio)});
        } catch (SQLException ex) {
            System.err.println("Error al agregar el producto: " + ex.getMessage());
        }
    }

    // Método para eliminar un producto
    public void eliminarProducto(String idProducto) {
        String consultaSQL = "DELETE FROM producto WHERE IdProducto = ?";
        try {
           ejecutarActualizacion(consultaSQL, new String[]{idProducto});
        } catch (SQLException ex) {
            System.err.println("Error al eliminar el producto: " + ex.getMessage());
        }
    }

    // Método para ejecutar consultas de tipo UPDATE, INSERT, DELETE
    public void ejecutarActualizacion(String consultaSQL, String[] parametros) throws SQLException {
        // Preparar la consulta SQL
        try (PreparedStatement preparedStatement = conexionBD.conectar().prepareStatement(consultaSQL)) {
            // Asignar los valores a los parámetros de la consulta (si los hay)
            for (int i = 0; i < parametros.length; i++) {
                preparedStatement.setString(i + 1, parametros[i]);
            }
    
        }
    }
     
    public void recargarTabla(JTable Table_Productos) {
    String consultaSQL = "SELECT * FROM producto";  // Recargar todos los productos
    try {
        Statement stmt = conexionBD.conectar().createStatement();
        ResultSet rs = stmt.executeQuery(consultaSQL);

        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("IdProducto");
        modelo.addColumn("Nombre");
        modelo.addColumn("PrecioEmpleado");
        modelo.addColumn("PrecioInvitado");
        modelo.addColumn("Stock");
        modelo.addColumn("FechaCaducidad");
        modelo.addColumn("Categoria");

        while (rs.next()) {
            Object[] fila = { 
                rs.getInt("idProducto"),
                rs.getString("nombre"),
                rs.getDouble("precioEmpleado"),
                rs.getDouble("precioInvitado"),
                rs.getInt("stock"),
                rs.getDate("fechacaducidad"),
                rs.getString("categoria")
            };
            modelo.addRow(fila);
        }

        Table_Productos.setModel(modelo);  // Asignar el modelo actualizado a la tabla
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

}

    
    /*private void ingresar_fondo(){
        String consultaSQL = "SELECT * FROM empleado WHERE IdEmpleado = ? AND contrasena = ?";
        String[] parametros = {id_empleado, contrasena};
        this.conectar = new ConexionBaseDatos();
        // Establece la conexión
        //Connection conexion = conectar.conectar();
        try {
            conectar.ejecutarConsulta(consultaSQL, parametros);
            if(resultado.next()) { // Si hay un registro que coincide
                return new Empleado(
                    resultado.getString("IdEmpleado"),
                    resultado.getString("Nombre"),
                    resultado.getString("ApellidoPaterno"),
                    resultado.getString("ApellidoMaterno"),
                    resultado.getString("Tipo"),
                    resultado.getBoolean("Permisos"),
                    resultado.getString("Contrasena")
                ); // Credenciales válidas
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar credenciales: " + e.getMessage());
        } finally {
            // Cierra la conexión
            conectar.cerrarConexion();
        }
        return null;
    }*/

