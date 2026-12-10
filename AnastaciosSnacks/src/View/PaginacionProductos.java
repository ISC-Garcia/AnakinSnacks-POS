package View;

import Model.ConexionBaseDatos;
import Model.Empleado;
import javax.swing.*;
import java.awt.*;
import static java.awt.Font.BOLD;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class PaginacionProductos extends JFrame {
    private Empleado h;
    private ConexionBaseDatos conexionBD = new ConexionBaseDatos();
    private int currentPage = 1;
    private int rowsPerPage = 5;
    private List<Object[]> data = new ArrayList<>();
    
     public PaginacionProductos(Empleado m) {
         this.h=m;
         // Guarda la referencia a la ventana principal
        initComponents();  // Inicializa los componentes (puedes reutilizar tu código aquí)
        
        regresar.setBounds(1250,685, 60, 50);
        
        add(regresar);
        cabecera.setLayout(null);
        cabecera.setLayout(new BorderLayout());  // Usar un layout para el JFrame
        cabecera.setSize(1110, 90);
        contenedor.setLayout(new BorderLayout());  // Usar un layout para el JFrame
        contenedor.setSize(1040, 510);
        datos.setBackground(Color.WHITE);
        paginas.setBackground(new Color(255,102,0));
        jLabel1.setLayout(null);
        jLabel1.setLayout(new BorderLayout());  // Usar un layout para el JFrame
        jLabel1.setSize(1020, 768);
        paginas.setLayout(null);
        paginas.setLayout(new BorderLayout());  // Usar un layout para el JFrame
        paginas.setSize(1100, 100);
        datos.setBounds(0, 0, 1366, 768);
        /*JButton regresar=new JButton("");
        regresar.setLayout(new BorderLayout());
        regresar.setBounds(500, 750, 100, 50);
        
        add(regresar);*/
        
        contenedor.repaint();
        add(cabecera, BorderLayout.CENTER); 
        
        add(jLabel1, BorderLayout.CENTER); 
        add(paginas, BorderLayout.CENTER); 
        add(contenedor, BorderLayout.CENTER);// Usar un layout para el JFrame
        add(datos, BorderLayout.CENTER); 
        
        contenedor.setBackground(new Color(255,255,255));
        
         // Agregar el panel 'datos' al JFrame
        datos.repaint();
       
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         setVisible(true); 
         cargarDatos(currentPage);
         MainAnastaciosSnacks.noCerrar(this);
    }
    
    public PaginacionProductos() {
        initComponents(); 
        
        regresar.setBounds(1250,685, 60, 50);
        add(regresar);
        cabecera.setLayout(null);
        cabecera.setLayout(new BorderLayout());  // Usar un layout para el JFrame
        cabecera.setSize(1110, 90);
        contenedor.setLayout(new BorderLayout());  // Usar un layout para el JFrame
        contenedor.setSize(1040, 510);
        datos.setBackground(Color.WHITE);
        paginas.setBackground(new Color(255,102,0));
        jLabel1.setLayout(null);
        jLabel1.setLayout(new BorderLayout());  // Usar un layout para el JFrame
        jLabel1.setSize(1020, 768);
        paginas.setLayout(null);
        paginas.setLayout(new BorderLayout());  // Usar un layout para el JFrame
        paginas.setSize(1100, 100);
        datos.setBounds(0, 0, 1366, 768);
        /*JButton regresar=new JButton("");
        regresar.setLayout(new BorderLayout());
        regresar.setBounds(500, 750, 100, 50);
        
        add(regresar);*/
        
        contenedor.repaint();
        add(cabecera, BorderLayout.CENTER); 
        add(jLabel1, BorderLayout.CENTER); 
        add(paginas, BorderLayout.CENTER); 
        add(contenedor, BorderLayout.CENTER);// Usar un layout para el JFrame
        add(datos, BorderLayout.CENTER); 
        
        contenedor.setBackground(new Color(255,255,255));
        
         // Agregar el panel 'datos' al JFrame
        datos.repaint();
       
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         setVisible(true); 
         cargarDatos(currentPage);
         MainAnastaciosSnacks.noCerrar(this);
    }
    
    public void salir(){
    
    }
    
    

    public void cargarDatos(int pagina) {
        int totalPaginas;
        try (var conn = Paginacion.abrir(conexionBD)) {
            conn.setTransactionIsolation(java.sql.Connection.TRANSACTION_REPEATABLE_READ);
            conn.setAutoCommit(false);
            totalPaginas = Paginacion.totalPaginas(conn, "producto", rowsPerPage);
            int nuevaPagina = Paginacion.limitar(pagina, totalPaginas);
            var registros = obtenerDatos(conn, (nuevaPagina - 1) * rowsPerPage, rowsPerPage);
            conn.commit();
            currentPage = nuevaPagina;
            data = registros;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No se pudo cargar la página.");
            System.err.println(ex.getMessage());
            return;
        }
    contenedor.removeAll();
    contenedor.setBackground(Color.WHITE); // Asegura el fondo blanco
    contenedor.setLayout(new BoxLayout(contenedor, BoxLayout.Y_AXIS));
    // Mostrar filas
    for (Object[] registro : data) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 8)); // Margen horizontal = 5, vertical = 5
    
       for (int i = 0; i < registro.length; i++) {
            JLabel label = new JLabel(registro[i] != null ? registro[i].toString() : "NULL");

       if ((i - 1) % 7 == 0 && i >= 1) {
        label.setPreferredSize(new Dimension(180, 30)); // Más ancho
        label.setFont(new Font("Arial", Font.BOLD, 15));
        label.setOpaque(false);// Cambiar estilo de letra
    }
    // Condición para los índices 6, 13, 20, ...
    else if ((i - 5) % 5 == 0 && i >= 5) {
        label.setPreferredSize(new Dimension(110, 30)); // Un ancho diferente si lo deseas
        label.setFont(new Font("Arial", Font.BOLD, 15));
        label.setOpaque(false);// Otro estilo de letra si lo deseas
    }
    else if (i % 7 == 0) {
        label.setPreferredSize(new Dimension(40, 30)); // Un ancho diferente si lo deseas
        label.setFont(new Font("Arial", Font.BOLD, 15));
        label.setOpaque(false);// Otro estilo de letra si lo deseas
    }
    else {
        label.setPreferredSize(new Dimension(95, 30)); // Tamaño estándar
        label.setFont(new Font("Arial", Font.PLAIN, 15));
        label.setOpaque(false);
    }
            label.setHorizontalAlignment(SwingConstants.LEFT);
            label.setOpaque(false);
            row.add(label);
        }
         
        // Botón de Actualizar
        JButton updateButton = new JButton("Actualizar");
        updateButton.setPreferredSize(new Dimension(102, 30));updateButton.setBackground(new Color(255,102,0)); 
        updateButton.setFont(new Font("Arial",BOLD,14));
        int idProducto = (int) registro[0];
        updateButton.addActionListener(e ->  {this.setEnabled(false); 
        new Actualizar(idProducto, this); });
        row.add(updateButton);
        // Botón de Eliminar
        JButton deleteButton = new JButton("Eliminar");
        deleteButton.setPreferredSize(new Dimension(90, 30));deleteButton.setBackground(new Color(255,102,0));
        deleteButton.setFont(new Font("Arial",BOLD,14));
        deleteButton.addActionListener(e ->{int opcion = JOptionPane.showConfirmDialog(
        null,"¿Esta seguro de borrar el producto?", "Advertencia",JOptionPane.YES_NO_OPTION );

        if (opcion == JOptionPane.YES_OPTION) {
            eliminarProducto(idProducto);

            
        } else if (opcion == JOptionPane.NO_OPTION) {
           JOptionPane.showMessageDialog(null, "Acción cancelada.");
        }
        });
        
        row.add(deleteButton);
        
        contenedor.setBackground(new Color(255,255,255));
        contenedor.repaint();
        contenedor.add(row); // Añade la fila al contenedor principal
    }

    if (data.isEmpty()) {
        contenedor.add(new JLabel("No hay registros."));
    }
    contenedor.revalidate();
    contenedor.repaint();

    // Actualizar paginación
    Paginacion.mostrarNavegacion(paginas, regresar, currentPage, totalPaginas, this::cargarDatos);
}

    private List<Object[]> obtenerDatos(java.sql.Connection conn, int offset, int limit) throws SQLException {
        List<Object[]> registros = new ArrayList<>();
        String query = "SELECT IdProducto, Nombre, PrecioEmpleado, PrecioInvitado, Stock, FechaCaducidad, Categoria FROM producto ORDER BY IdProducto LIMIT ? OFFSET ?";
        try (var ps = conn.prepareStatement(query)) {
            ps.setInt(1, limit);
            ps.setInt(2, offset);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                registros.add(new Object[]{
                        rs.getInt("IdProducto"),
                        rs.getString("Nombre"),
                        rs.getDouble("PrecioEmpleado"),
                        rs.getDouble("PrecioInvitado"),
                        rs.getInt("Stock"),
                        
                        rs.getDate("FechaCaducidad"),
                        rs.getString("Categoria")
                });
            }
            }
        }
        
        
        return registros;
    }

    private void eliminarProducto(int id) {
        String sql = "DELETE FROM producto WHERE IdProducto = ?";
        int eliminados;
        try (var conn = Paginacion.abrir(conexionBD);
             var ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            eliminados = ps.executeUpdate();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No se pudo eliminar el registro.");
            System.err.println(ex.getMessage());
            return;
        }
        JOptionPane.showMessageDialog(this, eliminados == 1 ? "Registro eliminado." : "El registro ya no existe.");
        cargarDatos(currentPage);
    }

    public void recargarPaginaActual() {
        cargarDatos(currentPage);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        datos = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        paginas = new javax.swing.JPanel();
        regresar = new javax.swing.JButton();
        cabecera = new javax.swing.JPanel();
        ID = new javax.swing.JLabel();
        PrecioEmpleado = new javax.swing.JLabel();
        Nombre = new javax.swing.JLabel();
        PrecioInvitado = new javax.swing.JLabel();
        Stock = new javax.swing.JLabel();
        FechaCaducidad = new javax.swing.JLabel();
        Categoria = new javax.swing.JLabel();
        contenedor = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1366, 782));
        setMinimumSize(new java.awt.Dimension(1366, 762));
        setUndecorated(true);
        setPreferredSize(new java.awt.Dimension(1366, 768));

        datos.setBackground(new java.awt.Color(255, 255, 255));
        datos.setMinimumSize(new java.awt.Dimension(1366, 782));
        datos.setOpaque(false);
        datos.setPreferredSize(new java.awt.Dimension(1366, 782));
        datos.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/FondoCompleto.jpg"))); // NOI18N
        datos.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-5, 0, -1, 780));

        paginas.setBackground(new java.awt.Color(255, 102, 0));
        paginas.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        regresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Volver.png"))); // NOI18N
        regresar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                regresarMouseClicked(evt);
            }
        });
        regresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                regresarActionPerformed(evt);
            }
        });
        paginas.add(regresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 10, 60, 50));

        datos.add(paginas, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 680, 1100, 90));

        cabecera.setBackground(new java.awt.Color(255, 102, 0));
        cabecera.setForeground(new java.awt.Color(255, 153, 0));
        cabecera.setPreferredSize(new java.awt.Dimension(1100, 90));
        cabecera.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ID.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        ID.setText("ID");
        cabecera.add(ID, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, -1, -1));

        PrecioEmpleado.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        PrecioEmpleado.setText("Precio Empleado");
        cabecera.add(PrecioEmpleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 60, -1, 20));

        Nombre.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Nombre.setText("Nombre");
        cabecera.add(Nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 60, -1, -1));

        PrecioInvitado.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        PrecioInvitado.setText("Precio Invitado");
        cabecera.add(PrecioInvitado, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 60, -1, -1));

        Stock.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Stock.setText("Stock");
        cabecera.add(Stock, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 60, 50, -1));

        FechaCaducidad.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        FechaCaducidad.setText("Caducidad");
        cabecera.add(FechaCaducidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 60, -1, -1));

        Categoria.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Categoria.setText("Categoria");
        cabecera.add(Categoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 60, -1, -1));

        datos.add(cabecera, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 0, 1100, 90));

        contenedor.setBackground(new java.awt.Color(255, 255, 255));
        contenedor.setForeground(new java.awt.Color(255, 255, 255));
        contenedor.setOpaque(false);
        contenedor.setPreferredSize(new java.awt.Dimension(1070, 510));
        contenedor.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        datos.add(contenedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 120, 1070, 510));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(datos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(datos, javax.swing.GroupLayout.PREFERRED_SIZE, 766, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void regresarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_regresarMouseClicked
        if (h != null) {
            ABCProductos n= new ABCProductos(h); 
            n.setVisible(true);
            this.setVisible(false);
        }
    }//GEN-LAST:event_regresarMouseClicked

    private void regresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_regresarActionPerformed
    
       
    }//GEN-LAST:event_regresarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Categoria;
    private javax.swing.JLabel FechaCaducidad;
    private javax.swing.JLabel ID;
    private javax.swing.JLabel Nombre;
    private javax.swing.JLabel PrecioEmpleado;
    private javax.swing.JLabel PrecioInvitado;
    private javax.swing.JLabel Stock;
    private javax.swing.JPanel cabecera;
    private javax.swing.JPanel contenedor;
    private javax.swing.JPanel datos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel paginas;
    private javax.swing.JButton regresar;
    // End of variables declaration//GEN-END:variables
}

/*
// Inicializar el panel de la tabla
        jLabel2.setText(""); jLabel3.setText(""); jLabel4.setText(""); jLabel5.setText(""); jLabel6.setText(""); jLabel7.setText("");
         jLabel8.setText(""); jLabel9.setText(""); jLabel10.setText(""); jLabel11.setText(""); jLabel12.setText(""); jLabel13.setText("");
          jLabel14.setText(""); jLabel15.setText(""); jLabel16.setText(""); jLabel17.setText(""); jLabel18.setText(""); jLabel19.setText("");
           jLabel20.setText(""); jLabel21.setText(""); jLabel22.setText(""); jLabel23.setText(""); jLabel24.setText(""); jLabel25.setText("");
            jLabel26.setText(""); jLabel27.setText(""); jLabel28.setText(""); jLabel29.setText("");
        datos.add(jLabel2);datos.add(jLabel3);datos.add(jLabel4);datos.add(jLabel5);datos.add(jLabel6);
        datos.add(jLabel7);datos.add(jLabel8);datos.add(jLabel9);datos.add(jLabel10);datos.add(jLabel11);datos.add(jLabel12);
        datos.add(jLabel13);datos.add(jLabel14);datos.add(jLabel15);datos.add(jLabel16);datos.add(jLabel17);datos.add(jLabel18);datos.add(jLabel19);
        datos.add(jLabel20);datos.add(jLabel21);datos.add(jLabel22);datos.add(jLabel23);datos.add(jLabel24);datos.add(jLabel25);
        datos.add(jLabel26);datos.add(jLabel27);datos.add(jLabel28);datos.add(jLabel29);
       
        

*/