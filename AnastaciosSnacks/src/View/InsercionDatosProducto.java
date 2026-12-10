package View;

import Control.ProcesoCompra;
import Control.ValidarEntradasTextField;
import Model.ConexionBaseDatos;
import Model.Empleado;
//import com.sun.jdi.connect.spi.Connection;
import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;
import javax.swing.JTextField;

public class InsercionDatosProducto extends javax.swing.JFrame {
    public ABCProductos abs;
    private Empleado empleado;
    public ValidarEntradasTextField validar;
    private ConexionBaseDatos conectar;
    SimpleDateFormat sdf;
    String tipoE;
    public InsercionDatosProducto(Empleado empleadin, ABCProductos absp) {
        initComponents();
        nombreProveedor.setVisible(false);
        categoriaProducto.setVisible(false);
        tipoE="";
        validar = new ValidarEntradasTextField();
        this.empleado = empleadin;
        this.abs = absp;
        sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        label_cajero.setText("Cajero: " + empleado.getNombre() + " " + empleado.getApellido_paterno() + " " + empleado.getApellido_materno());
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String fechaHoraActual = "Fecha: " + sdf.format(new Date());
                label_fecha_hora.setText(fechaHoraActual);
            }
        });
        timer.start();
        fechita.getDateEditor().setEnabled(false);
        fechita.setDate(new Date());  // Establecer la fecha actual
        // Inicializar ComboBoxProveedor
        List<String> nombresProveedores = obtenerProveedores();
        for (String nombre : nombresProveedores) {
            ComboBoxProveedor.addItem(nombre); // Agregar nombres al ComboBox
        }
        MainAnastaciosSnacks.noCerrar(this);
    }
    public List<String> obtenerProveedores() {
        List<String> proveedores = new ArrayList<>();
        String query = "SELECT NombreCompleto FROM VistaProveedores"; // Usamos la vista creada
        this.conectar = new ConexionBaseDatos();
        try (Connection conn = conectar.conectar();
         PreparedStatement stmt = conectar.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                proveedores.add(rs.getString("NombreCompleto")); // Agregar nombres a la lista
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener proveedores: " + e.getMessage());
        }

        return proveedores; // Retornar la lista
    }


    public InsercionDatosProducto(Empleado empleadin) {
        initComponents();
        validar = new ValidarEntradasTextField();
        this.empleado = empleadin;
        //this.abs = absp;
        sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        label_cajero.setText("Cajero: " + empleado.getNombre() + " " + empleado.getApellido_paterno() + " " + empleado.getApellido_materno());
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String fechaHoraActual = "Fecha: " + sdf.format(new Date());
                label_fecha_hora.setText(fechaHoraActual);
            }
        });
        timer.start();
        fechita.getDateEditor().getUiComponent().setFocusable(false);
        fechita.addPropertyChangeListener("date", evt -> {
                if (fechita.getDate() != null) {
                        validar.esFechaValida(fechita);
                    }
                });
        fechita.getDateEditor().setEnabled(false);
        fechita.setDate(new Date());  // Establecer la fecha actual
        MainAnastaciosSnacks.noCerrar(this);
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel_principal = new javax.swing.JPanel();
        boton_autorizar = new javax.swing.JButton();
        cabecera = new javax.swing.JPanel();
        botonAtras = new javax.swing.JButton();
        label_fecha_hora = new javax.swing.JLabel();
        label_cajero = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        nombreProveedor = new javax.swing.JTextField();
        stock = new javax.swing.JTextField();
        PrecioC = new javax.swing.JTextField();
        PrecioI = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        nombre = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        fechita = new com.toedter.calendar.JDateChooser();
        tipoProducto = new javax.swing.JComboBox<>();
        ComboBoxProveedor = new javax.swing.JComboBox<>();
        categoriaProducto = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setUndecorated(true);

        panel_principal.setBackground(new java.awt.Color(255, 255, 255));
        panel_principal.setPreferredSize(new java.awt.Dimension(1366, 768));
        panel_principal.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        boton_autorizar.setBackground(new java.awt.Color(248, 174, 43));
        boton_autorizar.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 14)); // NOI18N
        boton_autorizar.setForeground(new java.awt.Color(255, 255, 255));
        boton_autorizar.setText("Insertar");
        boton_autorizar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        boton_autorizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                boton_autorizarActionPerformed(evt);
            }
        });
        panel_principal.add(boton_autorizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 593, 170, 40));

        cabecera.setBackground(new java.awt.Color(255, 102, 0));
        cabecera.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        botonAtras.setBackground(new java.awt.Color(248, 174, 43));
        botonAtras.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 14)); // NOI18N
        botonAtras.setForeground(new java.awt.Color(255, 255, 255));
        botonAtras.setText("Atras");
        botonAtras.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        botonAtras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAtrasActionPerformed(evt);
            }
        });
        cabecera.add(botonAtras, new org.netbeans.lib.awtextra.AbsoluteConstraints(1230, 20, 120, 30));

        label_fecha_hora.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 12)); // NOI18N
        label_fecha_hora.setText("Fecha: cargando...   Hora: cargando...");
        cabecera.add(label_fecha_hora, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 60, -1, -1));

        label_cajero.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 12)); // NOI18N
        label_cajero.setText("Cajero: cargando...");
        cabecera.add(label_cajero, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 20, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel7.setText("Compra a proveedor");
        cabecera.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 30, -1, -1));

        panel_principal.add(cabecera, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1366, 100));

        jPanel1.setBackground(new java.awt.Color(255, 102, 0));
        jPanel1.setMaximumSize(new java.awt.Dimension(220, 668));
        jPanel1.setMinimumSize(new java.awt.Dimension(220, 668));
        jPanel1.setPreferredSize(new java.awt.Dimension(220, 668));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/FondoCompleto.jpeg"))); // NOI18N
        jLabel1.setMaximumSize(new java.awt.Dimension(220, 668));
        jLabel1.setMinimumSize(new java.awt.Dimension(220, 668));
        jLabel1.setPreferredSize(new java.awt.Dimension(220, 668));
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        panel_principal.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Fecha de caducidad:");
        panel_principal.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 270, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Nombre proveedor: ");
        panel_principal.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 150, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("Cantidad:");
        panel_principal.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 210, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setText("Precio compra: ");
        panel_principal.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 270, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setText("Precio invitado: ");
        panel_principal.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 330, -1, -1));

        nombreProveedor.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        nombreProveedor.setForeground(new java.awt.Color(204, 204, 204));
        nombreProveedor.setText("Ingrese el id del proveedor...");
        nombreProveedor.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                nombreProveedorFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                nombreProveedorFocusLost(evt);
            }
        });
        nombreProveedor.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                nombreProveedorMousePressed(evt);
            }
        });
        nombreProveedor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nombreProveedorKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                nombreProveedorKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                nombreProveedorKeyTyped(evt);
            }
        });
        panel_principal.add(nombreProveedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 490, 190, 30));

        stock.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        stock.setForeground(new java.awt.Color(204, 204, 204));
        stock.setText("Ingrese la cantidad de stock");
        stock.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                stockFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                stockFocusLost(evt);
            }
        });
        stock.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                stockMousePressed(evt);
            }
        });
        stock.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                stockKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                stockKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                stockKeyTyped(evt);
            }
        });
        panel_principal.add(stock, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 210, 190, 30));

        PrecioC.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        PrecioC.setForeground(new java.awt.Color(204, 204, 204));
        PrecioC.setText("Ingrese el precio de compra");
        PrecioC.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                PrecioCFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                PrecioCFocusLost(evt);
            }
        });
        PrecioC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                PrecioCMousePressed(evt);
            }
        });
        PrecioC.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PrecioCKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                PrecioCKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                PrecioCKeyTyped(evt);
            }
        });
        panel_principal.add(PrecioC, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 270, 190, 30));

        PrecioI.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        PrecioI.setForeground(new java.awt.Color(204, 204, 204));
        PrecioI.setText("Ingrese el precio de venta a invitados");
        PrecioI.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                PrecioIFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                PrecioIFocusLost(evt);
            }
        });
        PrecioI.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                PrecioIMousePressed(evt);
            }
        });
        PrecioI.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PrecioIKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                PrecioIKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                PrecioIKeyTyped(evt);
            }
        });
        panel_principal.add(PrecioI, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 330, 230, 30));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setText("Nombre de producto:");
        panel_principal.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 150, -1, -1));

        nombre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        nombre.setForeground(new java.awt.Color(204, 204, 204));
        nombre.setText("Ingrese nombre del producto");
        nombre.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                nombreFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                nombreFocusLost(evt);
            }
        });
        nombre.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                nombreMousePressed(evt);
            }
        });
        nombre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nombreKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                nombreKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                nombreKeyTyped(evt);
            }
        });
        panel_principal.add(nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 150, 190, 30));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel10.setText("Categoria:");
        panel_principal.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 210, -1, -1));

        fechita.setBackground(new java.awt.Color(255, 255, 255));
        fechita.setDateFormatString("dd/MM/yyyy");
        fechita.setFocusable(false);
        fechita.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        fechita.setPreferredSize(new java.awt.Dimension(100, 25));
        fechita.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                fechitaPropertyChange(evt);
            }
        });
        fechita.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                fechitaKeyPressed(evt);
            }
        });
        panel_principal.add(fechita, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 270, 140, -1));

        tipoProducto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Botanas", "Fuerte", "Kids", "Bebidas", "Extras" }));
        panel_principal.add(tipoProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 210, 180, -1));

        ComboBoxProveedor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        panel_principal.add(ComboBoxProveedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 150, 270, 30));

        categoriaProducto.setText("jTextField1");
        panel_principal.add(categoriaProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 530, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panel_principal, javax.swing.GroupLayout.PREFERRED_SIZE, 1366, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panel_principal, javax.swing.GroupLayout.PREFERRED_SIZE, 768, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void boton_autorizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton_autorizarActionPerformed
        if (!(stock.getText().isEmpty() || stock.getText().equals("Ingrese la cantidad de stock") ||
          PrecioC.getText().isEmpty() || PrecioC.getText().equals("Ingrese el precio de compra") ||
          PrecioI.getText().isEmpty() || PrecioI.getText().equals("Ingrese el precio de venta a invitados") ||
          nombre.getText().isEmpty() || nombre.getText().equals("Ingrese nombre del producto") ||
          fechita.getDate() == null)) { // Validar que la fecha no sea nula

        try {
            // Configurar valores
            String proveedorSeleccionado = (String) ComboBoxProveedor.getSelectedItem();
            nombreProveedor.setText(proveedorSeleccionado);

            String categoria_producto = (String) tipoProducto.getSelectedItem();
            categoriaProducto.setText(categoria_producto);

            // Validar que los campos stock, precioC y precioI contienen números válidos
            int stockValue = 0;
            double precioC = 0.0, precioI = 0.0;
            
            try {
                stockValue = Integer.parseInt(stock.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "El valor de stock debe ser un número válido.");
                return;
            }

            try {
                precioC = Double.parseDouble(PrecioC.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "El valor del precio de compra debe ser un número válido.");
                return;
            }

            try {
                precioI = Double.parseDouble(PrecioI.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "El valor del precio de venta a invitados debe ser un número válido.");
                return;
            }

            // Verificar que el precio invitado sea mayor al precio de compra
            if (precioI <= precioC) {
                JOptionPane.showMessageDialog(null, "El precio de venta a invitados debe ser mayor al precio de compra.");
                return;
            }

            // Verificar que el stock sea mayor a 0
            if (stockValue <= 0) {
                JOptionPane.showMessageDialog(null, "El stock debe ser mayor a 0.");
                return;
            }

            // Verificar que la fecha sea igual o posterior al día de hoy
            java.util.Date fechaSeleccionada = fechita.getDate();
            java.util.Date fechaHoy = new java.util.Date(); // Fecha actual

            if (fechaSeleccionada.before(fechaHoy)) {
                JOptionPane.showMessageDialog(null, "La fecha de caducidad debe ser igual o posterior al día de hoy.");
                return;
            }

            // Crear instancia de la clase de proceso
            ProcesoCompra comprita = new ProcesoCompra();

            // Llamar al método realizarCompra
            comprita.realizarCompra(
                empleado.getId_empleado(),
                nombreProveedor,   // JTextField
                stock,             // JTextField
                PrecioC,           // JTextField
                PrecioI,           // JTextField
                nombre,            // JTextField
                categoriaProducto, // JTextField
                fechita,            // JDateChooser
                this              // Pasar la instancia de la interfaz para reiniciar campos    
            );

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Ocurrió un error: " + e.getMessage());
            return;
        }
    } else {
        JOptionPane.showMessageDialog(null, "Verifique los campos y vuelva a intentarlo.");
        return;
    }

    }//GEN-LAST:event_boton_autorizarActionPerformed
    public void reiniciarCampos(){
        nombreProveedor.setText("Ingrese nombre del proveedor");
        stock.setText("Ingrese la cantidad de stock");
        PrecioC.setText("Ingrese el precio de compra");
        PrecioI.setText("Ingrese el precio de venta a invitados");
        nombre.setText("Ingrese nombre del producto");
        categoriaProducto.setText("Ingrese la categoría del producto");

        // Reiniciar la fecha a la fecha actual
        fechita.setDate(new Date());  // Establecer la fecha actual
    }
    private void botonAtrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAtrasActionPerformed
        abs.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_botonAtrasActionPerformed

    private void fechitaPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_fechitaPropertyChange
        if (fechita.getDate() != null) {
            validar.esFechaValida(fechita);
        }
    }//GEN-LAST:event_fechitaPropertyChange

    private void nombreProveedorFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_nombreProveedorFocusGained
        if(nombreProveedor.getText().equals("Ingrese el id del proveedor...")){
            nombreProveedor.setText("");
            nombreProveedor.setForeground(Color.black);
        }
    }//GEN-LAST:event_nombreProveedorFocusGained

    private void nombreProveedorFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_nombreProveedorFocusLost
        if(nombreProveedor.getText().isEmpty()){
            nombreProveedor.setText("Ingrese el id del proveedor...");
            nombreProveedor.setForeground(Color.gray);
        }
    }//GEN-LAST:event_nombreProveedorFocusLost

    private void stockFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_stockFocusGained
        if(stock.getText().equals("Ingrese la cantidad de stock")){
            stock.setText("");
            stock.setForeground(Color.black);
        }
    }//GEN-LAST:event_stockFocusGained

    private void stockFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_stockFocusLost
        if(stock.getText().isEmpty()){
            stock.setText("Ingrese la cantidad de stock");
            stock.setForeground(Color.gray);
        }
    }//GEN-LAST:event_stockFocusLost

    private void PrecioCFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_PrecioCFocusGained
        if(PrecioC.getText().equals("Ingrese el precio de compra")){
            PrecioC.setText("");
            PrecioC.setForeground(Color.black);
        }
    }//GEN-LAST:event_PrecioCFocusGained

    private void PrecioCFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_PrecioCFocusLost
        if(PrecioC.getText().isEmpty()){
            PrecioC.setText("Ingrese el precio de compra");
            PrecioC.setForeground(Color.gray);
        }
    }//GEN-LAST:event_PrecioCFocusLost

    private void PrecioIFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_PrecioIFocusGained
        if(PrecioI.getText().equals("Ingrese el precio de venta a invitados")){
            PrecioI.setText("");
            PrecioI.setForeground(Color.black);
        }
    }//GEN-LAST:event_PrecioIFocusGained

    private void PrecioIFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_PrecioIFocusLost
        if(PrecioI.getText().isEmpty()){
            PrecioI.setText("Ingrese el precio de venta a invitados");
            PrecioI.setForeground(Color.gray);
        }
    }//GEN-LAST:event_PrecioIFocusLost

    private void nombreFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_nombreFocusGained
        if(nombre.getText().equals("Ingrese nombre del producto")){
            nombre.setText("");
            nombre.setForeground(Color.black);
        }
    }//GEN-LAST:event_nombreFocusGained

    private void nombreFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_nombreFocusLost
        if(nombre.getText().isEmpty()){
            nombre.setText("Ingrese nombre del producto");
            nombre.setForeground(Color.gray);
        }
    }//GEN-LAST:event_nombreFocusLost

    private void nombreProveedorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nombreProveedorKeyPressed
        validar.aceptar_delete_backspace(evt); 
        validar.bloquear_pegado(evt);
    }//GEN-LAST:event_nombreProveedorKeyPressed

    private void nombreProveedorKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nombreProveedorKeyReleased
        validar.eliminar_ceros_iniciales(evt, nombreProveedor);
    }//GEN-LAST:event_nombreProveedorKeyReleased

    private void nombreProveedorKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nombreProveedorKeyTyped
        validar.cancela_mas_de_un_cero(evt, nombreProveedor);
        validar.validar_caracteres(evt, "0123456789");
        validar.cancela_numero_mayor_max(evt, nombreProveedor, 21);
        validar.validar_longitud_maxima(evt, nombreProveedor, 2);
    }//GEN-LAST:event_nombreProveedorKeyTyped

    private void nombreProveedorMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nombreProveedorMousePressed
        if(nombreProveedor.getText().equals("Ingrese el id del proveedor...")){
            nombreProveedor.setText("");
            nombreProveedor.setForeground(Color.black);
        }
    }//GEN-LAST:event_nombreProveedorMousePressed

    private void stockKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_stockKeyPressed
        validar.aceptar_delete_backspace(evt); 
        validar.bloquear_pegado(evt);
    }//GEN-LAST:event_stockKeyPressed

    private void PrecioCKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PrecioCKeyPressed
        validar.aceptar_delete_backspace(evt); 
        validar.bloquear_pegado(evt);
    }//GEN-LAST:event_PrecioCKeyPressed

    private void PrecioIKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PrecioIKeyPressed
        validar.aceptar_delete_backspace(evt); 
        validar.bloquear_pegado(evt);
    }//GEN-LAST:event_PrecioIKeyPressed

    private void nombreKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nombreKeyPressed
        validar.aceptar_delete_backspace(evt); 
        validar.bloquear_pegado(evt);
    }//GEN-LAST:event_nombreKeyPressed

    private void fechitaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_fechitaKeyPressed
        validar.aceptar_delete_backspace(evt); 
        validar.bloquear_pegado(evt);
    }//GEN-LAST:event_fechitaKeyPressed

    private void stockKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_stockKeyReleased
        validar.eliminar_ceros_iniciales(evt, stock);
    }//GEN-LAST:event_stockKeyReleased

    private void PrecioCKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PrecioCKeyReleased
        validar.eliminar_ceros_iniciales(evt, PrecioC);
    }//GEN-LAST:event_PrecioCKeyReleased

    private void PrecioIKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PrecioIKeyReleased
        validar.eliminar_ceros_iniciales(evt, PrecioI);
    }//GEN-LAST:event_PrecioIKeyReleased

    private void nombreKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nombreKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_nombreKeyReleased

    private void stockKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_stockKeyTyped
        validar.cancela_mas_de_un_cero(evt, stock);
        validar.validar_caracteres(evt, "0123456789");
        validar.validar_longitud_maxima(evt, stock, 4);
        validar.cancela_numero_mayor_max(evt, stock, 65535);
    }//GEN-LAST:event_stockKeyTyped

    private void PrecioCKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PrecioCKeyTyped
        validar.cancela_mas_de_un_cero(evt, PrecioC);
        validar.validar_caracteres(evt, "0123456789");
        validar.validar_longitud_maxima(evt, PrecioC, 4);
        validar.cancela_numero_mayor_max(evt, PrecioC, 999);
    }//GEN-LAST:event_PrecioCKeyTyped

    private void PrecioIKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PrecioIKeyTyped
        validar.cancela_mas_de_un_cero(evt, PrecioI);
        validar.validar_caracteres(evt, "0123456789");
        validar.validar_longitud_maxima(evt, PrecioI, 4);
        validar.cancela_numero_mayor_max(evt, PrecioI, 999);
    }//GEN-LAST:event_PrecioIKeyTyped

    private void nombreKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nombreKeyTyped
        validar.cancelarEspaciosSeguidos2(evt, nombre);
        validar.validar_caracteres(evt, " abcdefghijklmnñopqrstuvwxyzABCDEFGHIJKLMNÑOPQRSTUVWXYZ");
        validar.validar_longitud_maxima(evt, nombre, 30);
    }//GEN-LAST:event_nombreKeyTyped

    private void stockMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_stockMousePressed
        if(stock.getText().equals("Ingrese la cantidad de stock")){
            stock.setText("");
            stock.setForeground(Color.black);
        }
    }//GEN-LAST:event_stockMousePressed

    private void PrecioCMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrecioCMousePressed
        if(PrecioC.getText().equals("Ingrese el precio de compra")){
            PrecioC.setText("");
            PrecioC.setForeground(Color.black);
        }
    }//GEN-LAST:event_PrecioCMousePressed

    private void PrecioIMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrecioIMousePressed
        if(PrecioI.getText().equals("Ingrese el precio de venta a invitados")){
            PrecioI.setText("");
            PrecioI.setForeground(Color.black);
        }
    }//GEN-LAST:event_PrecioIMousePressed

    private void nombreMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nombreMousePressed
        if(nombre.getText().equals("Ingrese nombre del producto")){
            nombre.setText("");
            nombre.setForeground(Color.black);
        }
    }//GEN-LAST:event_nombreMousePressed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> ComboBoxProveedor;
    private javax.swing.JTextField PrecioC;
    private javax.swing.JTextField PrecioI;
    private javax.swing.JButton botonAtras;
    private javax.swing.JButton boton_autorizar;
    private javax.swing.JPanel cabecera;
    private javax.swing.JTextField categoriaProducto;
    private com.toedter.calendar.JDateChooser fechita;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel label_cajero;
    private javax.swing.JLabel label_fecha_hora;
    private javax.swing.JTextField nombre;
    private javax.swing.JTextField nombreProveedor;
    private javax.swing.JPanel panel_principal;
    private javax.swing.JTextField stock;
    private javax.swing.JComboBox<String> tipoProducto;
    // End of variables declaration//GEN-END:variables
}
