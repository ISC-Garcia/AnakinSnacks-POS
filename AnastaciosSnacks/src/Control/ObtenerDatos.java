    package Control; 
    import Model.ConexionBaseDatos;
    import Model.Empleado;
    import View.ABCProductos;
    import java.sql.ResultSetMetaData;
    import java.sql.PreparedStatement;
    import java.sql.ResultSet;
    import java.sql.SQLException;
    import javax.swing.table.DefaultTableModel;


    public class ObtenerDatos {
         public Empleado empleado;
        DefaultTableModel modelo = new DefaultTableModel();
        private ConexionBaseDatos conexionBD = new ConexionBaseDatos();

        public DefaultTableModel construirModelo(ResultSet rs) throws SQLException {
            DefaultTableModel modelo = new DefaultTableModel();
            ResultSetMetaData metaDatos = rs.getMetaData();

            int numeroColumnas = metaDatos.getColumnCount();
            for (int i = 1; i <= numeroColumnas; i++) {
                modelo.addColumn(metaDatos.getColumnName(i));
            }

            // Verificar y añadir las filas al modelo
            while (rs.next()) {
                Object[] fila = new Object[numeroColumnas];
                for (int i = 0; i < numeroColumnas; i++) {
                    fila[i] = rs.getObject(i + 1); // Indices de ResultSet comienzan en 1
                }
                modelo.addRow(fila);
            }
            return modelo;
        }

       
        public DefaultTableModel buscarPorNombre(String nombre, String tabla) {
            String consultaSQL = "SELECT * FROM " + tabla + " WHERE nombre LIKE ?";
            System.out.println("Buscando por: " + nombre);
            DefaultTableModel modelo = new DefaultTableModel(); // Asegúrate de inicializar el modelo aquí

            try {
                // Ejecutar la consulta con PreparedStatement para manejar el parámetro
                PreparedStatement statement = conexionBD.conectar().prepareStatement(consultaSQL);
                statement.setString(1, "%" + nombre + "%");
                ResultSet rs = statement.executeQuery();

                // Construir el modelo con todos los resultados
                modelo = construirModelo(rs);

                // Cerrar ResultSet y PreparedStatement
                rs.close();
                statement.close();
            } catch (SQLException e) {
                System.err.println("Error al buscar: " + e.getMessage());
            } finally {
                conexionBD.cerrarConexion(); // Asegúrate de que cerrar la conexión sea seguro
            }

            return modelo;
        }

        
        
        
public void limpiarBusqueda(String tabla) {
    ABCProductos n=new ABCProductos(empleado);
    String consultaSQL = "SELECT * FROM " + tabla;
    try {
        // Ejecutar la consulta y obtener el ResultSet
        try (ResultSet rs = conexionBD.ejecutarConsulta(consultaSQL, new String[]{})) {
            if (rs != null) {
                modelo = construirModelo(rs); // Crear el modelo a partir del ResultSet
                n.actualizarTabla(modelo); // Llamar al método público para actualizar la tabla
            } else {
                n.actualizarTabla(new DefaultTableModel()); // Si no hay resultados, establecer un modelo vacío
            }
        }
    } catch (SQLException e) {
        System.err.println("Error al limpiar la búsqueda: " + e.getMessage());
    }
}

        
    }