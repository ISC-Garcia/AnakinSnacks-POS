package View;
import Control.*;
import Model.*;
import java.sql.Connection;
import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import java.beans.PropertyChangeListener;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;





public class Actualizar extends javax.swing.JFrame {
    private static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
    ValidarEntradasTextField val=new ValidarEntradasTextField();
    private ConexionBaseDatos conexionBD = new ConexionBaseDatos();
    private int currentPage = 1;
    PaginacionProductos pagpro;PaginacionProveedores pagprov;
    PaginacionClientes pagcli;PaginacionEmpleados pagemp;
    JTextField categoriaField = new JTextField();
    JDateChooser dateChooser = new JDateChooser();
    JTextField stockField = new JTextField();
    JTextField precioInvitadoField = new JTextField();
    JTextField precioEmpleadoField = new JTextField();
    JTextField nombreField = new JTextField();
    JTextField idT = new JTextField();
    JTextField dateField = new JTextField();
    JTextField Pun= new JTextField();
    JTextField Tel= new JTextField();
    JTextField ApMat= new JTextField();
    JTextField ApPat= new JTextField();
    JTextField Co=new JTextField();
    JPasswordField Contra = new JPasswordField();//JTextField Contra=new JTextField();
    
    JComboBox Permisos=new JComboBox<>();
    JComboBox Tipo=new JComboBox<>();
    private Map<JTextField, String> hashedPasswords = new HashMap<>();
    
    public Actualizar(){MainAnastaciosSnacks.noCerrar(this);}
    
    public Actualizar(int idProducto, PaginacionProductos papr) {
        initComponents();
        this.pagpro = papr;
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Base.setLayout(null);
        Base.setSize(986, 517);
        this.add(Base); 
        Cabecera.setLayout(null);
        Cabecera.setSize(986, 70);
        Cabecera.setBackground(new Color(255,102,0));
        Base.add(Cabecera); 
        Fondo.setLayout(null);
        Fondo.setBackground(new Color(255,102,0));
        Fondo.setSize(910, 430);
        Base.add(Fondo); 
        Contenedor.setLayout(null);
        Contenedor.setSize(850, 380);
        Base.add(Contenedor); 
        Base.setComponentZOrder(Fondo, Base.getComponentCount() - 1);
        // Llamar a método para cargar los datos del producto
        actualizarProducto(idProducto);
        this.setVisible(true);
        MainAnastaciosSnacks.noCerrar(this);
    }
    
    public Actualizar(int idCliente, PaginacionClientes joder) {
        initComponents();
        this.pagcli = joder;
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Base.setLayout(null);
        Base.setSize(986, 517);
        this.add(Base); 
        Cabecera.setLayout(null);
        Cabecera.setSize(986, 70);
        Cabecera.setBackground(new Color(255,102,0));
        Base.add(Cabecera); 
        Fondo.setLayout(null);
        Fondo.setBackground(new Color(255,102,0));
        Fondo.setSize(910, 430);
        Base.add(Fondo); 
        Contenedor.setLayout(null);
        Contenedor.setSize(850, 380);
        Base.add(Contenedor); 
        Base.setComponentZOrder(Fondo, Base.getComponentCount() - 1);
        // Llamar a método para cargar los datos del producto
        actualizarCliente(idCliente);
        this.setVisible(true);
        MainAnastaciosSnacks.noCerrar(this);
    }
    
    
    
    public Actualizar(int idProveedor, PaginacionProveedores ostia) {
        initComponents();
        this.pagprov = ostia;
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Base.setLayout(null);
        Base.setSize(986, 517);
        this.add(Base); 
        Cabecera.setLayout(null);
        Cabecera.setSize(986, 70);
        Cabecera.setBackground(new Color(255,102,0));
        Base.add(Cabecera); 
        Fondo.setLayout(null);
        Fondo.setBackground(new Color(255,102,0));
        Fondo.setSize(910, 430);
        Base.add(Fondo); 
        Contenedor.setLayout(null);
        Contenedor.setSize(850, 380);
        Base.add(Contenedor); 
        Base.setComponentZOrder(Fondo, Base.getComponentCount() - 1);
        // Llamar a método para cargar los datos del producto
        actualizarProveedor(idProveedor);
        this.setVisible(true);
        MainAnastaciosSnacks.noCerrar(this);
    }
    
    
    public Actualizar(int idEmpleado, PaginacionEmpleados yabasta) {
        initComponents();
        this.pagemp = yabasta;
        Tipo.addItem("Cajero");Tipo.addItem("Encargado");Tipo.addItem("Gerente");
        Permisos.addItem("Si");Permisos.addItem("No");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Base.setLayout(null);
        Base.setSize(986, 517);
        this.add(Base); 
        Cabecera.setLayout(null);
        Cabecera.setSize(986, 70);
        Cabecera.setBackground(new Color(255,102,0));
        Base.add(Cabecera); 
        Fondo.setLayout(null);
        Fondo.setBackground(new Color(255,102,0));
        Fondo.setSize(910, 430);
        Base.add(Fondo); 
        Contenedor.setLayout(null);
        Contenedor.setSize(850, 380);
        Base.add(Contenedor); 
        Base.setComponentZOrder(Fondo, Base.getComponentCount() - 1);
        // Llamar a método para cargar los datos del producto
        actualizarEmpleado(idEmpleado);
        this.setVisible(true);
        MainAnastaciosSnacks.noCerrar(this);
    }
    
  private void actualizarProducto(int idProducto) {
      MainAnastaciosSnacks.noCerrar(this);
    String query = "SELECT * FROM producto WHERE IdProducto = ?";
    Object[] producto = null;

    // Obtener los datos del producto desde la base de datos
    try (var ps = conexionBD.conectar().prepareStatement(query)) {
        ps.setInt(1, idProducto);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            producto = new Object[]{
                rs.getInt("IdProducto"),
                rs.getString("Nombre"),
                rs.getDouble("PrecioEmpleado"),
                rs.getDouble("PrecioInvitado"),
                rs.getInt("Stock"),
                rs.getDate("FechaCaducidad"),
                rs.getString("Categoria")
            };
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    if (producto == null) return;

    idT = new JTextField(producto[0].toString());
    idT.setBounds(500, 20, 100, 30);
    idT.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(idT);
    idT.setEditable(false);

    nombreField = new JTextField(producto[1].toString());
    nombreField.setBounds(500, 60, 200, 30);
    nombreField.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(nombreField);
    SwingUtilities.invokeLater(() -> nombreField.requestFocusInWindow());
    configurarnombreP(nombreField, true);

    precioEmpleadoField = new JTextField(producto[2].toString());
    precioEmpleadoField.setBounds(500, 100, 200, 30);
    precioEmpleadoField.setFont(new Font("Arial", Font.BOLD, 14));
    precioEmpleadoField.setEditable(false); // No editable
    precioEmpleadoField.setBackground(Color.WHITE); // Fondo blanco para que se vea bien
    Contenedor.add(precioEmpleadoField);
    configurarprecio(precioEmpleadoField, true);

    precioInvitadoField = new JTextField(producto[3].toString());
    precioInvitadoField.setBounds(500, 140, 200, 30);
    precioInvitadoField.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(precioInvitadoField);
    configurarprecio(precioInvitadoField, true);

    stockField = new JTextField(producto[4].toString());
    stockField.setBounds(500, 180, 200, 30);
    stockField.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(stockField);
    configurarStock(stockField, true);

    Date fechaCaducidadField = (Date) producto[5];
    dateChooser.setDateFormatString("dd/MM/yyyy");
    dateChooser.setDate(fechaCaducidadField);
    dateChooser.setBounds(500, 220, 200, 30);
    Contenedor.add(dateChooser);
    configurarFecha(dateChooser, true);

    dateField = ((JTextField) dateChooser.getDateEditor().getUiComponent());
    dateField.setFont(new Font("Arial", Font.BOLD, 14));
    dateField.setEditable(false); // Deshabilitar escritura manual
    dateField.setBackground(Color.WHITE);

    // Inicializar ComboBox para Categoría
    JComboBox<String> categoriaComboBox = new JComboBox<>();
    categoriaComboBox.setBounds(500, 260, 200, 30);
    categoriaComboBox.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(categoriaComboBox);

    // Obtener las categorías desde la base de datos
    List<String> categorias = obtenerCategorias();
    for (String categoria : categorias) {
        categoriaComboBox.addItem(categoria); // Agregar categorías al ComboBox
    }

    // Seleccionar la categoría actual del producto
    categoriaComboBox.setSelectedItem(producto[6].toString());

    JLabel id = new JLabel("ID:");
    id.setBounds(250, 20, 200, 30);
    Contenedor.add(id);

    JLabel nombre = new JLabel("Nombre:");
    nombre.setBounds(250, 60, 200, 30);
    Contenedor.add(nombre);

    JLabel PrecioE = new JLabel("Precio Empleado:");
    PrecioE.setBounds(250, 100, 200, 30);
    Contenedor.add(PrecioE);

    JLabel PrecioI = new JLabel("Precio Invitado:");
    PrecioI.setBounds(250, 140, 200, 30);
    Contenedor.add(PrecioI);

    JLabel Stock = new JLabel("Stock:");
    Stock.setBounds(250, 180, 200, 30);
    Contenedor.add(Stock);

    JLabel Fecha = new JLabel("Fecha:");
    Fecha.setBounds(250, 220, 200, 30);
    Contenedor.add(Fecha);

    JLabel cat = new JLabel("Categoria:");
    cat.setBounds(250, 260, 200, 30);
    Contenedor.add(cat);

    JButton saveButton = new JButton("Guardar");
    saveButton.setBounds(400, 300, 100, 40);
    saveButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        
        // Validar que los campos no estén vacíos ni nulos
        if (nombreField.getText().isEmpty() || precioInvitadoField.getText().isEmpty() || 
            stockField.getText().isEmpty() || categoriaComboBox.getSelectedItem() == null || 
            dateChooser.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Por favor, complete todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
            return; // Detener la ejecución si algún campo está vacío o nulo
        }

        // Validar que el nombre no sea vacío ni solo espacios en blanco
        if (nombreField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El nombre del producto no puede estar vacío o contener solo espacios.", "Error", JOptionPane.ERROR_MESSAGE);
            return; // Detener la ejecución si el nombre es inválido
        }

        // Validar que los valores numéricos sean correctos
        try {
            Double.parseDouble(precioInvitadoField.getText()); // Validar precio invitado
            Integer.parseInt(stockField.getText()); // Validar stock
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Por favor, ingrese valores válidos para precio y stock.", "Error", JOptionPane.ERROR_MESSAGE);
            return; // Detener la ejecución si los valores no son numéricos
        }

        // Calcular el precioEmpleado como el 60% de precioInvitado
        double precioInvitado = Double.parseDouble(precioInvitadoField.getText());
        double precioEmpleado = Math.ceil(precioInvitado * 0.60); // Redondeado hacia arriba

        // Establecer el precioEmpleado en el campo de texto (aunque no es editable)
        precioEmpleadoField.setText(String.valueOf(precioEmpleado));

        // Obtener la fecha seleccionada
        Date selectedDate = dateChooser.getDate();
        java.sql.Date sqlDate = new java.sql.Date(selectedDate.getTime());

        // Preparar la consulta de actualización
        String updateQuery = "UPDATE producto SET Nombre = ?, PrecioEmpleado = ?, PrecioInvitado = ?, Stock = ?, FechaCaducidad = ?, Categoria = ? WHERE IdProducto = ?";

        try (java.sql.PreparedStatement ps = conexionBD.conectar().prepareStatement(updateQuery)) {
            ps.setString(1, nombreField.getText().trim()); // Establecer el nombre (quitando espacios extra)
            ps.setDouble(2, Double.parseDouble(precioEmpleadoField.getText())); // Establecer el precio de empleado
            ps.setDouble(3, Double.parseDouble(precioInvitadoField.getText())); // Establecer el precio de invitado
            ps.setInt(4, Integer.parseInt(stockField.getText())); // Establecer el stock
            ps.setDate(5, sqlDate); // Establecer la fecha de caducidad
            ps.setString(6, (String) categoriaComboBox.getSelectedItem()); // Establecer la categoría seleccionada
            ps.setInt(7, Integer.parseInt(idT.getText())); // Establecer el ID del producto

            // Ejecutar la actualización
            ps.executeUpdate();
            Actualizar.this.dispose();
            pagpro.setEnabled(true);
            pagpro.recargarPaginaActual();
            pagpro.setVisible(true);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al actualizar los datos.");
        }
    }
});

    Contenedor.add(saveButton);
    Contenedor.repaint();
    this.setVisible(true);
}

    // Método para obtener las categorías desde la vista
    public List<String> obtenerCategorias() {
        List<String> categorias = new ArrayList<>();
        String query = "SELECT Categoria FROM VistaCategorias"; // Consulta desde la vista creada
        try (Connection conn = conexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                categorias.add(rs.getString("Categoria")); // Agregar cada categoría a la lista
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener categorías: " + e.getMessage());
        }

        return categorias; // Retornar la lista de categorías
    }


    private void actualizarCliente(int idCliente) {
    MainAnastaciosSnacks.noCerrar(this);
    String query = "SELECT * FROM cliente WHERE IdCliente = ?";
    Object[] producto = null;

    // Cargar los datos del cliente
    try (var ps = conexionBD.conectar().prepareStatement(query)) {
        ps.setInt(1, idCliente);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            producto = new Object[]{
                rs.getInt("IdCliente"),
                rs.getString("Nombre"),
                rs.getString("ApellidoPaterno"),
                rs.getString("ApellidoMaterno"),
                rs.getString("NumeroTelefono"),
                rs.getString("Correo")
            };
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    if (producto == null) return;

    // Crear los campos de texto
    idT = new JTextField(producto[0].toString());
    idT.setBounds(500, 20, 120, 32);
    idT.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(idT);
    idT.setEditable(false);

    nombreField = new JTextField(producto[1].toString());
    nombreField.setBounds(500, 60, 200, 30);
    nombreField.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(nombreField);
    SwingUtilities.invokeLater(() -> nombreField.requestFocusInWindow());
    configurarnombreC(nombreField, true);

    ApPat = new JTextField(producto[2].toString());
    ApPat.setBounds(500, 100, 200, 30);
    ApPat.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(ApPat);
    SwingUtilities.invokeLater(() -> ApPat.requestFocusInWindow());
    configurarAP(ApPat, true);

    ApMat = new JTextField(producto[3].toString());
    ApMat.setBounds(500, 140, 200, 30);
    ApMat.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(ApMat);
    SwingUtilities.invokeLater(() -> ApMat.requestFocusInWindow());
    configurarAP(ApMat, true);

    Tel = new JTextField(producto[4].toString());
    Tel.setBounds(500, 180, 200, 30);
    Tel.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(Tel);
    SwingUtilities.invokeLater(() -> Tel.requestFocusInWindow());
    configurarTelefono(Tel, true);
    
    Co = new JTextField(producto[5].toString());
    Co.setBounds(500, 220, 200, 30);
    Co.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(Co);
    SwingUtilities.invokeLater(() -> Co.requestFocusInWindow());
    configurarCorreo(Co);
    
    // Agregar etiquetas
    Contenedor.add(new JLabel("ID:")).setBounds(250, 20, 200, 30);
    Contenedor.add(new JLabel("Nombre:")).setBounds(250, 60, 200, 30);
    Contenedor.add(new JLabel("Apellido Paterno:")).setBounds(250, 100, 200, 30);
    Contenedor.add(new JLabel("Apellido Materno:")).setBounds(250, 140, 200, 30);
    Contenedor.add(new JLabel("Teléfono:")).setBounds(250, 180, 200, 30);
    Contenedor.add(new JLabel("Correo:")).setBounds(250, 220, 200, 30);

    // Botón de guardar
    JButton saveButton = new JButton("Guardar");
    saveButton.setBounds(400, 300, 100, 40);
    saveButton.addActionListener(e -> {
        // Validar campos vacíos o con solo espacios
        if (camposInvalidos()) {
            JOptionPane.showMessageDialog(null, "Por favor, complete todos los campos correctamente.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validar formato de correo
        if (!ValidarCorreo(Co.getText())) {
            JOptionPane.showMessageDialog(null, "El correo ingresado no es válido.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validar longitud del número de teléfono (mínimo y máximo 10 caracteres)
        if (!validarTelefono(Tel.getText())) {
            JOptionPane.showMessageDialog(null, "El número de teléfono debe tener 10 caracteres.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Actualizar los datos
        String updateQuery = "UPDATE cliente SET Nombre = ?, ApellidoPaterno = ?, ApellidoMaterno = ?, NumeroTelefono = ?, Correo = ? WHERE IdCliente = ?";
        try (var ps = conexionBD.conectar().prepareStatement(updateQuery)) {
            ps.setString(1, nombreField.getText().trim());
            ps.setString(2, ApPat.getText().trim());
            ps.setString(3, ApMat.getText().trim());
            ps.setString(4, Tel.getText().trim());
            ps.setString(5, Co.getText().trim());
            ps.setInt(6, Integer.parseInt(idT.getText().trim()));
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Cliente actualizado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            Actualizar.this.dispose();
            pagcli.setEnabled(true);
            pagcli.recargarPaginaActual();
            pagcli.setVisible(true);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al actualizar los datos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    Contenedor.add(saveButton);
    Contenedor.repaint();
    this.setVisible(true);
}

// Método para validar si algún campo está vacío o contiene solo espacios
private boolean camposInvalidos() {
    return nombreField.getText().trim().isEmpty() ||
           ApPat.getText().trim().isEmpty() ||
           ApMat.getText().trim().isEmpty() ||
           Tel.getText().trim().isEmpty() ||
           Co.getText().trim().isEmpty();
}

private boolean ValidarCorreo(String correo) {
    // Expresión regular que solo permite correos con el dominio @gmail.com
    String emailRegex = "^[a-zA-Z0-9._%+-]+@gmail\\.com$";
    return correo.matches(emailRegex);
}

// Método para validar el número de teléfono (debe tener 10 caracteres)
private boolean validarTelefono(String telefono) {
    return telefono != null && telefono.length() == 10;
}


   private void actualizarProveedor(int idProveedor) {
    MainAnastaciosSnacks.noCerrar(this);
    String query = "SELECT * FROM proveedor WHERE IdProveedor = ?";
    Object[] producto = null;

    // Cargar datos del proveedor
    try (var ps = conexionBD.conectar().prepareStatement(query)) {
        ps.setInt(1, idProveedor);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            producto = new Object[]{
                rs.getInt("IdProveedor"),
                rs.getString("Nombre"),
                rs.getString("ApellidoPaterno"),
                rs.getString("ApellidoMaterno"),
                rs.getString("Correo")
            };
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    if (producto == null) return;

    // Crear campos de texto
    idT = new JTextField(producto[0].toString());
    idT.setBounds(500, 20, 100, 30);
    idT.setFont(new Font("Arial", Font.BOLD, 14));
    idT.setEditable(false);
    Contenedor.add(idT);

    nombreField = new JTextField(producto[1].toString());
    nombreField.setBounds(500, 60, 200, 30);
    nombreField.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(nombreField);
    SwingUtilities.invokeLater(() -> nombreField.requestFocusInWindow());
    configurarnombreC(nombreField, true);
    

    ApPat = new JTextField(producto[2].toString());
    ApPat.setBounds(500, 100, 200, 30);
    ApPat.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(ApPat);
    SwingUtilities.invokeLater(() -> ApPat.requestFocusInWindow());
    configurarAP(ApPat, true);

    ApMat = new JTextField(producto[3].toString());
    ApMat.setBounds(500, 140, 200, 30);
    ApMat.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(ApMat);
    SwingUtilities.invokeLater(() -> ApMat.requestFocusInWindow());
    configurarAP(ApMat, true);

    Co = new JTextField(producto[4].toString());
    Co.setBounds(500, 180, 200, 30);
    Co.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(Co);
    SwingUtilities.invokeLater(() -> Co.requestFocusInWindow());
    configurarCorreo(Co);

    // Agregar etiquetas
    Contenedor.add(new JLabel("ID:")).setBounds(250, 20, 200, 30);
    Contenedor.add(new JLabel("Nombre:")).setBounds(250, 60, 200, 30);
    Contenedor.add(new JLabel("Apellido Paterno:")).setBounds(250, 100, 200, 30);
    Contenedor.add(new JLabel("Apellido Materno:")).setBounds(250, 140, 200, 30);
    Contenedor.add(new JLabel("Correo:")).setBounds(250, 180, 200, 30);

    // Botón para guardar
    JButton saveButton = new JButton("Guardar");
    saveButton.setBounds(400, 300, 100, 40);
    saveButton.addActionListener(e -> {
        // Validar que los campos no estén vacíos ni contengan solo espacios
        if (verificarCamposProveedorVacios()) {
            JOptionPane.showMessageDialog(null, "Por favor, complete todos los campos correctamente.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validar formato de correo
        if (!validarCorreoProveedor(Co.getText())) {
            JOptionPane.showMessageDialog(null, "Por favor, ingrese un correo electrónico válido.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Preparar la consulta de actualización
        String updateQuery = "UPDATE proveedor SET Nombre = ?, ApellidoPaterno = ?, ApellidoMaterno = ?, Correo = ? WHERE IdProveedor = ?";

        try (var ps = conexionBD.conectar().prepareStatement(updateQuery)) {
            ps.setString(1, nombreField.getText().trim());
            ps.setString(2, ApPat.getText().trim());
            ps.setString(3, ApMat.getText().trim());
            ps.setString(4, Co.getText().trim());
            ps.setInt(5, Integer.parseInt(idT.getText().trim()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Proveedor actualizado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            Actualizar.this.dispose();
            pagprov.setEnabled(true);
            pagprov.recargarPaginaActual();
            pagprov.setVisible(true);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al actualizar los datos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    Contenedor.add(saveButton);
    Contenedor.repaint();
    this.setVisible(true);
}

// Método para verificar que los campos no estén vacíos ni contengan solo espacios
private boolean verificarCamposProveedorVacios() {
    return nombreField.getText().trim().isEmpty() ||
           ApPat.getText().trim().isEmpty() ||
           ApMat.getText().trim().isEmpty() ||
           Co.getText().trim().isEmpty();
}

// Método para validar el formato del correo electrónico
private boolean validarCorreoProveedor(String correo) {
    // Expresión regular que solo permite correos con el dominio @gmail.com
    String emailRegex = "^[a-zA-Z0-9._%+-]+@gmail\\.com$";
    return correo.matches(emailRegex);
}


   
   private void actualizarEmpleado(int idEmpleado) {
    MainAnastaciosSnacks.noCerrar(this);
    String query = "SELECT * FROM empleado WHERE IdEmpleado = ?";

    final Object[] producto = new Object[7]; 

    try (var ps = conexionBD.conectar().prepareStatement(query)) {
        ps.setInt(1, idEmpleado);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            producto[0] = rs.getInt("IdEmpleado");
            producto[1] = rs.getString("Nombre");
            producto[2] = rs.getString("ApellidoPaterno");
            producto[3] = rs.getString("ApellidoMaterno");
            producto[4] = rs.getString("Permisos");
            producto[5] = rs.getString("Tipo");
            producto[6] = rs.getString("Contrasena");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    if (producto[0] == null) return;

    // Inicialización de campos
    idT = new JTextField(producto[0].toString());
    idT.setBounds(500, 20, 100, 30);
    idT.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(idT);
    idT.setEditable(false);

    nombreField = new JTextField(producto[1].toString());
    nombreField.setBounds(500, 60, 200, 30);
    nombreField.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(nombreField);
    SwingUtilities.invokeLater(() -> nombreField.requestFocusInWindow());
    configurarnombreC(nombreField, true);

    ApPat = new JTextField(producto[2].toString());
    ApPat.setBounds(500, 100, 200, 30);
    ApPat.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(ApPat);
    configurarAP(ApPat, true);

    ApMat = new JTextField(producto[3].toString());
    ApMat.setBounds(500, 140, 200, 30);
    ApMat.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(ApMat);
    configurarAP(ApMat, true);

    // Configuración de ComboBox de permisos
    String banderita = producto[4].toString();
    if (banderita.equals("1")) {
        Permisos.setSelectedIndex(0); 
    } else if (banderita.equals("0")) {
        Permisos.setSelectedIndex(1); 
    }

    Permisos.setBounds(500, 180, 200, 30);
    Permisos.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(Permisos);

    // Configuración de ComboBox de tipo
    String tipoo = producto[5].toString();
    Tipo.setSelectedItem(tipoo);
    Tipo.setBounds(500, 220, 200, 30);
    Tipo.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(Tipo);

    // Establecer el estado del ComboBox de permisos basado en el tipo de empleado
    if ("Gerente".equals(tipoo)) {
        Permisos.setEnabled(false);  // Deshabilitar el ComboBox
        Permisos.setSelectedIndex(0);  // Establecer en "Sí"
    } else if ("Cajero".equals(tipoo)) {
        Permisos.setEnabled(false);  // Deshabilitar el ComboBox
        Permisos.setSelectedIndex(1);  // Establecer en "No"
    } else if ("Encargado".equals(tipoo)) {
        Permisos.setEnabled(true);  // Habilitar el ComboBox
    }

    // Acción para manejar el cambio en el ComboBox de tipo
    Tipo.addItemListener(new ItemListener() {
        @Override
        public void itemStateChanged(ItemEvent e) {
            String tipoSeleccionado = (String) Tipo.getSelectedItem();
            if ("Gerente".equals(tipoSeleccionado)) {
                // Si es Gerente, habilitar permisos en "Sí" y deshabilitar el ComboBox de permisos
                Permisos.setEnabled(false);
                Permisos.setSelectedIndex(0);  // Establecer en "Sí"
            } else if ("Cajero".equals(tipoSeleccionado)) {
                // Si es Cajero, deshabilitar el ComboBox de permisos
                Permisos.setEnabled(false);
                Permisos.setSelectedIndex(1);  // Establecer en "No"
            } else if ("Encargado".equals(tipoSeleccionado)) {
                // Si es Encargado, habilitar el ComboBox de permisos para elegir entre "Sí" o "No"
                Permisos.setEnabled(true);
            }
        }
    });

    // Configurar el campo de contraseña
    JPasswordField Contra = new JPasswordField(20);  // Establecer un límite de 20 caracteres
    Contra.setBounds(500, 260, 200, 30);
    Contra.setFont(new Font("Arial", Font.BOLD, 14));
    Contenedor.add(Contra);
    Contra.setText(producto[6].toString());
    configurarContra(Contra, true);

    // Etiquetas
    JLabel id = new JLabel("ID:");
    id.setBounds(250, 20, 200, 30);
    Contenedor.add(id);
    JLabel nombre = new JLabel("Nombre:");
    nombre.setBounds(250, 60, 200, 30);
    Contenedor.add(nombre);
    JLabel apt = new JLabel("Apellido Paterno:");
    apt.setBounds(250, 100, 200, 30);
    Contenedor.add(apt);
    JLabel apm = new JLabel("Apellido Materno:");
    apm.setBounds(250, 140, 200, 30);
    Contenedor.add(apm);
    JLabel per = new JLabel("Permisos:");
    per.setBounds(250, 180, 200, 30);
    Contenedor.add(per);
    JLabel tip = new JLabel("Tipo:");
    tip.setBounds(250, 220, 200, 30);
    Contenedor.add(tip);
    JLabel con = new JLabel("Contrasena:");
    con.setBounds(250, 260, 200, 30);
    Contenedor.add(con);

    // Botón de guardar
    JButton saveButton = new JButton("Guardar");
    saveButton.setBounds(400, 300, 100, 40);
    saveButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Validar que los campos no estén vacíos o contengan solo espacios
            if (nombreField.getText().trim().isEmpty() || ApPat.getText().trim().isEmpty() || ApMat.getText().trim().isEmpty() ||
                new String(Contra.getPassword()).trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Por favor, complete todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
                return; // Detener la ejecución si algún campo está vacío
            }

            // Verificar si la contraseña se ha modificado
            char[] passwordChars = Contra.getPassword();
            String newPassword = (passwordChars.length > 0) ? new String(passwordChars) : null;

            // Si la contraseña está vacía y se quiere actualizar, mostrar mensaje
            if (newPassword != null && newPassword.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Por favor, ingrese una contraseña válida.", "Error", JOptionPane.ERROR_MESSAGE);
                return; // Detener la ejecución si la contraseña no es válida
            }

            // Preparar la consulta de actualización
            String updateQuery = "UPDATE empleado SET Nombre = ?, ApellidoPaterno = ?, ApellidoMaterno = ?, Permisos = ?, Tipo = ?, Contrasena = ? WHERE IdEmpleado = ?";

            // Determinar el valor de permisos en función de la selección
            String permisos = (Permisos.getSelectedIndex() == 0) ? "1" : "0"; // "1" si permisos es el primer índice, "0" si es el segundo

            try (java.sql.PreparedStatement ps = conexionBD.conectar().prepareStatement(updateQuery)) {
                ps.setString(1, nombreField.getText().trim());
                ps.setString(2, ApPat.getText().trim());
                ps.setString(3, ApMat.getText().trim());
                ps.setString(4, permisos); // Setear el valor de permisos (0 o 1)
                ps.setString(5, Tipo.getSelectedItem().toString());

                // Si se ha introducido una nueva contraseña, se hashea y se guarda
                if (newPassword != null && !newPassword.isEmpty()) {
                    String hashedPassword = PasswordUtils.hashPassword(newPassword); // Hashear la nueva contraseña
                    ps.setString(6, hashedPassword);
                } else {
                    // Verificar si producto[6] es null para evitar NullPointerException
                    String currentPassword = (producto[6] != null) ? producto[6].toString() : ""; // Usar "" si la contraseña original es null
                    ps.setString(6, currentPassword); // Mantener la contraseña original si no se cambia
                }

                ps.setString(7, idT.getText()); // Establecer el ID del empleado

                // Ejecutar la actualización
                int rowsUpdated = ps.executeUpdate();
                if (rowsUpdated > 0) {
                    JOptionPane.showMessageDialog(null, "Empleado actualizado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    Actualizar.this.dispose();
                    pagemp.setEnabled(true);
                    pagemp.recargarPaginaActual();
                    pagemp.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "No se pudo actualizar el empleado.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error al actualizar los datos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    });

    Contenedor.add(saveButton);
    Contenedor.repaint();
    this.setVisible(true);
}

    public void configurarnombreP(JTextField nombre, boolean soloLetras) {
    nombre.addKeyListener(new KeyAdapter() {
        @Override
        public void keyTyped(KeyEvent evt) {
            if (soloLetras) {
                val.cancelarEspaciosSeguidos2(evt, nombre);
                val.validar_caracteres(evt,"abcdefghijklmnñopqrstuvwxyzABCDEFGHIJKLMNÑOPQRSTUVWXYZ "); // Solo letras para campos específicos
                val.validar_longitud_maxima(evt, nombre, 30);
            }
        }
        @Override
        public void keyReleased(KeyEvent evt) {
            
        }
        @Override
        public void keyPressed(KeyEvent evt) {
            val.bloquear_pegado(evt);
            val.aceptar_delete_backspace(evt); 
        }
    });
}

    public void configurarnombreC(JTextField nombre, boolean soloLetras) {
    nombre.addKeyListener(new KeyAdapter() {
        @Override
        public void keyTyped(KeyEvent evt) {
            if (soloLetras) {
                val.cancelarEspaciosSeguidos2(evt, nombre);
                
                val.validar_caracteres(evt,"abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ "); // Solo letras para campos específicos
                val.validar_longitud_maxima(evt, nombre, 25);
            }
        }
        
        @Override
        public void keyPressed(KeyEvent evt) {
            val.bloquear_pegado(evt);
            val.aceptar_delete_backspace(evt); 
        }
    });
}
    
    public void configurarCorreo(JTextField Co) {
     Co.addKeyListener(new KeyAdapter() {
         @Override
         public void keyTyped(KeyEvent evt) {
             // Validar caracteres permitidos
                 val.validar_caracteres(evt, "ABCDEFGHIJKLMNÑOPQRSTUVWXYZabcdefghijklmnñopqrstuvwxyz0123456789._%+-@gmail.com");
                 // Validar longitud máxima
                 val.validar_longitud_maxima(evt, Co, 50);
                 val.cancelarEspaciosSeguidos2(evt, Co);
         }
           @Override
         public void keyPressed(KeyEvent evt) {
             val.bloquear_pegado(evt);
             val.aceptar_delete_backspace(evt); 
         }
     });
 }
    
    
    public boolean ValidarCorreo(JTextField Co) {
    String correo = Co.getText().trim(); // Obtener el texto del campo

    // Verificar si está vacío o no cumple con el patrón
    if (correo.isEmpty() || !correo.matches(EMAIL_REGEX)) {
        JOptionPane.showMessageDialog(null, 
            "El correo ingresado no es válido. Por favor, verifique la estructura.", 
            "Error de validación", 
            JOptionPane.ERROR_MESSAGE);
        Co.setForeground(Color.RED); // Cambiar el texto a rojo si no es válido
        return false; // Correo no válido
    }

    // Si es válido, restablecer el color
    Co.setForeground(Color.BLACK);
    return true; // Correo válido
}
    public void configurarAP(JTextField nombre, boolean soloLetras) {
    nombre.addKeyListener(new KeyAdapter() {
        @Override
        public void keyTyped(KeyEvent evt) {
            if (soloLetras) {
                val.cancelarEspaciosSeguidos2(evt, nombre);
                val.validar_longitud_maxima(evt, nombre, 15);
                val.validar_caracteres(evt,"abcdefghijklmnñopqrstuvwxyzABCDEFGHIJKLMNÑOPQRSTUVWXYZ"); // Solo letras para campos específicos
            }
        }
                
        @Override
        public void keyPressed(KeyEvent evt) {
            val.aceptar_delete_backspace(evt); 
            val.bloquear_pegado(evt);
        }
    });
}
    
    public void configurarprecio(JTextField precios, boolean noLetras) {
        precios.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent evt) {
                if (noLetras) {
                    val.aceptar_delete_backspace(evt);
                    //val.cancela_mas_de_un_cero(evt, precios);
                    val.cancela_mas_de_un_punto(evt, precios);
                    val.validar_caracteres(evt,"0123456789."); // Solo letras para campos específicos
                    //val.validar_longitud_maxima(evt, precios, 5);
                    val.cancela_numero_mayor_max(evt, precios, 999);
                }
            }
            @Override
            public void keyReleased(KeyEvent evt) {
                val.aceptar_delete_backspace(evt); 
                val.eliminar_ceros_iniciales(evt, precios);
            }
            @Override
            public void keyPressed(KeyEvent evt) {
                val.aceptar_delete_backspace(evt); 
                val.bloquear_pegado(evt);
            }
        });
    }
    
    public void configurarTelefono(JTextField stock, boolean noLetras) {
    stock.addKeyListener(new KeyAdapter() {
        @Override
        public void keyTyped(KeyEvent evt) {
            if (noLetras) {
                val.validar_caracteres(evt,"0123456789");
                val.validar_longitud_maxima(evt, stock, 10);
            }
        }
        
        @Override
        public void keyPressed(KeyEvent evt) {
            val.aceptar_delete_backspace(evt); 
            val.bloquear_pegado(evt);
        }
    });
}
    
    public void configurarStock(JTextField stock, boolean noLetras) {
    stock.addKeyListener(new KeyAdapter() {
        @Override
        public void keyTyped(KeyEvent evt) {
            if (noLetras) {
                //val.cancela_mas_de_un_cero(evt, stock);
                val.validar_caracteres(evt, "0123456789");
                val.cancela_numero_mayor_max(evt, stock, 65535);
            }
        }
        @Override
        public void keyReleased(KeyEvent evt) {
            val.eliminar_ceros_iniciales(evt, stock);
        }
        @Override
        public void keyPressed(KeyEvent evt) {
            val.aceptar_delete_backspace(evt); 
            val.bloquear_pegado(evt);
        }
    });
}
    
    public void configurarcategoria(JTextField cat, boolean soloLetras) {
    cat.addKeyListener(new KeyAdapter() {
        @Override
        public void keyTyped(KeyEvent evt) {
            if (soloLetras) {
                val.validar_caracteres(evt,"abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ"); // Solo letras para campos específicos
            }
        }
        @Override
        public void keyReleased(KeyEvent evt) {
            val.validar_longitud_maxima(evt, cat, 10);
        }
        @Override
        public void keyPressed(KeyEvent evt) {
            val.bloquear_pegado(evt);
        }
    });
}
    public void configurarFecha(JDateChooser dateChooser, boolean valido) {
    // Variable para almacenar la fecha previa
    final Date[] fechaAnterior = {dateChooser.getDate()};

    // Eliminar previamente cualquier escuchador para evitar duplicados
    for (PropertyChangeListener listener : dateChooser.getPropertyChangeListeners("date")) {
        dateChooser.removePropertyChangeListener("date", listener);
    }

    dateChooser.addPropertyChangeListener("date", evt -> {
        if (valido) {
            // Obtener la fecha seleccionada
            Date fechita = dateChooser.getDate();
            //if (fechita != null) {
                // Validar la fecha     
                boolean esValida = val.esFechaValida(dateChooser);

                 if (!esValida) {
                    SwingUtilities.invokeLater(() -> dateChooser.setDate(fechaAnterior[0]));
                } else {
                    // Actualizar la fecha anterior si es válida
                    fechaAnterior[0] = fechita;
                }
            }
       // }
    });
}
  
      public void configurarTipo(JTextField tipo, boolean noLetras) {
    tipo.addKeyListener(new KeyAdapter() {
        @Override
        public void keyTyped(KeyEvent evt) {
            if (noLetras) {
                // Valida solo letras para roles
                validarCaracteres(evt, "cajeroCAJEROGERENTEgerenteENCARGADOencargado");
                validarLongitudMaxima(evt, tipo, 15);
            }
        }

        @Override
        public void keyPressed(KeyEvent evt) {
            bloquearPegado(evt);
        }

        @Override
        public void keyReleased(KeyEvent evt) {
            // Al soltar la tecla, validar si el texto corresponde a los roles permitidos
            String textoIngresado = tipo.getText().trim().toLowerCase(); // Convertir a minúsculas para comparación
            if (!esRolValido(textoIngresado)) {
                JOptionPane.showMessageDialog(null, "Tipo inválido. Debe ser 'cajero', 'encargado' o 'gerente'.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                tipo.setBackground(Color.RED); // Cambiar color de fondo en caso de error
            } else {
                tipo.setBackground(Color.WHITE); // Restaurar si es válido
            }
        }
    });
}

// Validar que el texto corresponde a un rol permitido
public boolean esRolValido(String texto) {
    return texto.equals("cajero") || texto.equals("encargado") || texto.equals("gerente");
}

// Bloquear pegar
public void bloquearPegado(KeyEvent evt) {
    if (evt.isControlDown() && evt.getKeyCode() == KeyEvent.VK_V) {
        evt.consume(); // Bloquea la acción de pegar
    }
}

// Validar caracteres permitidos
public void validarCaracteres(KeyEvent evt, String caracteresPermitidos) {
    char c = evt.getKeyChar();
    if (caracteresPermitidos.indexOf(c) == -1) {
        evt.consume(); // Bloquea el carácter no permitido
    }
}

// Validar longitud máxima
private void validarLongitudMaxima(KeyEvent evt, JTextField tipo, int longitudMaxima) {
    if (tipo.getText().length() >= longitudMaxima) {
        evt.consume(); // Bloquea la tecla si supera la longitud máxima
    }
}
    
    public void configurarPermisos(JTextField permi, boolean noLetras) {
    permi.addKeyListener(new KeyAdapter() {
        @Override
        public void keyTyped(KeyEvent evt) {
            if (noLetras) {
                val.validar_caracteres(evt,"01"); // Solo letras para campos específicos
                
                val.validar_longitud_maxima(evt, permi, 1);
                
            }
        }
       
        @Override
        public void keyPressed(KeyEvent evt) {
            val.bloquear_pegado(evt);
        }
    });
}
    
    public void configurarContra(JTextField cont, boolean noLetras) {
    cont.addKeyListener(new KeyAdapter() {
        @Override
        public void keyTyped(KeyEvent evt) {
            if (noLetras) {
                val.validar_longitud_maxima(evt, cont, 20);
                val.validar_caracteres(evt, "abcdefghijklmnñopqrstuvwxyzABCDEFGHIJKLMNÑOPQRSTUVWXYZ0123456789!@#$%^&()_+={}[]|\\\\:;'<>.,?/\\`~");
                
            }
        }
       
        @Override
        public void keyPressed(KeyEvent evt) {
            val.bloquear_pegado(evt);
        }
    });
     cont.addFocusListener(new FocusAdapter() {
        @Override
        public void focusLost(FocusEvent evt) {
            String plainPassword = cont.getText();
            if (!plainPassword.isEmpty()) {
                // Genera el hash y almacénalo en el mapa
                String hashedPassword = PasswordUtils.hashPassword(plainPassword);
                hashedPasswords.put(cont, hashedPassword);

                // Borra la contraseña en texto plano para mayor seguridad
                //cont.setText(""); // Esto oculta la contraseña original
            }
        }
    });
}
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Base = new javax.swing.JPanel();
        Cabecera = new javax.swing.JPanel();
        Contenedor = new javax.swing.JPanel();
        Fondo = new javax.swing.JLabel();

        setUndecorated(true);

        Base.setBackground(new java.awt.Color(255, 102, 0));
        Base.setPreferredSize(new java.awt.Dimension(986, 517));
        Base.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Cabecera.setBackground(new java.awt.Color(255, 102, 0));
        Cabecera.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        Base.add(Cabecera, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 986, 70));

        Contenedor.setBackground(new java.awt.Color(255, 255, 255));
        Contenedor.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        Base.add(Contenedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 100, 850, 380));

        Fondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/FondoCom.jpg"))); // NOI18N
        Fondo.setPreferredSize(new java.awt.Dimension(910, 430));
        Base.add(Fondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 910, 430));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Base, javax.swing.GroupLayout.PREFERRED_SIZE, 986, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Base, javax.swing.GroupLayout.PREFERRED_SIZE, 517, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Base;
    private javax.swing.JPanel Cabecera;
    private javax.swing.JPanel Contenedor;
    private javax.swing.JLabel Fondo;
    // End of variables declaration//GEN-END:variables
}
