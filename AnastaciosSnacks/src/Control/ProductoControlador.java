package Control;

import Model.ConexionBaseDatos;
import Model.Producto;

import javax.swing.JTable;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.sql.SQLException;

public class ProductoControlador {
    public List<Producto> obtenerProductosDesdeTabla(JTable tablaProductos) {
    List<Producto> productos = new ArrayList<>(); // Lista para almacenar los productos

    if (tablaProductos.getRowCount() > 0) {
        for (int i = 0; i < tablaProductos.getRowCount(); i++) {
            try {
                // Columna 0: Nombre del producto
                String nombreProducto = (String) tablaProductos.getValueAt(i, 0);

                // Columna 1: Cantidad solicitada (conversión segura)
                Object cantidadObj = tablaProductos.getValueAt(i, 1);
                int cantidadSolicitada = convertirAEntero(cantidadObj);

                // Columna 2: Precio del producto (conversión segura)
                Object precioObj = tablaProductos.getValueAt(i, 2);
                double precioProducto = convertirADouble(precioObj);

                // Columna 4: Fecha de caducidad (procesar y convertir)
                String fechaCaducidadTabla = tablaProductos.getValueAt(i, 4).toString().trim();
                DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate fechaCaducidadDate = LocalDate.parse(fechaCaducidadTabla, inputFormatter);
                java.sql.Date fechaSQL = java.sql.Date.valueOf(fechaCaducidadDate);

                // Obtener el id_producto desde la base de datos
                String idProducto = obtenerIdProductoDesdeBD(nombreProducto, fechaSQL.toString());

                if (idProducto != null) {
                    Producto producto = new Producto(idProducto, nombreProducto, precioProducto, fechaSQL, cantidadSolicitada);
                    productos.add(producto);
                } else {
                    System.out.println("Producto no encontrado en la BD: " + nombreProducto);
                }
            } catch (Exception e) {
                System.out.println("Error al procesar el producto en la fila " + i + ": " + e.getMessage());
            }
        }
    } else {
        System.out.println("No hay productos en la tabla.");
    }

    return productos;
}

// Función para convertir un objeto a entero de manera segura
private int convertirAEntero(Object valor) throws NumberFormatException {
    if (valor instanceof Integer) {
        return (Integer) valor;
    } else if (valor instanceof String) {
        return Integer.parseInt((String) valor);
    } else {
        throw new NumberFormatException("El valor no es un entero válido: " + valor);
    }
}

// Función para convertir un objeto a double de manera segura
private double convertirADouble(Object valor) throws NumberFormatException {
    if (valor instanceof Double) {
        return (Double) valor;
    } else if (valor instanceof String) {
        return Double.parseDouble((String) valor);
    } else {
        throw new NumberFormatException("El valor no es un double válido: " + valor);
    }
}


private String obtenerIdProductoDesdeBD(String nombreProducto, String fechaConvertida) {
    ConexionBaseDatos conexionBD = new ConexionBaseDatos();
    String idProducto = null;

    String consultaSQL = "SELECT IdProducto FROM producto WHERE nombre = ? AND FechaCaducidad = ?";
    String[] parametros = {nombreProducto, fechaConvertida};
    
    try (ResultSet rs = conexionBD.ejecutarConsulta(consultaSQL, parametros)) {
        if (rs != null && rs.next()) {
            idProducto = rs.getString("IdProducto");
        } else {
            System.out.println("No se encontró el producto en la BD: " + nombreProducto);
        }
    } catch (SQLException e) {
        System.err.println("Error en la consulta: " + e.getMessage());
    } finally {
        conexionBD.cerrarConexion();
    }
    
    return idProducto;
}

}
