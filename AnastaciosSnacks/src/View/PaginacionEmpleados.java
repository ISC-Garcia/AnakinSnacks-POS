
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
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PaginacionEmpleados extends JFrame {
    String banderita="";
    private Empleado e;
    private ConexionBaseDatos conexionBD = new ConexionBaseDatos();
    private int currentPage = 1;
    private int rowsPerPage = 5;
    private List<Object[]> data = new ArrayList<>();
    
     public PaginacionEmpleados(Empleado q) {
        initComponents();  // Inicializa los componentes (puedes reutilizar tu código aquí)
        
        this.e = q;  // Guarda la referencia a la ventana principal
        regresar.setBounds(1100,30, 60, 50);
        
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
    
    public PaginacionEmpleados() {
        initComponents(); 
        MainAnastaciosSnacks.noCerrar(this);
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
            totalPaginas = Paginacion.totalPaginas(conn, "empleado", rowsPerPage);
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
    contenedor.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 0)); 
    // Mostrar filas
    for (Object[] registro : data) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 35)); // Margen horizontal = 5, vertical = 5
    
    for (int i = 0; i < registro.length; i++) {
        JLabel label = new JLabel(registro[i] != null ? registro[i].toString() : "NULL");
        if (i == 0) { // Este sería el campo 'nombre'
            label.setPreferredSize(new Dimension(35, 30));
            label.setFont(new Font("Arial", Font.BOLD, 14)); // Negrita, tamaño 14
            label.setHorizontalAlignment(SwingConstants.CENTER);row.add(label);   
        }
        if (i == 1){ 
            label.setPreferredSize(new Dimension(125, 30));
            label.setFont(new Font("Arial", Font.BOLD, 14)); // Negrita, tamaño 14
            label.setHorizontalAlignment(SwingConstants.CENTER);row.add(label);   
        } else if (i == 2) { // Este sería el campo 'apellido paterno'
            label.setPreferredSize(new Dimension(125, 30));
            label.setFont(new Font("Arial", Font.BOLD, 14)); // Negrita, tamaño 14
            label.setHorizontalAlignment(SwingConstants.CENTER);row.add(label);   
        } else if (i == 3) { // Este sería el campo 'apellido materno'
            label.setPreferredSize(new Dimension(120, 30));
            label.setFont(new Font("Arial", Font.BOLD, 14)); // Negrita, tamaño 14
            label.setHorizontalAlignment(SwingConstants.CENTER);row.add(label);   
        }  else if (i == 4) {
            banderita=label.getText();
            if(banderita.equals("1")){label.setText("Si");label.setPreferredSize(new Dimension(120, 30));
            label.setFont(new Font("Arial", Font.BOLD, 14)); // Negrita, tamaño 14
            label.setHorizontalAlignment(SwingConstants.CENTER);row.add(label);label.setText("Sí");}
            
            else if (banderita.equals("0")){label.setText("No");label.setPreferredSize(new Dimension(120, 30));
            label.setFont(new Font("Arial", Font.BOLD, 14));label.setText("No"); // Negrita, tamaño 14
            label.setHorizontalAlignment(SwingConstants.CENTER);row.add(label);}   
        }
            else if (i == 5) { // Este sería el campo 'contraseña'
            label.setPreferredSize(new Dimension(115, 30));
            label.setFont(new Font("Arial", Font.BOLD, 14)); // Negrita, tamaño 14
            label.setHorizontalAlignment(SwingConstants.CENTER);row.add(label);   
        } else if(i==6){
            // Si no es uno de los campos específicos, puedes asignar un estilo diferente
            label.setPreferredSize(new Dimension(150, 30)); // Tamaño estándar
            label.setFont(new Font("Arial", Font.PLAIN, 14)); // Fuente normal
            label.setHorizontalAlignment(SwingConstants.CENTER);row.add(label); }  
        }
        JButton updateButton = new JButton("Actualizar");
        updateButton.setPreferredSize(new Dimension(105, 30));updateButton.setBackground(new Color(255,102,0)); 
        updateButton.setFont(new Font("Arial",BOLD,14));
        int idEmpleado = (int) registro[0];
        updateButton.addActionListener(e ->  {this.setEnabled(false); 
        new Actualizar(idEmpleado,this); });
        row.add(updateButton);
        JButton deleteButton = new JButton("Eliminar");
        deleteButton.setPreferredSize(new Dimension(90, 30));deleteButton.setBackground(new Color(255,102,0));
        deleteButton.setFont(new Font("Arial",BOLD,14));
        deleteButton.addActionListener(e ->{int opcion = JOptionPane.showConfirmDialog(
        null,"¿Esta seguro de borrar este Empleado?", "Advertencia",JOptionPane.YES_NO_OPTION );
        if (opcion == JOptionPane.YES_OPTION) {
            eliminarProducto(idEmpleado);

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
        String query = "SELECT IdEmpleado, Nombre, ApellidoPaterno, ApellidoMaterno, Permisos, Tipo FROM empleado ORDER BY IdEmpleado LIMIT ? OFFSET ?";
        try (var ps = conn.prepareStatement(query)) {
            ps.setInt(1, limit);
            ps.setInt(2, offset);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                registros.add(new Object[]{
                        rs.getInt("IdEmpleado"),
                        rs.getString("Nombre"),
                        rs.getString("ApellidoPaterno"),
                        rs.getString("ApellidoMaterno"),
                        rs.getString("Permisos"),
                        rs.getString("Tipo"),
                        "—"
                });
            }
            }
        }
        return registros;
    }

    private void eliminarProducto(int id) {
        String sql = "DELETE FROM empleado WHERE IdEmpleado = ?";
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
        jLabel1 = new javax.swing.JLabel();
        paginas = new javax.swing.JPanel();
        regresar = new javax.swing.JButton();
        cabecera = new javax.swing.JPanel();
        ID = new javax.swing.JLabel();
        Nombre = new javax.swing.JLabel();
        ApellidoPaterno = new javax.swing.JLabel();
        ApellidoMaterno = new javax.swing.JLabel();
        NumeroTelefono = new javax.swing.JLabel();
        NumeroTelefono2 = new javax.swing.JLabel();
        NumeroTelefono1 = new javax.swing.JLabel();
        contenedor = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1366, 782));
        setUndecorated(true);
        setResizable(false);

        datos.setMaximumSize(new java.awt.Dimension(1366, 782));
        datos.setMinimumSize(new java.awt.Dimension(1366, 782));
        datos.setName(""); // NOI18N
        datos.setOpaque(false);
        datos.setPreferredSize(new java.awt.Dimension(1366, 782));
        datos.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/FondoCompleto.jpeg"))); // NOI18N
        jLabel1.setPreferredSize(new java.awt.Dimension(1020, 780));
        datos.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 270, 780));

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
        paginas.add(regresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 30, 60, 50));

        datos.add(paginas, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 680, 1100, 100));

        cabecera.setBackground(new java.awt.Color(255, 102, 0));
        cabecera.setForeground(new java.awt.Color(255, 153, 0));
        cabecera.setPreferredSize(new java.awt.Dimension(1100, 90));
        cabecera.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ID.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        ID.setText("ID");
        cabecera.add(ID, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, -1, -1));

        Nombre.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Nombre.setText("Nombre");
        cabecera.add(Nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 60, -1, -1));

        ApellidoPaterno.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        ApellidoPaterno.setText("Apellido Paterno");
        cabecera.add(ApellidoPaterno, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 60, -1, 20));

        ApellidoMaterno.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        ApellidoMaterno.setText("Apellido Materno");
        cabecera.add(ApellidoMaterno, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 60, -1, -1));

        NumeroTelefono.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        NumeroTelefono.setText("Contraseña");
        cabecera.add(NumeroTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 60, 140, -1));

        NumeroTelefono2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        NumeroTelefono2.setText("Tipo");
        cabecera.add(NumeroTelefono2, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 60, 140, -1));

        NumeroTelefono1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        NumeroTelefono1.setText("Permisos");
        cabecera.add(NumeroTelefono1, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 60, 140, -1));

        datos.add(cabecera, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 0, 1100, 90));

        contenedor.setOpaque(false);
        contenedor.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        datos.add(contenedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 120, 1080, 540));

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
        if (e != null) {
            ABCProductos n= new ABCProductos(e); 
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
    private javax.swing.JLabel NumeroTelefono1;
    private javax.swing.JLabel NumeroTelefono2;
    private javax.swing.JPanel cabecera;
    private javax.swing.JPanel contenedor;
    private javax.swing.JPanel datos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel paginas;
    private javax.swing.JButton regresar;
    // End of variables declaration//GEN-END:variables
}
