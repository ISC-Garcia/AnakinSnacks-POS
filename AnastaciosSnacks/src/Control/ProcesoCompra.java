package Control;

import Model.ConexionBaseDatos;
import View.InsercionDatosProducto;
import java.sql.*;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import com.toedter.calendar.JDateChooser;
import java.text.ParseException;
import java.util.Date;

public class ProcesoCompra {
    public ProcesoCompra(){}

    public void realizarCompra(
        String idEmpleado,
        JTextField nombreProveedor,
        JTextField stockField,
        JTextField precioCompraField,
        JTextField precioInvitadoField,
        JTextField nombreProductoField,
        JTextField categoriaProductoField,
        JDateChooser fechaCaducidadChooser,
        InsercionDatosProducto interfaz) throws SQLException, ParseException {

        // Validar entradas
        if (idEmpleado == null || idEmpleado.isEmpty() ||
            nombreProveedor.getText().isEmpty() ||
            stockField.getText().isEmpty() ||
            precioCompraField.getText().isEmpty() ||
            precioInvitadoField.getText().isEmpty() ||
            nombreProductoField.getText().isEmpty() ||
            categoriaProductoField.getText().isEmpty() ||
            fechaCaducidadChooser.getDate() == null) {
            throw new IllegalArgumentException("Todos los campos son obligatorios.");
        }

        int stock;
        double precioCompra, precioInvitado, precioEmpleado;
        String fechaCaducidadInput = new SimpleDateFormat("dd/MM/yyyy").format(fechaCaducidadChooser.getDate());
        String fechaCaducidad;

        try {
            stock = Integer.parseInt(stockField.getText());
            precioCompra = Double.parseDouble(precioCompraField.getText());
            precioInvitado = Double.parseDouble(precioInvitadoField.getText());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Stock, precios deben ser números válidos.");
        }

        if (stock <= 0) {
            throw new IllegalArgumentException("El stock debe ser mayor a 0.");
        }

        if (precioInvitado <= precioCompra) {
            throw new IllegalArgumentException("El precio invitado debe ser mayor que el precio de compra.");
        }

        // Calcular precio empleado
        precioEmpleado = Math.ceil(precioInvitado * 0.6);

        // Validar y convertir la fecha de caducidad
        SimpleDateFormat sdfInput = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdfOutput = new SimpleDateFormat("yyyy-MM-dd");
        Date fechaCaducidadDate = sdfInput.parse(fechaCaducidadInput);
        Date fechaActual = new Date();

        if (fechaCaducidadDate.before(fechaActual)) {
            throw new IllegalArgumentException("La fecha de caducidad debe ser mayor o igual a la fecha actual.");
        }

        fechaCaducidad = sdfOutput.format(fechaCaducidadDate);

        // Usar la clase ConexionBaseDatos para obtener la conexión
        ConexionBaseDatos conexionBaseDatos = new ConexionBaseDatos();
        Connection conn = conexionBaseDatos.obtenerConexion();
        try {
            conn.setAutoCommit(false);

            // Verificar si el empleado existe
            PreparedStatement stmtEmpleado = conn.prepareStatement(
                    "SELECT COUNT(*) FROM Empleado WHERE IdEmpleado = ?");
            stmtEmpleado.setString(1, idEmpleado);
            ResultSet rsEmpleado = stmtEmpleado.executeQuery();
            rsEmpleado.next();
            if (rsEmpleado.getInt(1) == 0) {
                throw new IllegalArgumentException("El empleado no existe.");
            }

            // Verificar si el proveedor existe (nombre completo)
            String[] nombreCompleto = nombreProveedor.getText().split(" ");
            if (nombreCompleto.length < 3) {
                throw new IllegalArgumentException("El nombre del proveedor debe incluir Nombre, Apellido Paterno y Apellido Materno.");
            }

            PreparedStatement stmtProveedor = conn.prepareStatement(
                    "SELECT IdProveedor FROM Proveedor WHERE Nombre = ? AND ApellidoPaterno = ? AND ApellidoMaterno = ?");
            stmtProveedor.setString(1, nombreCompleto[0]);
            stmtProveedor.setString(2, nombreCompleto[1]);
            stmtProveedor.setString(3, nombreCompleto[2]);
            ResultSet rsProveedor = stmtProveedor.executeQuery();

            if (!rsProveedor.next()) {
                throw new IllegalArgumentException("El proveedor no existe.");
            }
            int idProveedor = rsProveedor.getInt("IdProveedor");

            // Verificar si el producto existe
            PreparedStatement stmtProducto = conn.prepareStatement(
                    "SELECT IdProducto FROM Producto WHERE Nombre = ? AND PrecioInvitado = ? " +
                    "AND PrecioEmpleado = ? AND FechaCaducidad = ? AND categoria = ?");
            stmtProducto.setString(1, nombreProductoField.getText());
            stmtProducto.setDouble(2, precioInvitado);
            stmtProducto.setDouble(3, precioEmpleado);
            stmtProducto.setString(4, fechaCaducidad);
            stmtProducto.setString(5, categoriaProductoField.getText());
            ResultSet rsProducto = stmtProducto.executeQuery();

            int idProducto;
            boolean productoNuevo = false;
            if (rsProducto.next()) {
                // Producto existente
                idProducto = rsProducto.getInt("IdProducto");

                // Actualizar stock
                PreparedStatement updateStock = conn.prepareStatement(
                        "UPDATE Producto SET Stock = Stock + ? WHERE IdProducto = ?");
                updateStock.setInt(1, stock);
                updateStock.setInt(2, idProducto);
                updateStock.executeUpdate();
                productoNuevo = false;
            } else {
                // Crear nuevo producto
                PreparedStatement insertProducto = conn.prepareStatement(
                        "INSERT INTO Producto (Nombre, PrecioEmpleado, PrecioInvitado, Stock, FechaCaducidad, categoria) " +
                        "VALUES (?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
                insertProducto.setString(1, nombreProductoField.getText());
                insertProducto.setDouble(2, precioEmpleado);
                insertProducto.setDouble(3, precioInvitado);
                insertProducto.setInt(4, stock);
                insertProducto.setString(5, fechaCaducidad);
                insertProducto.setString(6, categoriaProductoField.getText());
                insertProducto.executeUpdate();

                ResultSet rsNuevoProducto = insertProducto.getGeneratedKeys();
                if (rsNuevoProducto.next()) {
                    idProducto = rsNuevoProducto.getInt(1);
                } else {
                    throw new SQLException("No se pudo obtener el ID del nuevo producto.");
                }
                productoNuevo = true;
            }

            // Registrar compra
            PreparedStatement insertCompra = conn.prepareStatement(
                    "INSERT INTO Compra (IdProveedor, Direccion, FechaCompra, HoraCompra) VALUES (?, ?, CURDATE(), CURTIME())",
                    Statement.RETURN_GENERATED_KEYS);
            insertCompra.setInt(1, idProveedor);
            insertCompra.setString(2, Model.Configuracion.valor("STORE_ADDRESS", ""));
            insertCompra.executeUpdate();

            ResultSet rsCompra = insertCompra.getGeneratedKeys();
            if (!rsCompra.next()) {
                throw new SQLException("No se pudo obtener el ID de la compra.");
            }
            int idCompra = rsCompra.getInt(1);

            // Registrar detalle de compra
            PreparedStatement insertDetalle = conn.prepareStatement(
                    "INSERT INTO DetalleCompra (IdProducto, IdCompra, Precio, Cantidad) VALUES (?, ?, ?, ?)");
            insertDetalle.setInt(1, idProducto);
            insertDetalle.setInt(2, idCompra);
            insertDetalle.setDouble(3, precioCompra);
            insertDetalle.setInt(4, stock);
            insertDetalle.executeUpdate();

            // Registrar en Obtiene
            PreparedStatement insertObtiene = conn.prepareStatement(
                    "INSERT INTO Obtiene (IdCompra, IdEmpleado) VALUES (?, ?)");
            insertObtiene.setInt(1, idCompra);
            insertObtiene.setString(2, idEmpleado);
            insertObtiene.executeUpdate();

            // Registrar en Visualiza
            PreparedStatement insertVisualiza = conn.prepareStatement(
                    "INSERT INTO Visualiza (IdCompra, IdDetalleCompra, IdProducto) VALUES (?, LAST_INSERT_ID(), ?)");
            insertVisualiza.setInt(1, idCompra);
            insertVisualiza.setInt(2, idProducto);
            insertVisualiza.executeUpdate();

            conn.commit(); // Confirmar transacción

            // Mensaje de éxito en la interfaz
            if (productoNuevo) {
                JOptionPane.showMessageDialog(null, "Compra realizada con éxito. El producto se ha registrado como nuevo.");
                
                interfaz.reiniciarCampos();
            } else {
                JOptionPane.showMessageDialog(null, "Compra realizada con éxito. El producto ya existía y se actualizó el stock.");
                interfaz.reiniciarCampos();
            }
        } catch (Exception e) {
            if (conn != null) conn.rollback(); // Revertir cambios en caso de error
            throw e;
        } finally {
            if (conn != null) conn.close();
        }
    }
}
