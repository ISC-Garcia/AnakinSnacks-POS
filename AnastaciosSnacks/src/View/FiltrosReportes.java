
package View;

import java.sql.SQLException;
import Control.GenerarPDF;
import Model.ConexionBaseDatos;
import Model.Empleado;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Connection;
import java.util.Date;
import javax.swing.JComboBox;
import javax.swing.*;
import java.awt.*;
import java.util.Calendar;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class FiltrosReportes extends javax.swing.JPanel {
    Actualizar val=new Actualizar();
    Empleado empleadin;
    Reportes remenu;
    //JComboBox<String>
    private JComboBox <String>vendedor = new JComboBox<>();private JComboBox <String>metoPago=new JComboBox<>();
    private JComboBox <String>producto=new JComboBox<>();public JComboBox <String>cliente=new JComboBox<>();
    private JTextField preciomin=new JTextField();private JTextField preciomax=new JTextField();
    public FiltrosReportes(Empleado empleado, Reportes re) {
        initComponents();
        this.remenu=re;
        this.empleadin=empleado;
        this.setSize(994, 768);
        this.setBackground(new Color(255,255,255));
        // Configurar las fechas predeterminadas
        Calendar today = Calendar.getInstance(); // Obtener la fecha actual
        fecha1.setDate(today.getTime());
        fecha2.setDate(today.getTime());
        llenarComboBoxProductos(producto);llenarComboBoxClientes(cliente);
        llenarComboBoxVendedores(vendedor);
        cliente.setSelectedIndex(0);producto.setSelectedIndex(0);vendedor.setSelectedIndex(0);metoPago.setSelectedIndex(0);
        repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        nombre = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        fecha1 = new com.toedter.calendar.JDateChooser();
        fecha2 = new com.toedter.calendar.JDateChooser();
        cerrar=new JButton();

        preciomini=new JLabel();
        preciomaxi=new JLabel();
        metodoPag=new JLabel();
        empleado=new JLabel();
        nombre=new JLabel();
        produc=new JLabel();        
        
        
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        
        cerrar.setText("Regresar");
        add(cerrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 700, 100, 50));
        
        cerrar.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (empleadin != null) {
                   
                   remenu.fondo.setVisible(true);
                   setVisible(false);
                }
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 26)); // Título principal
        jLabel1.setText("REPORTES DE VENTAS");
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 10, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 20)); // Subtítulo
        jLabel2.setText("FILTRAR POR:");
        add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 50, -1, -1));

        empleado.setFont(new java.awt.Font("Segoe UI", 0, 16));
        empleado.setText("Empleado:");
        add(empleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 120, -1, -1));
        add(vendedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 140, 250, 30));
        

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel3.setText("Desde:");
        add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 165, -1, -1));
        add(fecha1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 200, 170, 30));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel4.setText("Hasta:");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 205, -1, -1));
        add(fecha2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 260, 170, 30));

        produc.setFont(new java.awt.Font("Segoe UI", 0, 16));
        produc.setText("Producto:");
        add(produc, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 280, -1, -1));
        add(producto, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 320, 250, 30));

        metodoPag.setFont(new java.awt.Font("Segoe UI", 0, 16));
        metodoPag.setText("Metodo de Pago:");
        add(metodoPag, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 350, -1, -1));
        add(metoPago, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 380, 250, 30));

        nombre.setFont(new java.awt.Font("Segoe UI", 0, 16));        
        nombre.setText("Cliente:");
        add(nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 420, -1, -1));
        add(cliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 440, 250, 30));

        preciomini.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        preciomini.setText("Precio Minimo:");
        add(preciomini, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 480, -1, -1));
        add(preciomin, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 500, 100, 30));val.configurarprecio(preciomin, true);

        preciomaxi.setFont(new java.awt.Font("Segoe UI", 0, 16));
        preciomaxi.setText("Precio Maximo:");
        add(preciomaxi, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 560, -1, -1));
        add(preciomax, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 560, 100, 30));val.configurarprecio(preciomax, true);
        

        // Botón para generar reporte
        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 16));
        jButton1.setText("Generar reporte");
        add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 650, -1, -1));

        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        
        metoPago.addItem("Todos");metoPago.addItem("Debito");metoPago.addItem("Efectivo");
        add(cliente,new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 420, 250, -1));
        add(preciomin,new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 490, 100, -1));
        add(preciomax,new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 560, 100, -1));
        add(metoPago,new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 350, 100, -1));
        add(vendedor,new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 130, 250, -1));
        add(producto,new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 280, -1, -1));
        add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 610, -1, -1));
        add(fecha1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 170, 170, -1));
        add(fecha2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 210, 170, -1));
        fecha1.getDateEditor().getUiComponent().setFocusable(false);
        fecha2.getDateEditor().getUiComponent().setFocusable(false);
        
       
        revalidate();
        repaint();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
    
        fecha1.getDateEditor().getUiComponent().setFocusable(false);
        fecha2.getDateEditor().getUiComponent().setFocusable(false);


        // Obtener las datos directamente desde los componentes
        Date fecha1 = this.fecha1.getDate();
        Date fecha2 = this.fecha2.getDate();// Obtener los valores de los componentes
        String client = (String) cliente.getSelectedItem();
        String product = (String) producto.getSelectedItem();
        String vendedo= (String) vendedor.getSelectedItem();
        String metodoPago = (String) metoPago.getSelectedItem();
        String precioMinimo = preciomin.getText().trim();
        String precioMaximo = preciomax.getText().trim();
        try {
            if (!precioMinimo.isEmpty()) Double.parseDouble(precioMinimo);
            if (!precioMaximo.isEmpty()) Double.parseDouble(precioMaximo);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Debe ingresar precios válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (fecha1 != null && fecha2 != null) {
    Date fechaActual = new Date(); // Obtener la fecha actual
    if (fecha1.after(fechaActual) || fecha2.after(fechaActual)) {
        JOptionPane.showMessageDialog(
            this,
            "Las fechas no pueden ser mayores a la fecha actual.",
            "Advertencia",
            JOptionPane.WARNING_MESSAGE
        );
    } else if (fecha1.before(fecha2) || fecha1.equals(fecha2)) {
        System.out.println("Generar reporte en un rango de fechas.");
        GenerarPDF pdf = new GenerarPDF(fecha1, fecha2, client, product, precioMinimo, precioMaximo, vendedo, metodoPago);
        pdf.generarPDFVentas();
        cliente.setSelectedIndex(0); producto.setSelectedIndex(0); vendedor.setSelectedIndex(0); metoPago.setSelectedIndex(0);
        preciomin.setText(""); preciomax.setText("");
    } else {
        JOptionPane.showMessageDialog(
            this,
            "La primera fecha debe ser anterior a la fecha final.",
            "Advertencia",
            JOptionPane.WARNING_MESSAGE
        );
    }
} else if (fecha1 != null && fecha2 == null) {
    Date fechaActual = new Date();
    if (fecha1.after(fechaActual)) {
        JOptionPane.showMessageDialog(
            this,
            "La fecha inicial no puede ser mayor a la fecha actual.",
            "Advertencia",
            JOptionPane.WARNING_MESSAGE
        );
    } else {
        System.out.println("Generar reporte con fecha final actual.");
        GenerarPDF pdf = new GenerarPDF(fecha1, fechaActual, client, product, precioMinimo, precioMaximo, vendedo, metodoPago);
        pdf.generarPDFVentas();
         JOptionPane.showMessageDialog(null, "Reporte generado exitosamente");  
        cliente.setSelectedIndex(0); producto.setSelectedIndex(0); vendedor.setSelectedIndex(0); metoPago.setSelectedIndex(0);
        preciomin.setText(""); preciomax.setText("");
    }
} else {
    JOptionPane.showMessageDialog(
        this,
        "Debe ingresar al menos una fecha para generar el reporte.",
        "Error",
        JOptionPane.ERROR_MESSAGE
    );
}
    }
    
    
    private static void llenarComboBoxProductos(JComboBox<String> producto) {
        ConexionBaseDatos conexionBaseDatos = new ConexionBaseDatos();
        Connection conn = null;

        String query = "SELECT nombre FROM producto";
        producto.removeAllItems(); // Limpiar el comboBox
        producto.addItem("Todos");

        try {
            conn = conexionBaseDatos.obtenerConexion();
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(query)) {

                while (rs.next()) {
                    String nombreProducto = rs.getString("nombre");
                    producto.addItem(nombreProducto);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, 
                "Error al cargar datos en el JComboBox (Productos): " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        } finally {
            conexionBaseDatos.cerrarConexion();
        }
    }

    private static void llenarComboBoxVendedores(JComboBox<String> vendedor) {
        ConexionBaseDatos conexionBaseDatos = new ConexionBaseDatos();
        Connection conn = null;

        String query = "SELECT Nombre, ApellidoPaterno, ApellidoMaterno FROM empleado";
        vendedor.removeAllItems(); // Limpiar el comboBox
        vendedor.addItem("Todos");

        try {
            conn = conexionBaseDatos.obtenerConexion();
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(query)) {

                while (rs.next()) {
                    String nombre = rs.getString("Nombre");
                    String apellidoPaterno = rs.getString("ApellidoPaterno");
                    String apellidoMaterno = rs.getString("ApellidoMaterno");
                    String nombreCompleto = nombre + " " + apellidoPaterno + " " + apellidoMaterno;
                    vendedor.addItem(nombreCompleto);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, 
                "Error al cargar datos en el JComboBox (Vendedores): " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        } finally {
            conexionBaseDatos.cerrarConexion();
        }
    }

    private static void llenarComboBoxClientes(JComboBox<String> cliente) {
        ConexionBaseDatos conexionBaseDatos = new ConexionBaseDatos();
        Connection conn = null;

        String query = "SELECT Nombre, ApellidoPaterno, ApellidoMaterno FROM cliente";
        cliente.removeAllItems(); // Limpiar el comboBox
        cliente.addItem("Todos");

        try {
            conn = conexionBaseDatos.obtenerConexion();
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(query)) {

                while (rs.next()) {
                    String nombre = rs.getString("Nombre");
                    String apellidoPaterno = rs.getString("ApellidoPaterno");
                    String apellidoMaterno = rs.getString("ApellidoMaterno");
                    String nombreCompleto = nombre + " " + apellidoPaterno + " " + apellidoMaterno;
                    cliente.addItem(nombreCompleto);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, 
                "Error al cargar datos en el JComboBox (Clientes): " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        } finally {
            conexionBaseDatos.cerrarConexion();
        }
    }



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.toedter.calendar.JDateChooser fecha1;
    private com.toedter.calendar.JDateChooser fecha2;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel nombre;
    private javax.swing.JLabel produc;
    private javax.swing.JLabel empleado;
    private javax.swing.JLabel metodoPag;
    private javax.swing.JLabel preciomaxi;
    private javax.swing.JLabel preciomini;
    private JButton cerrar;
    
    // End of variables declaration//GEN-END:variables
    
}
