package View;

import Control.CrearBotonesPorCategoria;
import Control.CrearBotonesPorCategoria_Empleado;
import Control.ValidarEntradasTextField;
import Model.ConexionBaseDatos;
import Model.Empleado;
import java.awt.Color;
import java.awt.Component;
import java.awt.List;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.BorderFactory;
import javax.swing.DefaultCellEditor;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.sql.PreparedStatement;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.swing.UIManager;
import javax.swing.event.TableModelEvent;



/**
 *
 * @author Tikroo
 */
public class P_Ventas extends javax.swing.JPanel {
    public Empleado empleado;
    private ValidarEntradasTextField validar;
    public V_Principal vp1;
    private P_Ventas_Derecho2 p_derecho2;
    public double totalventas = 0.0;
    //private CrearBotonesPorCategoria_Empleado controladorBotones;
    public void setTotalventas(double totalventas) {
        this.totalventas = totalventas;
    }

    public double getTotalventas() {
        return totalventas;
    }
    public P_Ventas(Empleado empleadin, V_Principal vp) {
        initComponents();
        this.empleado = empleadin;
        this.vp1 = vp;
        configurarComponentes();
        configurarTabla();
        crearBotonesPorCategoria();
        configurarEventosTabla();
        if(empleado != null){
            p_derecho2 = new P_Ventas_Derecho2(this, empleado, vp1);
            panel_contenedor_derecho.add(p_derecho, "Panel 1");
            panel_contenedor_derecho.add(p_derecho2, "Panel 2");
            p_derecho.setVisible(true);
            p_derecho2.setVisible(false);
        }
        Ventas.getColumnModel().getColumn(1).setCellEditor(crearEditorCantidad());
        panel_eliminar_producto.setVisible(false);
        Ventas.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) { // Evita múltiples eventos por un solo cambio
                int selectedRow = Ventas.getSelectedRow();
                panel_eliminar_producto.setVisible(selectedRow != -1); // Muestra el botón si hay una fila seleccionada
            }
        });
        
        // Agregar el contenedor al panel principal
        //setLayout(new BorderLayout());
        //add(panel_contenedor_derecho, BorderLayout.CENTER);
        //panel_contenedor_derecho = new JPanel(new CardLayout());
        
        //pvd2.setVisible(false);
    }

    public void configurarComponentes() {
        validar = new ValidarEntradasTextField();
        p_izquierdo2.setVisible(false);
        p_izquierdo1.setLayout(new java.awt.FlowLayout());
        // Configuración adicional de otros componentes de la interfaz, si los hubiera.
    }
    
    private void crearBotonesPorCategoria() {
        CategoriaProducto p_categoria_producto = new CategoriaProducto();
        CrearBotonesPorCategoria crearBotones = new CrearBotonesPorCategoria(Ventas);
        crearBotones.crearBotones(p_izquierdo1, p_izquierdo2);
    }

    public void configurarTabla() {
        // Asegúrate de que la tabla esté inicializada correctamente
        DefaultTableModel model = new DefaultTableModel(
            new Object[][] {},  
            new String[] { "Producto", "Cantidad", "Precio", "Total", "Fecha de Caducidad" }
        ) {
            boolean[] canEdit = new boolean[] { false, true, false, false, false }; // Ahora la fecha es editable

            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        };

        Ventas.setModel(model);

        // Desactivar la edición de algunas columnas
        Ventas.getColumnModel().getColumn(0).setCellEditor(null);  // "Producto"
        Ventas.getColumnModel().getColumn(2).setCellEditor(null);  // "Precio"
        Ventas.getColumnModel().getColumn(3).setCellEditor(null);  // "Total"

        // Configuración del editor de la columna "Fecha de caducidad"
        Ventas.getColumnModel().getColumn(4).setCellEditor(new DefaultCellEditor(new JTextField())); // Editor de fecha, personalizable
        
        // Desactivar el reordenamiento de columnas
        Ventas.getTableHeader().setReorderingAllowed(false); // Esta línea desactiva el reordenamiento
        
        // Configuración del renderizador de la tabla
        configurarRenderizadorTabla();

        // Configuración del fondo del viewport
        jScrollPane1.getViewport().setBackground(new java.awt.Color(255, 255, 255));
        Ventas.setFillsViewportHeight(true);
    }
    private void actualizarTotal(int row) {
        DefaultTableModel model = (DefaultTableModel) Ventas.getModel();
        // Validar si la fila existe
        if (row < 0 || row >= model.getRowCount()) {
            return; // Salir si la fila es inválida
        }
        // Obtener el valor de la cantidad y el precio
        Object cantidadObj = model.getValueAt(row, 1); // Columna de Cantidad
        Object precioObj = model.getValueAt(row, 2);   // Columna de Precio

        if (cantidadObj != null && precioObj != null) {
            try {
                int cantidad = Integer.parseInt(cantidadObj.toString().trim());
                double precio = Double.parseDouble(precioObj.toString().trim());

                // Calcular el nuevo total (Precio * Cantidad)
                double total = cantidad * precio;

                // Actualizar el valor en la columna de Total
                model.setValueAt(total, row, 3); // Columna 3 es la columna Total

                // Actualizar el total de la venta
                actualizarTotalVenta();
            } catch (NumberFormatException ex) {
                System.err.println("Error al convertir cantidad o precio: " + ex.getMessage());
            }
        }
    }
    private void actualizarTotalVenta() {
        double totalSuma = 0.0;
        DefaultTableModel model = (DefaultTableModel) Ventas.getModel();

        // Iterar sobre las filas de la tabla
        for (int i = 0; i < model.getRowCount(); i++) {
            Object cantidadObj = model.getValueAt(i, 1);
            Object precioObj = model.getValueAt(i, 2);

            // Validar cantidad y asignar 1 si está vacío, es nulo o es 0
            if (cantidadObj == null || cantidadObj.toString().trim().isEmpty() || Integer.parseInt(cantidadObj.toString().trim()) == 0) {
                model.setValueAt(1, i, 1); // Asignar 1 a la cantidad
                cantidadObj = 1; // Actualizar la referencia local para cálculos
            }

            // Verificar precio
            if (precioObj == null || precioObj.toString().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "El precio no puede estar vacío en la fila " + (i + 1),
                        "Error", JOptionPane.ERROR_MESSAGE);
                return; // Detener la ejecución si el precio está vacío
            }

            // Cálculo del total
            try {
                int cantidad = Integer.parseInt(cantidadObj.toString().trim());
                double precio = Double.parseDouble(precioObj.toString().trim());
                totalSuma += cantidad * precio;
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Error al convertir cantidad o precio en la fila " + (i + 1) + ".",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return; // Detener la ejecución en caso de error
            }
        }

        // Si no hubo errores, actualizar el total
        setTotalventas(totalSuma);
        label_total_venta.setText("Total de la venta: $" + totalSuma);
        label_total_venta.repaint();
    }
    
private DefaultCellEditor crearEditorCantidad() {
    return new DefaultCellEditor(new JTextField()) {
        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            JTextField editorComponent = (JTextField) super.getTableCellEditorComponent(table, value, isSelected, row, column);
            // Validaciones personalizadas
            editorComponent.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent evt) {
                    validar.aceptar_delete_backspace(evt);
                    validar.bloquear_pegado(evt);
                    if (row >= 0 && row < table.getRowCount()) {
                        actualizarTotal(row);
                    }
                }

                @Override
                public void keyReleased(KeyEvent evt) {
                    validar.eliminar_ceros_iniciales(evt, editorComponent);
                    // Al liberar una tecla, actualizar el total en la tabla
                    if (row >= 0 && row < table.getRowCount()) {
                        actualizarTotal(row);
                    }
                }

                @Override
                public void keyTyped(KeyEvent evt) {
                    validar.validar_caracteres(evt, "0123456789");
                    validar.cancela_mas_de_un_cero(evt, editorComponent);
                    validar.validar_longitud_maxima(evt, editorComponent, 3);
                    validar.cancela_numero_mayor_max_jtable(evt, editorComponent, 254);
                    if (row >= 0 && row < table.getRowCount()) {
                        actualizarTotal(row);
                    }
                }
            });
            return editorComponent;
        }
    };
}

private void configurarRenderizadorTabla() {
    Ventas.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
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
            if (column == 1 || column == 2 || column == 3) {
                comp.setHorizontalAlignment(SwingConstants.CENTER);
            } else {
                comp.setHorizontalAlignment(SwingConstants.LEFT);
            }
            return comp;
        }
    });

    // Cambiar el color de fondo de los encabezados de las columnas
    JTableHeader tableHeader = Ventas.getTableHeader();
    tableHeader.setBackground(new Color(255, 170, 50));
    tableHeader.setForeground(Color.BLACK);
    Ventas.setOpaque(true);

    // Ajustar el tamaño de las columnas 1, 2 y 3
    Ventas.getColumnModel().getColumn(1).setPreferredWidth(20);
    Ventas.getColumnModel().getColumn(2).setPreferredWidth(20);
    Ventas.getColumnModel().getColumn(3).setPreferredWidth(20);
}

    private void configurarEventosTabla() {
        DefaultTableModel model = (DefaultTableModel) Ventas.getModel();
        model.addTableModelListener(e -> {
            if (model.getRowCount() == 0) {
                return; // Salir si la tabla está vacía
            }
            double totalSuma = 0.0;
            boolean errorEnConversion = false; 
            int columnaEditada = e.getColumn(); // Obtén la columna que se editó
            int filaEditada = e.getFirstRow(); // Obtén la fila que se editó
            if (columnaEditada == 1 || columnaEditada == 2) { // Si se edita "Cantidad" o "Precio"
                actualizarTotal(filaEditada); // Actualiza el total en esa fila
            }
            // Iterar sobre las filas de la tabla
            for (int i = 0; i < model.getRowCount(); i++) {
                Object cantidadObj = model.getValueAt(i, 1);
                Object precioObj = model.getValueAt(i, 2);

                // Validar cantidad y asignar 1 si está vacío, es nulo o es 0
                if (cantidadObj == null || cantidadObj.toString().trim().isEmpty() || Integer.parseInt(cantidadObj.toString().trim()) == 0) {
                    model.setValueAt(1, i, 1); // Asignar 1 a la cantidad
                    cantidadObj = 1; // Actualizar la referencia local para cálculos
                }

                // Verificar precio
                if (precioObj == null || precioObj.toString().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "El precio no puede estar vacío en la fila " + (i + 1),
                            "Error", JOptionPane.ERROR_MESSAGE);
                    errorEnConversion = true;
                    break; // Detener la validación
                }

                // Cálculo del total
                try {
                    int cantidad = Integer.parseInt(cantidadObj.toString().trim());
                    double precio = Double.parseDouble(precioObj.toString().trim());
                    totalSuma += cantidad * precio;
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this,
                            "Error al convertir cantidad o precio en la fila " + (i + 1) + ".",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    errorEnConversion = true;
                    break; // Detener el cálculo en caso de error
                }
            }
            
            // Si no hubo errores, actualizar el total
            if (!errorEnConversion) {
                setTotalventas(totalSuma);
                label_total_venta.setText("Total de la venta: $" + totalSuma);
                label_total_venta.repaint();
            }
        });
    }
    public double calcularTotalPrecios() {
        double total = 0.0;
        DefaultTableModel model = (DefaultTableModel) Ventas.getModel();

        for (int i = 0; i < model.getRowCount(); i++) {
            Object cantidadObj = model.getValueAt(i, 1); // Columna de cantidad
            Object precioObj = model.getValueAt(i, 2);   // Columna de precio

            if (cantidadObj != null && precioObj != null) {
                try {
                    double cantidad = Integer.parseInt(cantidadObj.toString());
                    double precio = Double.parseDouble(precioObj.toString());
                    total += cantidad * precio; // Total acumulado
                } catch (NumberFormatException ex) {
                    System.err.println("Error al convertir cantidad o precio: " + ex.getMessage());
                }
            }
        }
        return total;
    }

    /*public P_Ventas() {
        initComponents();
        CategoriaProducto p_categoria_producto = new CategoriaProducto();
        p_izquierdo.setLayout(new java.awt.FlowLayout());  // Usar FlowLayout para agregar botones
        CrearBotonesPorCategoria_Empleado controlador = new CrearBotonesPorCategoria_Empleado(Ventas);
        controlador.crearBotones(p_izquierdo, p_categoria_producto);  // Crear botones en el panel central
        
        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new Object[]{"Producto", "Cantidad", "Precio", "Total"});
        Ventas.setModel(model);
        
        label_cajero.setText("Cajero: " + empleado.getNombre() + " " + empleado.getApellido_paterno() + " " + empleado.getApellido_materno());
        jButton1.setVisible(true);
    }*/

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel_contenedor_derecho = new javax.swing.JPanel();
        p_derecho = new javax.swing.JPanel();
        p_op_productos1 = new javax.swing.JPanel();
        label_op_productos1 = new javax.swing.JLabel();
        ico_op_ventas1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Ventas = new javax.swing.JTable();
        label_total_venta = new javax.swing.JLabel();
        panel_continuar = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        panel_cancelar_compra = new javax.swing.JPanel();
        label_c_c_logo = new javax.swing.JLabel();
        label_c_c_letras = new javax.swing.JLabel();
        panel_eliminar_producto = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        label_venta = new javax.swing.JLabel();
        p_izquierdo1 = new javax.swing.JPanel();
        p_izquierdo2 = new javax.swing.JPanel();

        setBackground(new java.awt.Color(255, 255, 255));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panel_contenedor_derecho.setBackground(new java.awt.Color(255, 51, 51));
        panel_contenedor_derecho.setPreferredSize(new java.awt.Dimension(599, 700));
        panel_contenedor_derecho.setLayout(new javax.swing.BoxLayout(panel_contenedor_derecho, javax.swing.BoxLayout.LINE_AXIS));

        p_derecho.setBackground(new java.awt.Color(255, 255, 255));
        p_derecho.setPreferredSize(new java.awt.Dimension(599, 700));
        p_derecho.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        p_op_productos1.setBackground(new java.awt.Color(87, 204, 0));
        p_op_productos1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        p_op_productos1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                p_op_productos1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                p_op_productos1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                p_op_productos1MouseExited(evt);
            }
        });
        p_op_productos1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        label_op_productos1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        label_op_productos1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label_op_productos1.setText("Menu de categorias");
        label_op_productos1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        p_op_productos1.add(label_op_productos1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 0, 140, 30));

        ico_op_ventas1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ico_op_ventas1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/menu (1).png"))); // NOI18N
        p_op_productos1.add(ico_op_ventas1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 30, 30));

        p_derecho.add(p_op_productos1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 10, 171, -1));

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));

        Ventas.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Ventas.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        Ventas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {}
            },
            new String [] {

            }
        ));
        Ventas.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        Ventas.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        Ventas.setGridColor(new java.awt.Color(0, 0, 0));
        Ventas.setSelectionBackground(new java.awt.Color(255, 170, 50));
        Ventas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                VentasMouseClicked(evt);
            }
        });
        Ventas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                VentasKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                VentasKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                VentasKeyTyped(evt);
            }
        });
        jScrollPane1.setViewportView(Ventas);

        p_derecho.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 50, 589, 400));

        label_total_venta.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        label_total_venta.setText("Total de la venta: $0");
        p_derecho.add(label_total_venta, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 470, -1, -1));

        panel_continuar.setBackground(new java.awt.Color(93, 193, 0));
        panel_continuar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        panel_continuar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panel_continuarMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                panel_continuarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                panel_continuarMouseExited(evt);
            }
        });
        panel_continuar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("CONTINUAR");
        jLabel1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        panel_continuar.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 1, 146, 52));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/carro.png"))); // NOI18N
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        panel_continuar.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(147, 1, 52, 52));

        p_derecho.add(panel_continuar, new org.netbeans.lib.awtextra.AbsoluteConstraints(374, 550, 200, 54));

        panel_cancelar_compra.setBackground(new java.awt.Color(230, 0, 0));
        panel_cancelar_compra.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        panel_cancelar_compra.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panel_cancelar_compraMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                panel_cancelar_compraMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                panel_cancelar_compraMouseExited(evt);
            }
        });
        panel_cancelar_compra.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        label_c_c_logo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label_c_c_logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/quitar-del-carrito.png"))); // NOI18N
        panel_cancelar_compra.add(label_c_c_logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(147, 1, 52, 52));

        label_c_c_letras.setBackground(new java.awt.Color(255, 255, 255));
        label_c_c_letras.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        label_c_c_letras.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label_c_c_letras.setText("CANCELAR COMPRA");
        panel_cancelar_compra.add(label_c_c_letras, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 150, 52));

        p_derecho.add(panel_cancelar_compra, new org.netbeans.lib.awtextra.AbsoluteConstraints(375, 630, 200, 54));

        panel_eliminar_producto.setBackground(new java.awt.Color(230, 0, 0));
        panel_eliminar_producto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panel_eliminar_productoMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                panel_eliminar_productoMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                panel_eliminar_productoMouseExited(evt);
            }
        });
        panel_eliminar_producto.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("ELIMINAR PRODUCTO");
        panel_eliminar_producto.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 155, 54));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/eliminar_producto.png"))); // NOI18N
        jLabel4.setAlignmentY(0.0F);
        panel_eliminar_producto.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 1, -1, -1));

        p_derecho.add(panel_eliminar_producto, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 550, 208, 54));

        label_venta.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        label_venta.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label_venta.setText("Venta a invitados");
        p_derecho.add(label_venta, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 10, -1, -1));

        panel_contenedor_derecho.add(p_derecho);

        add(panel_contenedor_derecho, new org.netbeans.lib.awtextra.AbsoluteConstraints(599, 0, 599, 700));

        p_izquierdo1.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout p_izquierdo1Layout = new javax.swing.GroupLayout(p_izquierdo1);
        p_izquierdo1.setLayout(p_izquierdo1Layout);
        p_izquierdo1Layout.setHorizontalGroup(
            p_izquierdo1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 599, Short.MAX_VALUE)
        );
        p_izquierdo1Layout.setVerticalGroup(
            p_izquierdo1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 700, Short.MAX_VALUE)
        );

        add(p_izquierdo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 599, 700));

        p_izquierdo2.setBackground(new java.awt.Color(255, 255, 255));
        p_izquierdo2.setPreferredSize(new java.awt.Dimension(599, 700));

        javax.swing.GroupLayout p_izquierdo2Layout = new javax.swing.GroupLayout(p_izquierdo2);
        p_izquierdo2.setLayout(p_izquierdo2Layout);
        p_izquierdo2Layout.setHorizontalGroup(
            p_izquierdo2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 599, Short.MAX_VALUE)
        );
        p_izquierdo2Layout.setVerticalGroup(
            p_izquierdo2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 700, Short.MAX_VALUE)
        );

        add(p_izquierdo2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));
    }// </editor-fold>//GEN-END:initComponents

    private void p_op_productos1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_op_productos1MouseClicked
        
        p_izquierdo2.removeAll();
        p_izquierdo2.revalidate();
        p_izquierdo2.repaint();
        p_izquierdo2.setVisible(false);
        p_izquierdo1.revalidate();
        p_izquierdo1.repaint();
        p_izquierdo1.setVisible(true);
        
    }//GEN-LAST:event_p_op_productos1MouseClicked

    private void p_op_productos1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_op_productos1MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_p_op_productos1MouseEntered

    private void p_op_productos1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_op_productos1MouseExited
        // TODO add  your handling code here:
    }//GEN-LAST:event_p_op_productos1MouseExited

    private void VentasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_VentasKeyPressed
        validar.aceptar_delete_backspace(evt); 
        validar.bloquear_pegado(evt);
    }//GEN-LAST:event_VentasKeyPressed

    private void VentasKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_VentasKeyReleased
        JTextField editorComponent = (JTextField) Ventas.getEditorComponent();
        validar.eliminar_ceros_iniciales(evt, editorComponent);
    }//GEN-LAST:event_VentasKeyReleased

    private void VentasKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_VentasKeyTyped
        JTextField editorComponent = (JTextField) Ventas.getEditorComponent();
    
        // Validar que solo se ingresen números
        validar.validar_caracteres(evt, "0123456789");

        // Las demás validaciones
        validar.cancela_mas_de_un_cero(evt, editorComponent);
        validar.validar_longitud_maxima(evt, editorComponent, 3);
        validar.cancela_numero_mayor_max_jtable(evt, editorComponent, 254);
        
    }//GEN-LAST:event_VentasKeyTyped

    private void VentasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_VentasMouseClicked
        // Detectar doble clic en la celda
        if (evt.getClickCount() == 2) {
            // Abrir el editor de la celda
            int row = Ventas.getSelectedRow();
            int column = Ventas.getSelectedColumn();

            // Comprobar si la celda es editable
            if (Ventas.isCellEditable(row, column)) {
                // Iniciar el editor de la celda (esto es equivalente al doble clic)
                Ventas.editCellAt(row, column);

                // Obtener el componente editor (que es un JTextField en este caso)
                JTextField editorComponent = (JTextField) Ventas.getEditorComponent();

                // Aplicar las validaciones cuando el editor de la celda esté activo
                editorComponent.addKeyListener(new KeyAdapter() {
                    @Override
                    public void keyPressed(KeyEvent evt) {                                  
                        validar.aceptar_delete_backspace(evt); 
                        validar.bloquear_pegado(evt);
                    }                                 
                    @Override
                    public void keyReleased(KeyEvent evt) {                                   
                        // Aquí también puedes validar según lo que necesites
                        validar.eliminar_ceros_iniciales(evt, editorComponent);
                    }                                  
                    @Override
                    public void keyTyped(KeyEvent evt) {                                
                        // Validar que solo se ingresen números
                        validar.validar_caracteres(evt, "0123456789");

                        // Prevenir múltiples ceros al principio
                        validar.cancela_mas_de_un_cero(evt, editorComponent);

                        // Validar longitud máxima
                        validar.validar_longitud_maxima(evt, editorComponent, 3);

                        // Validar que el valor no exceda el máximo permitido en la tabla
                        validar.cancela_numero_mayor_max_jtable(evt, editorComponent, 254);
                    }   
                });
            }          
        }
    }//GEN-LAST:event_VentasMouseClicked

    private void panel_continuarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_continuarMouseClicked
        DefaultTableModel model = (DefaultTableModel) Ventas.getModel();
    if (Ventas.isEditing()) {
        Ventas.getCellEditor().stopCellEditing();
    }

    if (model.getRowCount() == 0) {
        // Si no hay productos en la tabla, no se puede continuar
        JOptionPane.showMessageDialog(this, "No hay productos en la tabla. No se puede continuar.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Si la tabla tiene productos, verificar stock y fecha de caducidad
    boolean todoCorrecto = true;

    // Crear instancia de la clase de conexión
    ConexionBaseDatos conexionBD = new ConexionBaseDatos();

    for (int i = 0; i < model.getRowCount(); i++) {
        // Extraer valores de la tabla
        String nombreProducto = (model.getValueAt(i, 0) != null) ? model.getValueAt(i, 0).toString().trim() : "";
        String cantidadStr = (model.getValueAt(i, 1) != null) ? model.getValueAt(i, 1).toString().trim() : "";
        String fechaCaducidadTabla = (model.getValueAt(i, 4) != null) ? model.getValueAt(i, 4).toString().trim() : "";

        // Validar que los campos necesarios no estén vacíos
        if (nombreProducto.isEmpty() || cantidadStr.isEmpty() || fechaCaducidadTabla.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, complete todos los campos de la fila " + (i + 1) + ".", 
                "Error", JOptionPane.ERROR_MESSAGE);
            todoCorrecto = false;
            break; // Detener el bucle
        }

        try {
            // Convertir cantidad a entero
            int cantidad = Integer.parseInt(cantidadStr);

            // Convertir fecha de caducidad de String a LocalDate usando el formato "dd/MM/yyyy"
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fechaCaducidadDate = LocalDate.parse(fechaCaducidadTabla, formatter);

            // Verificar que la fecha de caducidad no esté en el pasado
            LocalDate fechaActual = LocalDate.now();
            if (fechaCaducidadDate.isBefore(fechaActual)) {
                JOptionPane.showMessageDialog(this, 
                    "La fecha de caducidad ya ha pasado para el producto: " + nombreProducto, 
                    "Error", JOptionPane.ERROR_MESSAGE);
                todoCorrecto = false;
                break; // Salir del bucle
            }

            // Convertir LocalDate a java.sql.Date para usarla en la consulta
            java.sql.Date fechaSQL = java.sql.Date.valueOf(fechaCaducidadDate);

            // Consulta SQL para obtener stock y validar con nombre y fecha de caducidad
            String consultaSQL = "SELECT Stock FROM Producto WHERE nombre = ? AND FechaCaducidad = ?";

            try (PreparedStatement ps = conexionBD.conectar().prepareStatement(consultaSQL)) {
                ps.setString(1, nombreProducto); // Nombre del producto
                ps.setDate(2, fechaSQL); // Fecha de caducidad en formato java.sql.Date

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        int stock = rs.getInt("Stock");

                        // Verificar si el stock es suficiente
                        if (cantidad > stock) {
                            JOptionPane.showMessageDialog(this, 
                                "No hay suficiente stock para el producto: " + nombreProducto, 
                                "Error", JOptionPane.ERROR_MESSAGE);
                            todoCorrecto = false;
                            break; // Salir del bucle
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, 
                            "Producto no encontrado o con fecha de caducidad incorrecta: " + nombreProducto, 
                            "Error", JOptionPane.ERROR_MESSAGE);
                        todoCorrecto = false;
                        break; // Salir del bucle
                    }
                }
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "La cantidad ingresada no es válida en la fila " + (i + 1) + ". Asegúrese de ingresar un número.", 
                "Error", JOptionPane.ERROR_MESSAGE);
            todoCorrecto = false;
            break; // Salir del bucle
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, 
                "La fecha ingresada no tiene un formato válido (dd/MM/yyyy) en la fila " + (i + 1) + ".", 
                "Error", JOptionPane.ERROR_MESSAGE);
            todoCorrecto = false;
            break; // Salir del bucle
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Error al verificar stock o fecha de caducidad: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
            todoCorrecto = false;
            break; // Salir del bucle
        }
    }

    // Si todo está correcto, continuar con la acción
    if (todoCorrecto) {
        setTotalventas(calcularTotalPrecios());
        p_derecho.setVisible(false);   // Oculta el panel inicial
        p_derecho2.setVisible(true);   // Muestra el segundo panel
        p_derecho2.setSize(599, 700);
        p_derecho2.setLocation(599, 0);
        panel_contenedor_derecho.revalidate();
        panel_contenedor_derecho.repaint();
    }
    }//GEN-LAST:event_panel_continuarMouseClicked

    private void panel_cancelar_compraMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_cancelar_compraMouseClicked
        // Cambiar los textos de las opciones del JOptionPane a español
        UIManager.put("OptionPane.yesButtonText", "Sí");
        UIManager.put("OptionPane.noButtonText", "No");

        // Mostrar un cuadro de confirmación con las opciones en español
        int opcion = JOptionPane.showConfirmDialog(this, "¿Estás seguro de que deseas cancelar?",
            "Confirmación", JOptionPane.YES_NO_OPTION);

        // Si el usuario selecciona "Sí"
        if (opcion == JOptionPane.YES_OPTION) {
            this.setVisible(false); // Desactiva la ventana actual si lo deseas
            vp1.abrir_ventas(); // Llamar al método que abre el panel de ventas
            vp1.repaint(); // Repintar la ventana principal para reflejar los cambios
        }
        // Si el usuario selecciona "No", no hace nada
    }//GEN-LAST:event_panel_cancelar_compraMouseClicked

    private void panel_eliminar_productoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_eliminar_productoMouseClicked
        int selectedRow = Ventas.getSelectedRow(); // Obtiene la fila seleccionada
        if (selectedRow != -1) { // Verifica que haya una fila seleccionada
            DefaultTableModel model = (DefaultTableModel) Ventas.getModel();
            model.removeRow(selectedRow); // Elimina la fila seleccionada
            panel_eliminar_producto.setVisible(false); // Oculta el botón después de eliminar
        }
    }//GEN-LAST:event_panel_eliminar_productoMouseClicked

    private void panel_eliminar_productoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_eliminar_productoMouseEntered
        panel_eliminar_producto.setBackground(new Color(255,0,0));
    }//GEN-LAST:event_panel_eliminar_productoMouseEntered

    private void panel_eliminar_productoMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_eliminar_productoMouseExited
        panel_eliminar_producto.setBackground(new Color(230,0,0));
    }//GEN-LAST:event_panel_eliminar_productoMouseExited

    private void panel_continuarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_continuarMouseEntered
        panel_continuar.setBackground(new Color(68,237,0));
    }//GEN-LAST:event_panel_continuarMouseEntered

    private void panel_continuarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_continuarMouseExited
        panel_continuar.setBackground(new Color(93,193,0));
    }//GEN-LAST:event_panel_continuarMouseExited

    private void panel_cancelar_compraMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_cancelar_compraMouseEntered
        panel_cancelar_compra.setBackground(new Color(255,0,0));
    }//GEN-LAST:event_panel_cancelar_compraMouseEntered

    private void panel_cancelar_compraMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_cancelar_compraMouseExited
        panel_cancelar_compra.setBackground(new Color(230,0,0));
    }//GEN-LAST:event_panel_cancelar_compraMouseExited
    


    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JTable Ventas;
    private javax.swing.JLabel ico_op_ventas1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    public javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel label_c_c_letras;
    private javax.swing.JLabel label_c_c_logo;
    private javax.swing.JLabel label_op_productos1;
    private javax.swing.JLabel label_total_venta;
    private javax.swing.JLabel label_venta;
    public javax.swing.JPanel p_derecho;
    public javax.swing.JPanel p_izquierdo1;
    public javax.swing.JPanel p_izquierdo2;
    private javax.swing.JPanel p_op_productos1;
    private javax.swing.JPanel panel_cancelar_compra;
    public javax.swing.JPanel panel_contenedor_derecho;
    private javax.swing.JPanel panel_continuar;
    private javax.swing.JPanel panel_eliminar_producto;
    // End of variables declaration//GEN-END:variables
    
}
