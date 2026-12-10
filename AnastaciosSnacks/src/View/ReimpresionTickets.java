
package View;


// Importar las librerías necesarias
import Control.ImpresoraPOS;
import Control.ValidarEntradasTextField;
import Model.Empleado;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import static java.awt.image.ImageObserver.WIDTH;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.sql.*;
import java.util.Vector;

public class ReimpresionTickets extends JFrame {
    ValidarEntradasTextField val=new ValidarEntradasTextField();
    private String RUTA_TICKETS1 = System.getProperty("user.home") + "/Downloads/Anakin'sSnacks_PDF's/TicketsVenta/Invitado/";
    private String RUTA_TICKETS2 = System.getProperty("user.home") + "/Downloads/Anakin'sSnacks_PDF's/TicketsVenta/Empleado/";
    
    private JTextField txtBuscarTicket;
    private JButton btnBuscar;
    //private JTable tableTickets;
    private Empleado nuevo;

    public ReimpresionTickets(Empleado empleado) {
        // Configuración de la ventana
        this.nuevo = empleado;
        setTitle("Reimprimir Tickets");
        setSize(1366, 768);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        this.setUndecorated(true);

        // Panel de búsqueda
        JPanel panelBusqueda = new JPanel(new FlowLayout());
        txtBuscarTicket = new JTextField(20);
        btnBuscar = new JButton("Buscar y Reimprimir");
        panelBusqueda.add(new JLabel("ID Ticket:"));
        panelBusqueda.setBackground(Color.WHITE);
        panelBusqueda.add(txtBuscarTicket);
        panelBusqueda.add(btnBuscar);
        add(panelBusqueda, BorderLayout.NORTH);
        SwingUtilities.invokeLater(() -> txtBuscarTicket.requestFocusInWindow());
        configurarprecio(txtBuscarTicket, true);

        // Panel de la tabla
        JButton regresar = new JButton("Regresar");
        regresar.setPreferredSize(new Dimension(100, 60));
        
        tableTickets = new JTable();
        JScrollPane scrollPane = new JScrollPane(tableTickets);
        scrollPane.setPreferredSize(new Dimension(900, 500));
        JPanel fondo = new JPanel();
        fondo.setBackground(Color.WHITE);
        fondo.add(scrollPane, BorderLayout.CENTER);
        fondo.add(regresar, BorderLayout.SOUTH);
        
        add(fondo, BorderLayout.CENTER);

        // Cargar los datos en la tabla
        cargarTickets();

        btnBuscar.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        String idTicket = txtBuscarTicket.getText();
        System.out.println("ID Ticket ingresado: " + idTicket);  // Verifica que el ID esté siendo leído correctamente
        if (idTicket.isEmpty()) {
            JOptionPane.showMessageDialog(ReimpresionTickets.this, "Por favor, ingrese un ID de Ticket.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            buscarYReimprimirTicket(Integer.parseInt(idTicket));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(ReimpresionTickets.this, "Ingresa un número de ticket válido.");
        }
    }
});


        setLocationRelativeTo(null); // Centrar la ventana

        regresar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();  // Cierra la ventana actual
                new Reportes(nuevo).setVisible(true);  // Asume que "Reportes" es la ventana anterior
            }
        });
        MainAnastaciosSnacks.noCerrar(this);
    }

    // Método para cargar los datos de los tickets en la tabla
    private void cargarTickets() {
        try (Connection conn = new Model.ConexionBaseDatos().conectar()) {
            if (conn == null) {
                throw new SQLException("No se pudo abrir la conexión para consultar los tickets.");
            }
            String query = """
                SELECT t.IdTicket, 
                       SUM(dv.Precio * dv.Cantidad) AS TotalVenta, 
                       SUM(dv.Cantidad) AS TotalArticulos, 
                       t.FechaImpresion, 
                       t.HoraImpresion
                FROM ticket t
                JOIN detalleventa dv ON t.IdTicket = dv.IdTicket
                GROUP BY t.IdTicket, t.FechaImpresion, t.HoraImpresion
                ORDER BY t.IdTicket DESC;  -- Ordenar por IdTicket de mayor a menor (más nuevos primero)
            """;

            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID Ticket");
            model.addColumn("Total Venta");
            model.addColumn("Total Artículos");
            model.addColumn("Fecha");
            model.addColumn("Hora");

            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getInt("IdTicket"));
                row.add(rs.getDouble("TotalVenta"));
                row.add(rs.getInt("TotalArticulos"));
                row.add(rs.getDate("FechaImpresion"));
                row.add(rs.getTime("HoraImpresion"));
                model.addRow(row);
            }

            tableTickets.setModel(model);

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al cargar los datos de los tickets.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

   private void buscarYReimprimirTicket(int idTicket) {
    System.out.println("Llegó al método buscarYReimprimirTicket");  // Depuración para confirmar que el método se está llamando

    String nombreArchivo = "ticket_" + idTicket + ".pdf";
    
    // Rutas completas de los tickets
    String rutaArchivo1 = RUTA_TICKETS1 + File.separator + nombreArchivo;
    String rutaArchivo2 = RUTA_TICKETS2 + File.separator + nombreArchivo;

    // Mensaje de depuración para mostrar las rutas construidas
    System.out.println("Ruta del archivo 1: " + rutaArchivo1);  // Depuración: muestra la primera ruta
    System.out.println("Ruta del archivo 2: " + rutaArchivo2);  // Depuración: muestra la segunda ruta

    String rutaTicket = null;

    // Verificar si el archivo existe en la ruta 1
    if (new File(rutaArchivo1).exists()) {
        rutaTicket = rutaArchivo1;
    }
    // Verificar si el archivo existe en la ruta 2
    else if (new File(rutaArchivo2).exists()) {
        rutaTicket = rutaArchivo2;
    }

    // Depuración: Si no se encuentra el archivo, muestra que no se encontró
    if (rutaTicket == null) {
        System.out.println("El ticket no se encontró en ninguna de las rutas especificadas.");
        JOptionPane.showMessageDialog(this, "El ticket no se encontró en ninguna de las rutas especificadas.", "Error", JOptionPane.ERROR_MESSAGE);
    } else {
        // Si se encontró la ruta, se procederá con la impresión
        System.out.println("Ruta encontrada para el ticket: " + rutaTicket);  // Depuración: muestra la ruta encontrada

        // Mostrar mensaje de confirmación
        int opcion = JOptionPane.showConfirmDialog(this, 
            "El ticket se ha encontrado. ¿Deseas reimprimirlo?", 
            "Confirmación", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.QUESTION_MESSAGE);

        // Si el usuario selecciona "Sí"
        if (opcion == JOptionPane.YES_OPTION) {
            try {
                // Usar la clase ImpresoraPOS para imprimir
                ImpresoraPOS impresora = new ImpresoraPOS();

                // Pasar la ruta del archivo como String a la impresora
                if (impresora.imprimirTicket(rutaTicket)) {
                    JOptionPane.showMessageDialog(this, "Ticket enviado a la impresora.");
                } else {
                    JOptionPane.showMessageDialog(this, "No se pudo imprimir el ticket. Revisa la impresora configurada.");
                }
            } catch (Exception e) {
                e.printStackTrace();
                // En caso de error al imprimir
                JOptionPane.showMessageDialog(this, "Error al imprimir el ticket.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            // Si el usuario selecciona "No"
            JOptionPane.showMessageDialog(this, "Reimpresión cancelada.", "Cancelado", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
public void configurarprecio(JTextField precios, boolean noLetras) {
        precios.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent evt) {
                if (noLetras) {
                    val.aceptar_delete_backspace(evt);
                    val.cancela_mas_de_un_cero(evt, txtBuscarTicket);
                    //val.cancela_mas_de_un_cero(evt, precios);
                    //val.cancela_mas_de_un_punto(evt, precios);
                    val.validar_caracteres(evt,"0123456789"); // Solo letras para campos específicos
                    //val.validar_longitud_maxima(evt, precios, 5);
                    //val.cancela_numero_menor_min2(evt, txtBuscarTicket, 367);
                    val.cancela_numero_mayor_max(evt, txtBuscarTicket, 65535);
                    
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
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondo = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableTickets = new javax.swing.JTable();
        titulo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1366, 762));
        setUndecorated(true);
        setPreferredSize(new java.awt.Dimension(1366, 768));
        setResizable(false);

        fondo.setBackground(new java.awt.Color(255, 255, 255));

        tableTickets.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tableTickets);

        titulo.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        titulo.setText("Reimpresion de Tickets");

        javax.swing.GroupLayout fondoLayout = new javax.swing.GroupLayout(fondo);
        fondo.setLayout(fondoLayout);
        fondoLayout.setHorizontalGroup(
            fondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoLayout.createSequentialGroup()
                .addGroup(fondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(fondoLayout.createSequentialGroup()
                        .addGap(257, 257, 257)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 819, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(fondoLayout.createSequentialGroup()
                        .addGap(446, 446, 446)
                        .addComponent(titulo, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(290, Short.MAX_VALUE))
        );
        fondoLayout.setVerticalGroup(
            fondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(titulo, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(91, 91, 91)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(184, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel fondo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableTickets;
    private javax.swing.JLabel titulo;
    // End of variables declaration//GEN-END:variables
}
