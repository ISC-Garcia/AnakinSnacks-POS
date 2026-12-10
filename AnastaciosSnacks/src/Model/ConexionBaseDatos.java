package Model;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConexionBaseDatos {
    // Atributos para la conexión
    private final String usuario = Configuracion.valor("DB_USER", ""); // Usuario de la base de datos
    private final String contraseña = Configuracion.valor("DB_PASSWORD", ""); // Contraseña de la base de datos
    private final String url = Configuracion.valor("DB_URL", "jdbc:mysql://localhost:3306/tiendasnacks"); // URL de la BD
    
    private Connection conexion = null;
    // Método para conectar a la base de datos
    public Connection conectar() {
        try {
            if (conexion == null || conexion.isClosed()) {
                conexion = DriverManager.getConnection(url, usuario, contraseña);
                System.out.println("Conexión exitosa a la base de datos.");
            }
        } catch (SQLException e) {
            System.err.println("Error al conectar a la base de datos: " + e.getMessage());
            conexion = null; // Asegura que conexión quede en null en caso de error
        }
        if (conexion == null) {
            System.err.println("La conexión a la base de datos no se pudo establecer.");
        }
        return conexion;
    }


    // Método para cerrar la conexión
    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) { // Cierra la conexión si está abierta
                conexion.close();
                System.out.println("Conexión cerrada correctamente.");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        } finally {
            conexion = null; // Limpia el objeto conexión para evitar referencias erróneas
        }
    }

    // Método para obtener la conexión actual
    public Connection obtenerConexion() {
        if (conexion == null || !isConexionActiva()) {
            conectar();
        }
        return conexion;
    }

    // Método auxiliar para verificar si la conexión está activa
    public boolean isConexionActiva() {
        try {
            return conexion != null && !conexion.isClosed();
        } catch (SQLException e) {
            System.err.println("Error al verificar el estado de la conexión: " + e.getMessage());
            return false;
        }
    }
    public ResultSet ejecutarConsulta(String consultaSQL, String[] parametros) {
        ResultSet resultados = null;
        PreparedStatement ps = null;
        try {
            conectar(); // Asegúrate de que la conexión esté abierta antes de ejecutar la consulta
            ps = conexion.prepareStatement(consultaSQL);
            for (int i = 0; i < parametros.length; i++) {
                ps.setString(i + 1, parametros[i]);
            }
            resultados = ps.executeQuery();
        } catch (SQLException e) {
            System.err.println("Error al ejecutar la consulta: " + e.getMessage());
        }
        // No cerramos la conexión aquí, ya que aún podría necesitarse después del retorno
        return resultados;
    }
    public PreparedStatement prepareStatement(String sql) throws SQLException {
        return conexion.prepareStatement(sql);
    }
    
    public BigDecimal ejecutarFuncion(String nombreFuncion) {
    BigDecimal resultado = null;

    try {
        if (conexion == null || conexion.isClosed()) { // Verifica que la conexión esté inicializada
            conectar();
        }

        if (conexion == null) {
            System.err.println("Error: La conexión es nula. No se puede ejecutar la consulta.");
            return null;
        }

        // Preparar la llamada a la función
        String consultaSQL = "SELECT " + nombreFuncion + "() AS resultado";
        try (PreparedStatement ps = conexion.prepareStatement(consultaSQL);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                resultado = rs.getBigDecimal("resultado");
            }
        }
    } catch (SQLException e) {
        System.err.println("Error al ejecutar la función: " + e.getMessage());
    } finally {
        cerrarConexion();
    }
    return resultado;
}


    private String avisoComprobante = "";

    public String getAvisoComprobante() {
        return avisoComprobante;
    }

    public boolean ingresarFondo(int idEmpleado, Double cantidad) {
        return cantidad != null && Double.isFinite(cantidad) && cantidad >= 400
                && registrarMovimiento(idEmpleado, "Ingresar Fondo", BigDecimal.valueOf(cantidad)) != null;
    }

    public boolean registrarRetiroAutomatico(int idEmpleado, String nombreGerente, int idCajero, String nombreCajero) {
        avisoComprobante = "";
        Movimiento retiro = registrarMovimiento(idEmpleado, "Retiro", new BigDecimal("5000.00").negate());
        if (retiro == null) {
            return false;
        }
        avisoComprobante = Comprobantes.entregar("Impreso", null,
                () -> new GenerarTicketsPDFRetiros().genTicketRetiro(idCajero, nombreCajero, idEmpleado,
                        nombreGerente, retiro.saldo(), retiro.cantidad().abs(), retiro.saldoFinal()));
        return true;
    }

    public boolean procesarRetiroFondoDia(int idEmpleado, String nombreGerente, int idCajero, String nombreCajero) {
        avisoComprobante = "";
        Movimiento retiro = registrarMovimiento(idEmpleado, "Retirar Fondo", null);
        if (retiro == null) {
            return false;
        }
        avisoComprobante = Comprobantes.entregar("Impreso", null,
                () -> new GenerarTicketsPDFRetiroFondo().genTicketRetiroFondo(idCajero, nombreCajero,
                        idEmpleado, nombreGerente, retiro.saldo(), retiro.fondoIngresado(),
                        retiro.cantidad(), retiro.saldoFinal()));
        return true;
    }

    private Movimiento registrarMovimiento(int idEmpleado, String tipo, BigDecimal cantidad) {
        Movimiento registrado = null;
        try (Connection conn = conectar()) {
            if (conn == null) {
                return null;
            }
            // Serializa los movimientos de caja. Al cerrar la conexión se libera el bloqueo.
            try (PreparedStatement lock = conn.prepareStatement("SELECT GET_LOCK(CONCAT(DATABASE(), ':caja'), 5)");
                 ResultSet resultado = lock.executeQuery()) {
                if (!resultado.next() || resultado.getInt(1) != 1) {
                    return null;
                }
            }

            conn.setAutoCommit(false);
            try {
                BigDecimal saldo;
                try (PreparedStatement consulta = conn.prepareStatement("SELECT obtenerSaldoCajaHoy()");
                     ResultSet resultado = consulta.executeQuery()) {
                    if (!resultado.next() || resultado.getBigDecimal(1) == null) {
                        return null;
                    }
                    saldo = resultado.getBigDecimal(1);
                }

                BigDecimal fondoIngresado = BigDecimal.ZERO;
                if (cantidad == null) {
                    String fondos = """
                            SELECT COALESCE(SUM(CASE WHEN NombreOperacion = 'Ingresar Fondo' THEN Cantidad END), 0),
                                   COALESCE(SUM(Cantidad), 0)
                            FROM OperacionCaja
                            WHERE Fecha = CURDATE() AND NombreOperacion IN ('Ingresar Fondo', 'Retirar Fondo')
                            """;
                    try (PreparedStatement consulta = conn.prepareStatement(fondos);
                         ResultSet resultado = consulta.executeQuery()) {
                        resultado.next();
                        fondoIngresado = resultado.getBigDecimal(1);
                        BigDecimal pendiente = resultado.getBigDecimal(2);
                        if (pendiente.signum() <= 0) {
                            return null;
                        }
                        cantidad = pendiente.negate();
                    }
                }
                if (cantidad.signum() < 0 && saldo.compareTo(cantidad.abs()) < 0) {
                    return null;
                }

                guardarOperacion(conn, idEmpleado, tipo, cantidad);
                conn.commit();
                registrado = new Movimiento(saldo, cantidad, fondoIngresado);
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            }
        } catch (SQLException ex) {
            System.err.println("Error al registrar el movimiento de caja: " + ex.getMessage());
        } finally {
            conexion = null;
        }
        return registrado;
    }

    private void guardarOperacion(Connection conn, int idEmpleado, String tipo, BigDecimal cantidad)
            throws SQLException {
        String insertar = "INSERT INTO OperacionCaja (NombreOperacion, Cantidad, Fecha, Hora) "
                + "VALUES (?, ?, CURDATE(), CURTIME())";
        try (PreparedStatement operacion = conn.prepareStatement(insertar, PreparedStatement.RETURN_GENERATED_KEYS)) {
            operacion.setString(1, tipo);
            operacion.setBigDecimal(2, cantidad);
            operacion.executeUpdate();
            try (ResultSet claves = operacion.getGeneratedKeys();
                 PreparedStatement asociar = conn.prepareStatement(
                         "INSERT INTO Realiza (IdEmpleado, IdOperacionCaja) VALUES (?, ?)")) {
                if (!claves.next()) {
                    throw new SQLException("No se obtuvo el identificador del movimiento.");
                }
                asociar.setInt(1, idEmpleado);
                asociar.setInt(2, claves.getInt(1));
                asociar.executeUpdate();
            }
        }
    }

    private record Movimiento(BigDecimal saldo, BigDecimal cantidad, BigDecimal fondoIngresado) {
        BigDecimal saldoFinal() {
            return saldo.add(cantidad);
        }
    }
}
