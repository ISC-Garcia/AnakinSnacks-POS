package View;
import Control.ValidarEntradasTextField;
import Control.IngresarDatos;
import Control.ObtenerDatos;
import javax.swing.*;
import java.sql.*;
import Model.ConexionBaseDatos;
import Model.Empleado;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;
import javax.swing.*;
import java.awt.event.*;

public class ABCProductos extends javax.swing.JFrame {
    private ValidarEntradasTextField val= new ValidarEntradasTextField();
    DefaultTableModel modelo = new DefaultTableModel();
    private String tablaSeleccionada = "";
    private ConexionBaseDatos conexionBD;
    public Empleado empleado;
    public IngresarDatos dato =new IngresarDatos();
     private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    public String ee;
    
    public JTable getTable_Productos() {
        return Table_Productos;
    }
    public void actualizarTabla(DefaultTableModel modelo) {
         if (modelo != null) {
            Table_Productos.setModel(modelo);
        } else {
            System.out.println("Ha ocurrido un error");
        }
        }
        public void setTable_Productos(JTable Table_Productos) {
            this.Table_Productos = Table_Productos;
        }
         public String getTablaSeleccionada() {
        return tablaSeleccionada;
    }
    public ABCProductos(Empleado empleadin) {
        
       // Inicializar atributos
       this.empleado = empleadin;
       // Inicializar componentes de la interfaz
       initComponents();
       
       Button_Busqueda.setVisible(false);
       Button_LimpiarB.setVisible(false);
       this.setSize(1366, 768); // Tamaño fijo de la ventana
       this.setLayout(null);    // Usar layout manual
       this.conexionBD = new ConexionBaseDatos();
       if (empleadin == null) {
           throw new IllegalArgumentException("El empleado no puede ser nulo.");
       }
       

       // Configurar cabecera
       configurarCabecera();

       // Configurar tabla


       // Configurar ComboBox según el tipo de empleado
       //configurarComboBoxBusqueda();

       // Configurar campo de texto de búsqueda

       configurarTextFieldBusqueda(TextField_Busqueda);
       configurarComboBoxBusqueda();

       // Configurar ventana principal

       //this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Cerrar aplicación al salir
       this.setVisible(true); // Mostrar ventana

       // Configurar ComboBox según el tipo de empleado

       
       
        jScrollPane2.getViewport().setBackground(new java.awt.Color(255, 255, 255));
        Table_Productos.setFillsViewportHeight(true);
    configurarTabla();
        actualizarTabla(); 
        
        MainAnastaciosSnacks.noCerrar(this);
}

private void configurarCabecera() {
        // Panel cabecera
        JPanel cabecera = new JPanel();
        cabecera.setLayout(null); // Layout manual para controlar las posiciones
        cabecera.setBackground(new Color(255, 102, 0)); // Fondo naranja
        cabecera.setBounds(0, 0, 1366, 100); // Tamaño: ancho 1366, alto 100

        // Label del cajero
        JLabel label_cajero = new JLabel();
        label_cajero.setText("Cajero: " + empleado.getNombre() + " " +
                             empleado.getApellido_paterno() + " " +
                             empleado.getApellido_materno());
        label_cajero.setFont(new Font("Arial", Font.BOLD, 14));
        label_cajero.setOpaque(true);
        label_cajero.setForeground(Color.BLACK);
        label_cajero.setBackground(new Color(255, 102, 0));
        label_cajero.setBounds(1100, 40, 500, 30);
        System.out.print(label_cajero.getText());

        // Label de la fecha y hora
        JLabel label_fecha_hora = new JLabel();
        label_fecha_hora.setFont(new Font("Arial", Font.PLAIN, 14)); // Fuente estándar
        label_fecha_hora.setOpaque(true);
        label_fecha_hora.setBackground(new Color(255, 102, 0)); // Fondo igual que el panel
        label_fecha_hora.setForeground(Color.BLACK); // Color de texto
        label_fecha_hora.setBounds(1100, 60, 300, 30); // Ajustar posición y tamaño

        // Timer para actualizar la hora cada segundo
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String fechaHoraActual = "Fecha: " + new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new java.util.Date());
                label_fecha_hora.setText(fechaHoraActual);
            }
        });
        timer.start();

        // Agregar etiquetas al panel cabecera
        cabecera.add(label_fecha_hora);
        cabecera.add(label_cajero);

        // Agregar el panel cabecera al JFrame
        this.add(cabecera);
        this.revalidate();  // Actualiza el diseño
        this.repaint();
    }
private void configurarTabla() {
    DefaultTableModel model = new DefaultTableModel(
        new Object[][] {},
        new String[] { "ID Producto", "Nombre", "Precio Empleado", "Precio Invitado", "Stock", "Fecha de Caducidad", "Categoría" }
    ) {
        @Override
        public boolean isCellEditable(int rowIndex, int columnIndex) {
            return false; // Celdas no editables
        }
    };

    Table_Productos.setModel(model);

    // Cambiar el color de fondo de los encabezados de las columnas
    JTableHeader tableHeader = Table_Productos.getTableHeader();
    tableHeader.setBackground(new Color(255, 170, 50));
    tableHeader.setForeground(Color.BLACK);

    // Configurar propiedades de la tabla
    Table_Productos.setRowHeight(40);
    Table_Productos.setEnabled(false); // Deshabilitar todas las interacciones
    Table_Productos.getTableHeader().setReorderingAllowed(false);
    Table_Productos.setShowGrid(true);
    Table_Productos.setGridColor(new Color(220, 220, 220));
    Table_Productos.setIntercellSpacing(new Dimension(0, 0));
}

private void configurarRenderizadorTabla() {
    Table_Productos.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                       boolean hasFocus, int row, int column) {
            JLabel comp = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            if (isSelected) {
                comp.setBackground(new Color(255, 170, 50));
                comp.setForeground(Color.BLACK);
                if (hasFocus) {
                    comp.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
                }
            } else {
                comp.setBackground(table.getBackground());
                comp.setForeground(table.getForeground());
                comp.setBorder(null);
            }
            if (column == 0 || column == 1 || column == 2 || column == 3 || column == 4 || column == 5 || column == 6) {
                comp.setHorizontalAlignment(SwingConstants.CENTER);
            } else {
                comp.setHorizontalAlignment(SwingConstants.LEFT);
            }
            return comp;
        }
    });

    // Cambiar el color de fondo de los encabezados de las columnas
    JTableHeader tableHeader = Table_Productos.getTableHeader();
    tableHeader.setBackground(new Color(255, 170, 50));
    tableHeader.setForeground(Color.BLACK);
    Table_Productos.setOpaque(true);
}

/*private void configurarTablaEstilo() {
    // Estilo de encabezados
    JTableHeader header = Table_Productos.getTableHeader();
    header.setFont(new Font("Arial", Font.BOLD, 14));
    header.setBackground(new Color(255, 102, 0)); // Naranja
    header.setForeground(Color.WHITE); // Blanco
    header.setReorderingAllowed(false); // Bloquear movimiento de columnas
    header.setResizingAllowed(false); // Bloquear cambio de tamaño de columnas

    // Estilo de contenido
    Table_Productos.setFont(new Font("Arial", Font.PLAIN, 12));
    Table_Productos.setRowHeight(25); // Altura de las filas
    Table_Productos.setGridColor(new Color(230, 230, 230)); // Color de las líneas de la tabla
    Table_Productos.setBackground(Color.WHITE); // Fondo blanco
    Table_Productos.setForeground(Color.BLACK); // Texto negro
    Table_Productos.setSelectionBackground(new Color(255, 204, 102)); // Fondo al seleccionar
    Table_Productos.setSelectionForeground(Color.BLACK); // Texto al seleccionar

    // Alineación del contenido de las columnas
    DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
    centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

    for (int i = 0; i < Table_Productos.getColumnCount(); i++) {
        Table_Productos.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
    }

    // Agregar la tabla a un JScrollPane
    JScrollPane scrollPane = new JScrollPane(Table_Productos);
    scrollPane.setBounds(50, 150, 1250, 400); // Posición y tamaño del JScrollPane
    this.add(scrollPane); // Agregar el JScrollPane al JFrame
}*/

private void configurarComboBoxBusqueda() {
    // Opciones por tipo de empleado
    Map<String, String[]> opcionesPorEmpleado = new HashMap<>();
    opcionesPorEmpleado.put(empleado.getTipo(), new String[]{""});
    if (empleado.getTipo().equals("Cajero")) {
        opcionesPorEmpleado.put(empleado.getTipo(), new String[]{"Productos", "Clientes"});
    } else {
        opcionesPorEmpleado.put(empleado.getTipo(), new String[]{"Productos", "Clientes", "Proveedores", "Empleados"});
    }

    // Agregar opciones al ComboBox
    String[] opciones = opcionesPorEmpleado.getOrDefault(empleado.getTipo(), new String[]{});
    for (String opcion : opciones) {
        ComboBox_Busqueda.addItem(opcion);
    }

    // Seleccionar primera opción por defecto, si hay opciones
    if (opciones.length > 0) {
        ComboBox_Busqueda.setSelectedIndex(0);
    }
}

    
    public void configurarTextFieldBusqueda(JTextField busca){
        busca.addKeyListener(new KeyAdapter() {
        @Override
        public void keyTyped(KeyEvent evt) {
        val.aceptar_delete_backspace(evt);
        val.cancelarEspaciosSeguidos2(evt, busca);
        val.validar_caracteres(evt, " abcdefghijklmnñopqrstuvwxyzABCDEFGHIJKLMNÑOPQRSTUVWXYZ");
        busqueda();
        }
        
        @Override
        public void keyPressed(KeyEvent evt) {
        val.bloquear_pegado(evt);
        busqueda();
        }
        });
    }
    
    
    
    //Agregar la JTABLE_PRODUCTOS
    private void agregarTableModelListener() {
            
            Table_Productos.getModel().addTableModelListener(new TableModelListener() {
            @Override
            public void tableChanged(TableModelEvent e) {
                if (e.getType() == TableModelEvent.UPDATE) {
                    int fila = e.getFirstRow();
                    int columna = e.getColumn();
                    String nuevoValor = Table_Productos.getValueAt(fila, columna).toString();
                    String idProducto = Table_Productos.getValueAt(fila, 0).toString();  // Asumiendo que la primera columna es el ID
                    String nombreColumna = Table_Productos.getColumnName(columna);
                    IngresarDatos ing= new IngresarDatos();
                    ing.actualizarProducto(idProducto, nombreColumna, nuevoValor);
                }
            }
        });
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        cabecera = new javax.swing.JPanel();
        Button_Busqueda = new javax.swing.JButton();
        TextField_Busqueda = new javax.swing.JTextField();
        Button_Volver = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        Table_Productos = new javax.swing.JTable();
        Button_Insertar = new javax.swing.JButton();
        Button_Eliminar = new javax.swing.JButton();
        Button_Actualizar = new javax.swing.JButton();
        Label_Insertar = new javax.swing.JLabel();
        Label_Actualizar = new javax.swing.JLabel();
        Label_Eliminar = new javax.swing.JLabel();
        ComboBox_Busqueda = new javax.swing.JComboBox<>();
        Button_LimpiarB = new javax.swing.JButton();
        Comida = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setMaximumSize(new java.awt.Dimension(1366, 782));
        setMinimumSize(new java.awt.Dimension(1366, 782));
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setMaximumSize(new java.awt.Dimension(1366, 782));
        jPanel1.setMinimumSize(new java.awt.Dimension(1366, 782));
        jPanel1.setPreferredSize(new java.awt.Dimension(1366, 782));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        cabecera.setBackground(new java.awt.Color(255, 102, 0));
        cabecera.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(cabecera, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 0, 890, 90));

        Button_Busqueda.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/busqueda1.jpg"))); // NOI18N
        Button_Busqueda.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Button_Busqueda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_BusquedaActionPerformed(evt);
            }
        });
        jPanel1.add(Button_Busqueda, new org.netbeans.lib.awtextra.AbsoluteConstraints(1260, 180, 40, 50));

        TextField_Busqueda.setBackground(new java.awt.Color(255, 255, 204));
        TextField_Busqueda.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        TextField_Busqueda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TextField_BusquedaActionPerformed(evt);
            }
        });
        jPanel1.add(TextField_Busqueda, new org.netbeans.lib.awtextra.AbsoluteConstraints(1090, 190, 160, 30));

        Button_Volver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Volver.png"))); // NOI18N
        Button_Volver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_VolverActionPerformed(evt);
            }
        });
        jPanel1.add(Button_Volver, new org.netbeans.lib.awtextra.AbsoluteConstraints(1230, 680, 60, 50));

        Table_Productos.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Table_Productos.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        Table_Productos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "IdProducto", "Nombre", "PrecioEmpleado", "PrecioInvitado", "Stock", "FechaCaducidad", "Categoria"
            }
        ));
        Table_Productos.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        Table_Productos.setGridColor(new java.awt.Color(0, 0, 0));
        Table_Productos.setSelectionBackground(new java.awt.Color(255, 170, 50));
        jScrollPane2.setViewportView(Table_Productos);

        jPanel1.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 260, 770, 380));

        Button_Insertar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Insertar.jpg"))); // NOI18N
        Button_Insertar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Button_Insertar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_InsertarActionPerformed(evt);
            }
        });
        jPanel1.add(Button_Insertar, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 180, 50, 50));

        Button_Eliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Editar.jpg"))); // NOI18N
        Button_Eliminar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Button_Eliminar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Button_EliminarMouseClicked(evt);
            }
        });
        Button_Eliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_EliminarActionPerformed(evt);
            }
        });
        jPanel1.add(Button_Eliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 180, -1, 50));

        Button_Actualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Actualizar.jpg"))); // NOI18N
        Button_Actualizar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Button_Actualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_ActualizarActionPerformed(evt);
            }
        });
        jPanel1.add(Button_Actualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 180, 40, 50));

        Label_Insertar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Label_Insertar.setText("Insertar");
        jPanel1.add(Label_Insertar, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 230, 50, 20));

        Label_Actualizar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Label_Actualizar.setText("Recargar");
        jPanel1.add(Label_Actualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 230, -1, -1));

        Label_Eliminar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Label_Eliminar.setText("Modificar");
        Label_Eliminar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel1.add(Label_Eliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 230, 60, -1));

        ComboBox_Busqueda.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        ComboBox_Busqueda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComboBox_BusquedaActionPerformed(evt);
            }
        });
        jPanel1.add(ComboBox_Busqueda, new org.netbeans.lib.awtextra.AbsoluteConstraints(1090, 140, 170, 30));

        Button_LimpiarB.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/limpiar.png"))); // NOI18N
        Button_LimpiarB.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Button_LimpiarB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_LimpiarBActionPerformed(evt);
            }
        });
        jPanel1.add(Button_LimpiarB, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 180, 40, 50));

        Comida.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/FondoCom.jpg"))); // NOI18N
        Comida.setText("jLabel1");
        jPanel1.add(Comida, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 480, 770));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1366, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 782, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void Button_BusquedaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_BusquedaActionPerformed
       
       busqueda();
    }//GEN-LAST:event_Button_BusquedaActionPerformed

    public void busqueda(){
        String busqueda = TextField_Busqueda.getText();
       String tablas= (String)getComboBox_Busqueda().getSelectedItem();
       ObtenerDatos datito = new ObtenerDatos();
       switch(tablas){
            
           case "Productos":
                    
                    modelo = datito.buscarPorNombre(busqueda,tablaSeleccionada);
                    // Actualizar el JTable con el modelo de datos obtenido
                    Table_Productos.setModel(modelo);
            break;
            case "Clientes":
                    
                    modelo = datito.buscarPorNombre(busqueda,tablaSeleccionada);
                    // Actualizar el JTable con el modelo de datos obtenido
                    Table_Productos.setModel(modelo);
            break;
            case "Proveedores":
                    modelo = datito.buscarPorNombre(busqueda,tablaSeleccionada);
                    // Actualizar el JTable con el modelo de datos obtenido
                    Table_Productos.setModel(modelo);
            break;
            case "Empleados":
            modelo = datito.buscarPorNombre(busqueda, tablaSeleccionada);
            Table_Productos.setModel(modelo);
            
            
            break;
       }
       //configurarTabla();
       configurarRenderizadorTabla();
        jScrollPane2.getViewport().setBackground(new java.awt.Color(255, 255, 255));
        Table_Productos.setFillsViewportHeight(true);
    }
    
    public JTextField getTextField_Busqueda() {
        return TextField_Busqueda;
    }

    public void setTextField_Busqueda(JTextField TextField_Busqueda) {
        this.TextField_Busqueda = TextField_Busqueda;
    }

    private void TextField_BusquedaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TextField_BusquedaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TextField_BusquedaActionPerformed

    private void Button_VolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_VolverActionPerformed
        
        if (empleado != null) {
            V_Principal zy = new V_Principal(empleado); 
            this.setVisible(false);
            zy.setVisible(true);
            
        }
    }//GEN-LAST:event_Button_VolverActionPerformed

    //Aun no funciona
    private void Button_ActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_ActualizarActionPerformed
       actualizarTabla();   
       TextField_Busqueda.setText("");
       TextField_Busqueda.repaint();
    }//GEN-LAST:event_Button_ActualizarActionPerformed
    public void actualizarTabla(){
        try {
            String consultaSQL = "UPDATE empleados SET estado = 'activo'";  // O cualquier otra actualización general
            // Ejecutar la consulta de actualización
            dato.ejecutarActualizacion(consultaSQL, new String[]{});
            ComboBox_Busqueda.setSelectedIndex(0);
            // Recargar la tabla después de la actualización
            dato.recargarTabla(Table_Productos);  // Pasa el JTable a recargar los datos

        } catch (SQLException e) {
            e.printStackTrace();  // Imprimir error si ocurre alguna excepción
        }
    }
    //Tampoco funciona
    private void Button_InsertarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_InsertarActionPerformed
        if (empleado != null) {
            
            String tabla= (String)getComboBox_Busqueda().getSelectedItem();
            if(!tabla.equals("Productos")){
                InsercionDatos dat= new InsercionDatos(empleado,tabla, this);
                
                dat.setVisible(true);
            }
            if(tabla.equals("Productos")){
                InsercionDatosProducto insetarProducto = new InsercionDatosProducto(empleado, this);
                insetarProducto.setVisible(true);
                
            }
            this.setVisible(false);
            
        }
        
        
        
        
        
        
        
        
    }//GEN-LAST:event_Button_InsertarActionPerformed

    private void ComboBox_BusquedaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboBox_BusquedaActionPerformed
       // Obtener la selección del ComboBox
    String seleccion = (String) ComboBox_Busqueda.getSelectedItem();
    // Definir la consulta SQL según la selección
    String consultaSQL;
    if(this.empleado!=null){
    switch (seleccion) {
        case "Empleados":
            consultaSQL = "SELECT * FROM empleado";
            tablaSeleccionada = "empleado";  
            break;
        case "Productos":
            consultaSQL = "SELECT * FROM producto";
            tablaSeleccionada = "producto"; 
            break;
        case "Clientes":
            
            consultaSQL = "SELECT * FROM cliente";
            tablaSeleccionada = "cliente"; 
            break;
        case "Proveedores":
            consultaSQL = "SELECT * FROM proveedor";
            tablaSeleccionada = "proveedor"; 
            break;
        default:
            consultaSQL = "";
            break;
        }
    // Cargar los datos de la tabla en base a la consulta generada
    if (!consultaSQL.isEmpty()) {
        cargarDatosEnTabla(consultaSQL);
                }
            }
    busqueda();

configurarRenderizadorTabla();
    jScrollPane2.getViewport().setBackground(new java.awt.Color(255, 255, 255));
        Table_Productos.setFillsViewportHeight(true);
    }//GEN-LAST:event_ComboBox_BusquedaActionPerformed

    private void Button_LimpiarBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_LimpiarBActionPerformed
        ObtenerDatos datito = new ObtenerDatos();
        datito.limpiarBusqueda(getTable_Productos().toString());
    }//GEN-LAST:event_Button_LimpiarBActionPerformed

    private void Button_EliminarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Button_EliminarMouseClicked
        if(empleado!=null){
            this.setVisible(false);
            if(ComboBox_Busqueda.getSelectedIndex()==0){
                PaginacionProductos el=new PaginacionProductos(empleado);
                el.setVisible(true);
            }
            if(ComboBox_Busqueda.getSelectedIndex()==1){
                PaginacionClientes el=new PaginacionClientes(empleado);
                el.setVisible(true);
            }
            if(ComboBox_Busqueda.getSelectedIndex()==2){
                PaginacionProveedores el=new PaginacionProveedores(empleado);
                el.setVisible(true);
            }
            if(ComboBox_Busqueda.getSelectedIndex()==3){
                PaginacionEmpleados el=new PaginacionEmpleados(empleado);
                el.setVisible(true);
            }
        }
    }//GEN-LAST:event_Button_EliminarMouseClicked

    private void Button_EliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_EliminarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Button_EliminarActionPerformed
    
    
    public JComboBox<String> getComboBox_Busqueda() {
        return ComboBox_Busqueda;
    }

    public void setComboBox_Busqueda(JComboBox<String> ComboBox_Busqueda) {
        this.ComboBox_Busqueda = ComboBox_Busqueda;
    }


//Para cargar los datos en la JTable_Productos
private void cargarDatosEnTabla(String consultaSQL) {
    DefaultTableModel modelo = new DefaultTableModel();

    try {
        // Ejecutamos la consulta usando tu método de conexión
        ResultSet rs = conexionBD.ejecutarConsulta(consultaSQL, new String[]{});
        ResultSetMetaData metaDatos = rs.getMetaData();
        int numeroColumnas = metaDatos.getColumnCount();

        // Limpiamos el modelo antes de agregar nuevos datos
        modelo.setRowCount(0);

        // Agregar las columnas al modelo
        for (int i = 1; i <= numeroColumnas; i++) {
            modelo.addColumn(metaDatos.getColumnName(i));
        }

        // Procesamos las filas del ResultSet
        while (rs.next()) {
            Object[] fila = new Object[numeroColumnas];

            // Verificamos si la consulta es a la tabla "empleado" y enmascaramos la contraseña si es necesario
            for (int i = 0; i < numeroColumnas; i++) {
                String nombreColumna = metaDatos.getColumnName(i + 1);
                Object valor = rs.getObject(i + 1);

                // Si la consulta es a la tabla "empleado" y la columna es "Contrasena", la enmascaramos
                if (consultaSQL.contains("empleado") && nombreColumna.equals("Contrasena")) {
                    // Asegurarnos de que el valor sea un String antes de enmascarar
                    if (valor instanceof String) {
                        fila[i] = "*".repeat(((String) valor).length()); // Reemplazar con asteriscos
                    } else {
                        fila[i] = ""; // Si no es String, asignamos vacío o nulo
                    }
                } else {
                    // Si no es la columna de contraseña, asignamos el valor original
                    fila[i] = valor;
                }
            }

            modelo.addRow(fila); // Agregar la fila al modelo
        }

        // Asignamos el modelo de datos a la tabla
        Table_Productos.setModel(modelo);

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error al cargar los datos: " + e.getMessage());
    } finally {
        conexionBD.cerrarConexion(); // Cerrar la conexión después de usarla
    }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Button_Actualizar;
    private javax.swing.JButton Button_Busqueda;
    private javax.swing.JButton Button_Eliminar;
    private javax.swing.JButton Button_Insertar;
    private javax.swing.JButton Button_LimpiarB;
    private javax.swing.JButton Button_Volver;
    private javax.swing.JComboBox<String> ComboBox_Busqueda;
    private javax.swing.JLabel Comida;
    private javax.swing.JLabel Label_Actualizar;
    private javax.swing.JLabel Label_Eliminar;
    private javax.swing.JLabel Label_Insertar;
    private javax.swing.JTable Table_Productos;
    public javax.swing.JTextField TextField_Busqueda;
    private javax.swing.JPanel cabecera;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    // End of variables declaration//GEN-END:variables
}

 /*ComboBox_Tablas.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent evt) {
            ComboBox_TablasActionPerformed(evt);
        }
     });*/


/*
     private void ComboBox_TablasActionPerformed(ActionEvent evt) {
          // Obtener la selección del ComboBox
    String seleccion = (String) ComboBox_Tablas.getSelectedItem();

    // Definir la consulta SQL según la selección
    String consultaSQL;
    switch (seleccion) {
        case "Empleados":
            consultaSQL = "SELECT * FROM empleado";
            break;
        case "Productos":
            consultaSQL = "SELECT * FROM producto";
            break;
        case "Clientes":
            consultaSQL = "SELECT * FROM cliente";
            break;
        case "Proveedores":
            consultaSQL = "SELECT * FROM proveedor";
            break;
        case "Tickets":
            consultaSQL = "SELECT * FROM ticket";
            break;
        case "Detalles de Venta":
            consultaSQL = "SELECT * FROM detalleventa";
            break;
        case "Detalles de Compra":
            consultaSQL = "SELECT * FROM detallecompra";
            break;    
        default:
            consultaSQL = "";
            break;
    }

    // Cargar los datos de la tabla en base a la consulta generada
    if (!consultaSQL.isEmpty()) {
        cargarDatosEnTabla(consultaSQL);
    }
            }
       
    */