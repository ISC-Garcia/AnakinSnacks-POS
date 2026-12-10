package Model;
import java.io.IOException;
import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CompraTransaccionEmpleado {
    private String aviso = "";

    public String getAviso() {
        return aviso;
    }

     private ConexionBaseDatos conexion;

    public CompraTransaccionEmpleado() {
        this.conexion = new ConexionBaseDatos();
    }

    /**
     * Método para validar el stock de los productos antes de realizar la compra.
     * 
     * @param productos Lista de productos que contiene:
     *                  - nombreProducto: Nombre del producto.
     *                  - fechaCaducidad: Fecha de caducidad del producto.
     *                  - cantidadSolicitada: Cantidad solicitada del producto.
     * @return true si todos los productos tienen suficiente stock, false si alguno no lo tiene.
     */
    public boolean validarStock(String nombreProducto, Date fechaCaducidad, int cantidadSolicitada) {
        String query = "SELECT ValidarStockPorNombreFecha(?, ?, ?) AS stockValido";
        try (Connection conn = conexion.conectar()) {
            // Preparamos la consulta
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, nombreProducto);  // Establecemos el nombre del producto
            pstmt.setDate(2, (java.sql.Date) fechaCaducidad);    // Establecemos la fecha de caducidad
            pstmt.setInt(3, cantidadSolicitada); // Establecemos la cantidad solicitada

            // Ejecutamos la consulta
            ResultSet rs = pstmt.executeQuery();

            // Verificamos el resultado
            if (rs.next()) {
                boolean stockValido = rs.getBoolean("stockValido");
                return stockValido;
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar el stock: " + e.getMessage());
            return false;  // En caso de error, consideramos que el stock no es válido
        }

        return false;  // Si no hay resultados, asumimos que el stock no es suficiente
    }
    public boolean realizarCompra(Cliente clientito, Empleado empleadin, String direccion, String tipoPago, List<Producto> productos, String correo, Double cantidadRecibida) {
        aviso = "";
        if (clientito == null || empleadin == null || productos == null || productos.isEmpty()
                || productos.stream().anyMatch(producto -> producto.getStock() <= 0)) {
            return false;
        }
        // Consultas SQL
        String insertTicketQuery = "INSERT INTO ticket (IdCliente, Direccion, FechaImpresion, HoraImpresion, TipoPago) VALUES (?, ?, ?, ?, ?)"; 
        String insertGenerarTicketQuery = "INSERT INTO generarticket (IdTicket, IdEmpleado) VALUES (?, ?)";
        String insertDetalleVentaQuery = "INSERT INTO detalleventa (IdProducto, IdTicket, Precio, Cantidad) VALUES (?, ?, ?, ?)";
        String insertGenerarVentaQuery = "INSERT INTO generarventa (IdTicket, IdDetalleVenta, IdProducto) VALUES (?, ?, ?)";
        
        boolean registrada = false;
        try (Connection conn = conexion.conectar()) {
            if (conn == null) {
                return false;
            }
            conn.setAutoCommit(false); // Iniciamos la transacción
            int idempleado = Integer.parseInt(empleadin.getId_empleado());
            int idcliente = Integer.parseInt(clientito.getId_cliente());

            try {
                // Insertar el ticket
                int idTicket;
                try (PreparedStatement pstmt = conn.prepareStatement(insertTicketQuery, PreparedStatement.RETURN_GENERATED_KEYS)) {
                    pstmt.setInt(1, idcliente);
                    pstmt.setString(2, direccion);
                    pstmt.setDate(3, new java.sql.Date(new Date().getTime())); // Fecha actual
                    pstmt.setTime(4, new java.sql.Time(new Date().getTime())); // Hora actual
                    pstmt.setString(5, tipoPago); // Tipo de pago pasado como parámetro
                    pstmt.executeUpdate();

                    // Obtener el ID generado para el ticket
                    try (ResultSet rs = pstmt.getGeneratedKeys()) {
                        if (rs.next()) {
                            idTicket = rs.getInt(1);
                        } else {
                            throw new SQLException("No se pudo obtener el ID del ticket.");
                        }
                    }
                }

                // Insertar en generarticket
                try (PreparedStatement pstmt = conn.prepareStatement(insertGenerarTicketQuery)) {
                    pstmt.setInt(1, idTicket);
                    pstmt.setInt(2, idempleado);
                    pstmt.executeUpdate();
                }

                // Insertar en detalleventa y generarventa para cada producto
                for (Producto producto : productos) {
                    int idDetalleVenta;
                    try (PreparedStatement pstmt = conn.prepareStatement(insertDetalleVentaQuery, PreparedStatement.RETURN_GENERATED_KEYS)) {
                        // Insertar en detalleventa
                        pstmt.setInt(1, Integer.parseInt(producto.getId_producto()));  // idProducto
                        pstmt.setInt(2, idTicket);  // idTicket
                        pstmt.setDouble(3, producto.getPrecioEmpleado());  // Precio del producto
                        pstmt.setInt(4, producto.getStock());  // Cantidad solicitada
                        pstmt.executeUpdate();

                        // Obtener el ID generado para detalleventa
                        try (ResultSet rs = pstmt.getGeneratedKeys()) {
                            if (rs.next()) {
                                idDetalleVenta = rs.getInt(1);
                            } else {
                                throw new SQLException("No se pudo obtener el ID del detalleventa.");
                            }
                        }
                    }

                    // Insertar en generarventa
                    try (PreparedStatement pstmt = conn.prepareStatement(insertGenerarVentaQuery)) {
                        pstmt.setInt(1, idTicket);
                        pstmt.setInt(2, idDetalleVenta);
                        pstmt.setInt(3, Integer.parseInt(producto.getId_producto()));  // idProducto
                        pstmt.executeUpdate();
                    }
                }
                double saldoHoy = obtenerSaldoCajaHoy(conn);
                conn.commit();
                registrada = true;
                aviso = Comprobantes.entregar(correo, clientito.getCorreo(),
                        () -> new GenerarTicketPDFEmpleado().gen_pdf(clientito, empleadin, direccion,
                                productos, tipoPago, cantidadRecibida, idTicket));
                if (saldoHoy > 5000) {
                    aviso = (aviso + " El saldo en caja supera los $5,000.").trim();
                }

                return true;
            } catch (SQLException e) {
                conn.rollback(); // Revertimos la transacción en caso de error
                System.err.println("Error en la transacción: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.err.println("Error al conectar a la base de datos: " + e.getMessage());
        }
        return registrada;
    }
    private double obtenerSaldoCajaHoy(Connection conn) throws SQLException {
        String query = "SELECT obtenerSaldoCajaHoy() AS saldoHoy";  // Llamamos a la función SQL
        try (PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return rs.getDouble("saldoHoy");
            }
        }
        return 0;
    }
}
