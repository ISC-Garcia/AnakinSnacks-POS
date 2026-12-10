
package View;

import Model.ConexionBaseDatos;
import Model.Empleado;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import static java.awt.Font.BOLD;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PaginacionClientes extends JFrame {
    private Empleado b;
    private ConexionBaseDatos conexionBD = new ConexionBaseDatos();
    private int currentPage = 1;
    private int rowsPerPage = 5;
    private List<Object[]> data = new ArrayList<>();
    
     public PaginacionClientes(Empleado g) {
        initComponents();  // Inicializa los componentes (puedes reutilizar tu código aquí)
        
        this.b = g;  // Guarda la referencia a la ventana principal
        regresar.setBounds(1250,685, 60, 50);
        add(regresar);
        cabecera.setLayout(new BorderLayout());  // Usar un layout para el JFrame
        cabecera.setSize(1110, 90);
        contenedor.setLayout(new BorderLayout());  // Usar un layout para el JFrame
        contenedor.setSize(1040, 510);
        paginas.setBackground(new Color(255,102,0));
        jLabel1.setLayout(new BorderLayout());  // Usar un layout para el JFrame
        jLabel1.setSize(1020, 780);
        paginas.setLayout(new BorderLayout());  // Usar un layout para el JFrame
        paginas.setSize(1100, 100);
        contenedor.setBackground(new Color(255,255,255));
        datos.setBounds(0, 0, 1366, 782);
        add(datos, BorderLayout.CENTER);
        add(cabecera, BorderLayout.CENTER); 
        add(jLabel1, BorderLayout.CENTER); 
        add(paginas, BorderLayout.CENTER); 
        add(contenedor, BorderLayout.CENTER);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         cargarDatos(currentPage);
         datos.repaint();
         contenedor.repaint();
         setVisible(true);
         MainAnastaciosSnacks.noCerrar(this);
    }
    
    public PaginacionClientes() {
        initComponents(); 
        
        regresar.setBounds(1250,685, 60, 50);
        add(regresar);
        cabecera.setLayout(new BorderLayout());  // Usar un layout para el JFrame
        cabecera.setSize(1110, 90);
        datos.setLayout(new BorderLayout());  // Usar un layout para el JFrame
        datos.setSize(1040, 510);
        paginas.setBackground(new Color(255,102,0));
        jLabel1.setLayout(new BorderLayout());  // Usar un layout para el JFrame
        jLabel1.setSize(1020, 780);
        paginas.setLayout(new BorderLayout());  // Usar un layout para el JFrame
        paginas.setSize(1100, 100);
        add(datos, BorderLayout.CENTER);
        add(cabecera, BorderLayout.CENTER); 
        add(jLabel1, BorderLayout.CENTER); 
        add(paginas, BorderLayout.CENTER); 
        add(contenedor,BorderLayout.CENTER);
        datos.setBackground(new Color(255,255,255));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         cargarDatos(currentPage);
         contenedor.repaint();
         datos.repaint();
         setVisible(true); 
         MainAnastaciosSnacks.noCerrar(this);
    }
    
    
    public void cargarDatos(int pagina) {
        int totalPaginas;
        try (var conn = Paginacion.abrir(conexionBD)) {
            conn.setTransactionIsolation(java.sql.Connection.TRANSACTION_REPEATABLE_READ);
            conn.setAutoCommit(false);
            totalPaginas = Paginacion.totalPaginas(conn, "cliente", rowsPerPage);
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
    contenedor.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5)); 
    // Mostrar filas
    for (Object[] registro : data) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 30)); // Margen horizontal = 5, vertical = 5
    
       for (int i = 0; i < registro.length; i++) {
       JLabel label = new JLabel(registro[i] != null ? registro[i].toString() : "NULL");
       
       if((i%2!=0)&& i >=1 ){
       label.setPreferredSize(new Dimension(155, 30)); // Tamaño estándar
        label.setFont(new Font("Arial", Font.BOLD, 15));
        label.setOpaque(false);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setOpaque(false);
        row.add(label);       }
       
       else if(((i+1)%2!=0)&& i >=2 ){
       label.setPreferredSize(new Dimension(135, 30)); // Tamaño estándar
        label.setFont(new Font("Arial", Font.BOLD, 15));
        label.setOpaque(false);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setOpaque(false);
        row.add(label);       }
       else{
        label.setPreferredSize(new Dimension(20, 30)); // Tamaño estándar
        label.setFont(new Font("Arial", Font.PLAIN, 15));
        label.setOpaque(false);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setOpaque(false);
        row.add(label);
        }
       }
        JButton updateButton = new JButton("Actualizar");
        updateButton.setPreferredSize(new Dimension(102, 30));updateButton.setBackground(new Color(255,102,0)); 
        updateButton.setFont(new Font("Arial",BOLD,14));
        int idCliente = (int) registro[0];
        updateButton.addActionListener(e ->  {this.setEnabled(false); 
        new Actualizar(idCliente,this); });
        row.add(updateButton);
        JButton deleteButton = new JButton("Eliminar");
        deleteButton.setPreferredSize(new Dimension(90, 30));deleteButton.setBackground(new Color(255,102,0));
        deleteButton.setFont(new Font("Arial",BOLD,14));
        deleteButton.addActionListener(e ->{int opcion = JOptionPane.showConfirmDialog(
        null,"¿Esta seguro de borrar el producto?", "Advertencia",JOptionPane.YES_NO_OPTION );
        if (opcion == JOptionPane.YES_OPTION) {
            eliminarProducto(idCliente);

        } else if (opcion == JOptionPane.NO_OPTION) {
           JOptionPane.showMessageDialog(null, "Acción cancelada.");
        }
        });
        row.add(deleteButton);
        contenedor.add(row); // Añade la fila al contenedor principal 
        contenedor.revalidate();
        contenedor.repaint();
    }
    if (data.isEmpty()) {
        contenedor.add(new JLabel("No hay registros."));
        contenedor.revalidate();
        contenedor.repaint();
    }
    Paginacion.mostrarNavegacion(paginas, regresar, currentPage, totalPaginas, this::cargarDatos);
}

    private List<Object[]> obtenerDatos(java.sql.Connection conn, int offset, int limit) throws SQLException {
        List<Object[]> registros = new ArrayList<>();
        String query = "SELECT IdCliente, Nombre, ApellidoPaterno, ApellidoMaterno, NumeroTelefono, Correo FROM cliente ORDER BY IdCliente LIMIT ? OFFSET ?";
        try (var ps = conn.prepareStatement(query)) {
            ps.setInt(1, limit);
            ps.setInt(2, offset);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                registros.add(new Object[]{
                        rs.getInt("IdCliente"),
                        rs.getString("Nombre"),
                        rs.getString("ApellidoPaterno"),
                        rs.getString("ApellidoMaterno"),
                        rs.getString("NumeroTelefono"),
                        rs.getString("Correo")
                });
            }
            }
        }
        return registros;
    }

    private void eliminarProducto(int id) {
        String sql = "DELETE FROM cliente WHERE IdCliente = ?";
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

    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    // </editor-fold>


    
   
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        datos = new javax.swing.JPanel();
        paginas = new javax.swing.JPanel();
        regresar = new javax.swing.JButton();
        cabecera = new javax.swing.JPanel();
        ID = new javax.swing.JLabel();
        Nombre = new javax.swing.JLabel();
        ApellidoPaterno = new javax.swing.JLabel();
        ApellidoMaterno = new javax.swing.JLabel();
        NumeroTelefono = new javax.swing.JLabel();
        Puntos = new javax.swing.JLabel();
        contenedor = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setMaximumSize(new java.awt.Dimension(1366, 782));
        setMinimumSize(new java.awt.Dimension(1366, 782));
        setUndecorated(true);
        setResizable(false);

        datos.setMaximumSize(new java.awt.Dimension(1366, 782));
        datos.setMinimumSize(new java.awt.Dimension(1366, 782));
        datos.setName(""); // NOI18N
        datos.setOpaque(false);
        datos.setPreferredSize(new java.awt.Dimension(1366, 782));
        datos.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        datos.add(paginas, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 680, 1100, 100));

        cabecera.setBackground(new java.awt.Color(255, 102, 0));
        cabecera.setForeground(new java.awt.Color(255, 153, 0));
        cabecera.setPreferredSize(new java.awt.Dimension(1100, 90));
        cabecera.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ID.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        ID.setText("ID");
        cabecera.add(ID, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, -1, -1));

        Nombre.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Nombre.setText("Nombre");
        cabecera.add(Nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 60, -1, -1));

        ApellidoPaterno.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        ApellidoPaterno.setText("Apellido Paterno");
        cabecera.add(ApellidoPaterno, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 60, -1, 20));

        ApellidoMaterno.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        ApellidoMaterno.setText("Apellido Materno");
        cabecera.add(ApellidoMaterno, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 60, -1, -1));

        NumeroTelefono.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        NumeroTelefono.setText("Numero Telefónico");
        cabecera.add(NumeroTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 60, 160, -1));

        Puntos.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Puntos.setText("Puntos");
        cabecera.add(Puntos, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 60, -1, -1));

        datos.add(cabecera, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 0, 1100, 90));

        contenedor.setOpaque(false);
        contenedor.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        datos.add(contenedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 120, 1070, 540));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/FondoCompleto.jpeg"))); // NOI18N
        jLabel1.setPreferredSize(new java.awt.Dimension(1020, 780));
        datos.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 270, 810));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(datos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(datos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void regresarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_regresarMouseClicked
         if (b != null) {
            ABCProductos n= new ABCProductos(b); 
            n.setVisible(true);
            this.setVisible(false);
        }
    }//GEN-LAST:event_regresarMouseClicked

    private void regresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_regresarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_regresarActionPerformed

   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel ApellidoMaterno;
    private javax.swing.JLabel ApellidoPaterno;
    private javax.swing.JLabel ID;
    private javax.swing.JLabel Nombre;
    private javax.swing.JLabel NumeroTelefono;
    private javax.swing.JLabel Puntos;
    private javax.swing.JPanel cabecera;
    private javax.swing.JPanel contenedor;
    private javax.swing.JPanel datos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel paginas;
    private javax.swing.JButton regresar;
    // End of variables declaration//GEN-END:variables
}
