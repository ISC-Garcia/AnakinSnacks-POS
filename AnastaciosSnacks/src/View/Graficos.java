
package View;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Statement;
import Model.ConexionBaseDatos;
import Model.Empleado;
import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.io.File;
import java.io.IOException;
import java.util.Calendar;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.CategoryLabelPositions;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PiePlot;
import org.netbeans.lib.awtextra.AbsoluteConstraints;
import org.netbeans.lib.awtextra.AbsoluteLayout;

public class Graficos extends javax.swing.JFrame {
   Empleado empleadin;
   Reportes remenu;
    ConexionBaseDatos con=new ConexionBaseDatos();
    public Graficos(Empleado empleado, Reportes re) {
        this.empleadin=empleado;
        this.remenu=re;
        initComponents();
        Base.setBackground(new Color(255,255,255));
        Base.setLayout(new AbsoluteLayout());
        Calendar today = Calendar.getInstance();
            
// Obtener la fecha actual
        FechaInicio.setDate(today.getTime());
        FechaFin.setDate(today.getTime());
        FechaInicio.getDateEditor().getUiComponent().setFocusable(false);
        
        FechaFin.getDateEditor().getUiComponent().setFocusable(false);
        
        revalidate();
        repaint();
        MainAnastaciosSnacks.noCerrar(this);
       
        }
  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Base = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        pMasVendido = new javax.swing.JButton();
        vPorEmpleado = new javax.swing.JButton();
        vAcumulada = new javax.swing.JButton();
        grafico = new javax.swing.JPanel();
        FechaInicio = new com.toedter.calendar.JDateChooser();
        FechaFin = new com.toedter.calendar.JDateChooser();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1366, 762));
        setUndecorated(true);

        Base.setBackground(new java.awt.Color(255, 255, 255));
        Base.setMaximumSize(new java.awt.Dimension(1366, 762));
        Base.setMinimumSize(new java.awt.Dimension(1366, 762));
        Base.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setText("Rendimiento");
        Base.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 20, -1, -1));

        pMasVendido.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        pMasVendido.setText("Ventas por empleado");
        pMasVendido.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pMasVendidoMouseClicked(evt);
            }
        });
        Base.add(pMasVendido, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 690, -1, -1));

        vPorEmpleado.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        vPorEmpleado.setText("Producto mas vendido");
        vPorEmpleado.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                vPorEmpleadoMouseClicked(evt);
            }
        });
        Base.add(vPorEmpleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 690, -1, -1));

        vAcumulada.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        vAcumulada.setText("Ventas acumuladas");
        vAcumulada.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                vAcumuladaMouseClicked(evt);
            }
        });
        Base.add(vAcumulada, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 690, -1, -1));

        grafico.setBackground(new java.awt.Color(255, 255, 255));
        grafico.setMaximumSize(new java.awt.Dimension(1150, 560));
        grafico.setMinimumSize(new java.awt.Dimension(1150, 560));

        javax.swing.GroupLayout graficoLayout = new javax.swing.GroupLayout(grafico);
        grafico.setLayout(graficoLayout);
        graficoLayout.setHorizontalGroup(
            graficoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1150, Short.MAX_VALUE)
        );
        graficoLayout.setVerticalGroup(
            graficoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 560, Short.MAX_VALUE)
        );

        Base.add(grafico, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 110, 1140, 550));
        Base.add(FechaInicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 690, 140, -1));
        Base.add(FechaFin, new org.netbeans.lib.awtextra.AbsoluteConstraints(1140, 690, 120, -1));

        jLabel2.setText("Hasta");
        Base.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1090, 690, -1, -1));

        jLabel3.setText("Desde");
        Base.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 690, -1, -1));

        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton1.setText("Atras");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        Base.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 690, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Base, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1366, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Base, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 768, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void pMasVendidoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pMasVendidoMouseClicked
             java.util.Date fechaInicio = FechaInicio.getDate();
    java.util.Date fechaFin = FechaFin.getDate();

   if (fechaInicio == null || fechaFin == null) {
    JOptionPane.showMessageDialog(null, "Por favor, seleccione un rango de fechas válido.");
    return;
    }
    // Obtener la fecha actual
    java.util.Date fechaActual = new java.util.Date();

    // Validación: la fecha de inicio y la fecha de fin no deben ser mayores a la fecha actual
    if (fechaInicio.after(fechaActual) || fechaFin.after(fechaActual)) {
        JOptionPane.showMessageDialog(null, "Las fechas no pueden ser mayores a la fecha actual.");
        return;
    }

    if (fechaInicio.after(fechaFin)) {
        JOptionPane.showMessageDialog(null, "La fecha de inicio no puede ser posterior a la fecha de fin.");
        return;
    }

    // Consulta ajustada
    String query = "SELECT CONCAT(e.Nombre, ' ', e.ApellidoPaterno, ' ', e.ApellidoMaterno) AS nombre_empleado, " +
                   "COALESCE(SUM(dv.Cantidad * dv.Precio), 0) AS total_vendido " +
                   "FROM empleado e " +
                   "LEFT JOIN generarticket gt ON e.IdEmpleado = gt.IdEmpleado " +
                   "LEFT JOIN detalleventa dv ON gt.IdTicket = dv.IdTicket " +
                   "LEFT JOIN ticket t ON gt.IdTicket = t.IdTicket " + // Añadir relación con la tabla ticket
                   "WHERE t.FechaImpresion BETWEEN ? AND ? " + // Filtrar por fechas
                   "GROUP BY e.IdEmpleado, e.Nombre, e.ApellidoPaterno, e.ApellidoMaterno " +
                   "ORDER BY total_vendido DESC;";

    try (Connection conn = con.obtenerConexion();
         PreparedStatement pstmt = conn.prepareStatement(query)) {

        pstmt.setDate(1, new java.sql.Date(fechaInicio.getTime()));
        pstmt.setDate(2, new java.sql.Date(fechaFin.getTime()));

        ResultSet rs = pstmt.executeQuery();

        // Crear el dataset para la gráfica
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        while (rs.next()) {
            String empleado = rs.getString("nombre_empleado");
            double totalVendido = rs.getDouble("total_vendido");
            dataset.addValue(totalVendido, "Ventas", empleado);
        }

        // Crear la gráfica de barras
        JFreeChart barChart = ChartFactory.createBarChart(
            "Ventas por Empleado",   // Título
            "Empleado",              // Etiqueta del eje X
            "Total Vendido",         // Etiqueta del eje Y
            dataset                  // Dataset
        );

        // Ajustar el título
        barChart.getTitle().setMargin(20, 0, 20, 0);

        // Ajustar el rango del eje Y
        CategoryPlot plot = barChart.getCategoryPlot();
        plot.getRangeAxis().setAutoRange(true);

        // Rotar etiquetas en el eje X
        CategoryAxis domainAxis = plot.getDomainAxis();
        domainAxis.setCategoryLabelPositions(CategoryLabelPositions.UP_45);

        // Mostrar la gráfica en el JPanel
        ChartPanel chartPanel = new ChartPanel(barChart);
        
        grafico.removeAll(); 
        chartPanel.setBounds(0, 0, 1140, 550);
        chartPanel.setPreferredSize(new java.awt.Dimension(1140, 550)); // Ajustar tamaño
        grafico.setLayout(null);
        grafico.add(chartPanel);
        grafico.revalidate(); // Refresca el JPanel
        grafico.repaint();
        
        // Botón para guardar la gráfica
        JButton Guardar = new JButton();
        Guardar.setText("Guardar");
        Base.add(Guardar, new AbsoluteConstraints(20, 50, 100, 60));
        Guardar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    // Guardar la gráfica como imagen
                    String ruta = System.getProperty("user.home") + "/Downloads/grafica_barras_ventas_empleado.png";
                    ChartUtils.saveChartAsPNG(new File(ruta), barChart, 1150, 560);
                    JOptionPane.showMessageDialog(null, "Gráfica de barras guardada");  
                } catch (IOException ex) {
                    Logger.getLogger(Graficos.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
        
        // Botón para limpiar la gráfica
        JButton Limpiar = new JButton();
        Limpiar.setText("Limpiar");
        Base.add(Limpiar, new AbsoluteConstraints(1250, 50, 100, 60));
        Limpiar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Limpiar.setVisible(false);
                FechaInicio.setDate(null);
                FechaFin.setDate(null);
                Guardar.setVisible(false);
                grafico.removeAll();
                grafico.revalidate();
                grafico.repaint();
            }
        });

    } catch (Exception e) {
        e.printStackTrace();
    }
   
    this.revalidate();
    this.repaint();
            }//GEN-LAST:event_pMasVendidoMouseClicked

    private void vPorEmpleadoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_vPorEmpleadoMouseClicked
        // Obtener las fechas desde los JDateChooser
    java.util.Date fechaInicio = FechaInicio.getDate();
    java.util.Date fechaFin = FechaFin.getDate();

    if (fechaInicio == null || fechaFin == null) {
        JOptionPane.showMessageDialog(null, "Por favor, seleccione un rango de fechas válido.");
        return;
    }
     // Obtener la fecha actual
    java.util.Date fechaActual = new java.util.Date();

    // Validación: la fecha de fin no debe ser mayor a la fecha actual
    if (fechaFin.after(fechaActual)) {
        JOptionPane.showMessageDialog(null, "La fecha de fin no puede ser mayor a la fecha actual.");
        return;
    }
    if (fechaInicio.after(fechaFin)) {
        JOptionPane.showMessageDialog(null, "La fecha de inicio no puede ser posterior a la fecha de fin.");
        return;
    }

    String query = "SELECT p.nombre AS producto, " +
                   "COALESCE(SUM(dv.Cantidad), 0) AS cantidad_vendida, " +
                   "COALESCE(SUM(dv.Cantidad * dv.Precio), 0) AS total_vendido " +
                   "FROM producto p " +
                   "LEFT JOIN detalleventa dv ON p.IdProducto = dv.IdProducto " +
                   "LEFT JOIN ticket t ON dv.IdTicket = t.IdTicket " +  // Relación con la tabla ticket
                   "WHERE t.FechaImpresion BETWEEN ? AND ? " +  // Condición de fecha
                   "GROUP BY p.IdProducto, p.nombre " +
                   "ORDER BY cantidad_vendida DESC";

    try (Connection conn = con.obtenerConexion();
         PreparedStatement pstmt = conn.prepareStatement(query)) {

        pstmt.setDate(1, new java.sql.Date(fechaInicio.getTime()));
        pstmt.setDate(2, new java.sql.Date(fechaFin.getTime()));

        ResultSet rs = pstmt.executeQuery();

        // Crear el dataset para el gráfico de pastel
        DefaultPieDataset<String> dataset = new DefaultPieDataset<>();

        while (rs.next()) {
            String producto = rs.getString("producto");
            int cantidadVendida = rs.getInt("cantidad_vendida");

            // Agregar datos al dataset
            dataset.setValue(producto, cantidadVendida);
        }

        // Crear la gráfica de pastel
        JFreeChart pieChart = ChartFactory.createPieChart(
            "Productos Más Vendidos",  // Título
            dataset,                   // Dataset
            true,                      // Leyenda
            true,                      // Tooltips
            false                      // URLs
        );

        // Personalizar el gráfico (opcional)
        PiePlot plot = (PiePlot) pieChart.getPlot();
        plot.setSectionPaint("Otros", Color.GRAY); // Ejemplo de personalización de colores

        // Mostrar la gráfica en el JPanel
        ChartPanel chartPanel = new ChartPanel(pieChart);
        grafico.removeAll();
        chartPanel.setBounds(0, 0, 1140, 550);
        chartPanel.setPreferredSize(new java.awt.Dimension(1140, 550)); // Ajustar tamaño
        grafico.setLayout(null);
        grafico.add(chartPanel);
        grafico.revalidate(); // Refresca el JPanel
        grafico.repaint();

        // Botón para guardar la gráfica
        JButton Guardar = new JButton();
        Guardar.setText("Guardar");
        Base.add(Guardar, new AbsoluteConstraints(20, 50, 100, 60));
        Guardar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    // Guardar la gráfica como imagen
                    String ruta = System.getProperty("user.home") + "/Downloads/grafica_pastel_productos.png";
                    ChartUtils.saveChartAsPNG(new File(ruta), pieChart, 1150, 560);
                    JOptionPane.showMessageDialog(null, "Gráfica de pastel guardada");  
                } catch (IOException ex) {
                    Logger.getLogger(Graficos.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });

        // Botón para limpiar la gráfica
        JButton Limpiar = new JButton();
        Limpiar.setText("Limpiar");
        Base.add(Limpiar, new AbsoluteConstraints(1250, 50, 100, 60));
        Limpiar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Limpiar.setVisible(false); Guardar.setVisible(false);
                FechaInicio.setDate(null);
                FechaFin.setDate(null);
                grafico.removeAll();
                grafico.revalidate();
                grafico.repaint();
            }
        });
    } catch (Exception e) {
        e.printStackTrace();
    }

    this.revalidate();
    this.repaint();

    }//GEN-LAST:event_vPorEmpleadoMouseClicked

    private void vAcumuladaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_vAcumuladaMouseClicked
        // Obtener las fechas de los JDateChooser
    java.util.Date fechaInicio = FechaInicio.getDate();
    java.util.Date fechaFin = FechaFin.getDate();

    if (fechaInicio == null || fechaFin == null) {
        JOptionPane.showMessageDialog(null, "Por favor, seleccione un rango de fechas válido.");
        return;
    }
     // Obtener la fecha actual
    java.util.Date fechaActual = new java.util.Date();

    // Validación: la fecha de fin no debe ser mayor a la fecha actual
    if (fechaFin.after(fechaActual)) {
        JOptionPane.showMessageDialog(null, "La fecha de fin no puede ser mayor a la fecha actual.");
        return;
    }
    if (fechaInicio.after(fechaFin)) {
        JOptionPane.showMessageDialog(null, "La fecha de inicio no puede ser posterior a la fecha de fin.");
        return;
    }

    // Definir la consulta para agrupar por Día
    String query = "SELECT DATE(t.FechaImpresion) AS fecha, " +
                   "COALESCE(SUM(dv.Cantidad * dv.Precio), 0) AS total_vendido " +
                   "FROM ticket t " +
                   "LEFT JOIN generarticket gt ON t.IdTicket = gt.IdTicket " +
                   "LEFT JOIN detalleventa dv ON gt.IdTicket = dv.IdTicket " +
                   "WHERE t.FechaImpresion BETWEEN ? AND ? " +
                   "GROUP BY fecha " +
                   "ORDER BY fecha ASC";

    // Ejecutar la consulta y crear el gráfico
    try (Connection conn = con.obtenerConexion();
         PreparedStatement pstmt = conn.prepareStatement(query)) {

        pstmt.setDate(1, new java.sql.Date(fechaInicio.getTime()));
        pstmt.setDate(2, new java.sql.Date(fechaFin.getTime()));

        ResultSet rs = pstmt.executeQuery();

        // Crear el dataset para el gráfico de barras
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        while (rs.next()) {
            String fecha = rs.getString("fecha"); // Fecha agrupada por día
            double totalVendido = rs.getDouble("total_vendido");
            dataset.addValue(totalVendido, "Ventas", fecha);
        }

        // Crear la gráfica de barras
        JFreeChart barChart = ChartFactory.createBarChart(
                "Ventas por Día",            // Título
                "Día",                       // Etiqueta eje X
                "Total Vendido",             // Etiqueta eje Y
                dataset                      // Dataset
        );

        // Ajustar el título
        barChart.getTitle().setMargin(20, 0, 20, 0);

        // Ajustar el rango del eje Y
        CategoryPlot plot = barChart.getCategoryPlot();
        plot.getRangeAxis().setAutoRange(true);

        // Rotar etiquetas en el eje X
        CategoryAxis domainAxis = plot.getDomainAxis();
        domainAxis.setCategoryLabelPositions(CategoryLabelPositions.UP_45);

        // Mostrar la gráfica en el JPanel
        ChartPanel chartPanel = new ChartPanel(barChart);

        grafico.removeAll();
        chartPanel.setBounds(0, 0, 1140, 550);
        chartPanel.setPreferredSize(new java.awt.Dimension(1140, 550)); // Ajustar tamaño
        grafico.setLayout(null);
        grafico.add(chartPanel);
        grafico.revalidate(); // Refresca el JPanel
        grafico.repaint();

        JButton Guardar = new JButton();
        Guardar.setText("Guardar");
        Base.add(Guardar, new AbsoluteConstraints(20, 50, 100, 60));
        Guardar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    // Guardar la gráfica como imagen
                    String ruta = System.getProperty("user.home") + "/Downloads/grafica_barras_ventas.png";

                    ChartUtils.saveChartAsPNG(new File(ruta), barChart, 1150, 560);

                    JOptionPane.showMessageDialog(null, "Gráfica de barras guardada");
                } catch (IOException ex) {
                    Logger.getLogger(Graficos.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });

        JButton Limpiar = new JButton();
        Limpiar.setText("Limpiar");
        Base.add(Limpiar, new AbsoluteConstraints(1250, 50, 100, 60));
        Limpiar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                FechaInicio.setDate(null);
                FechaFin.setDate(null);
                Limpiar.setVisible(false);
                Guardar.setVisible(false);
                grafico.removeAll();
                grafico.revalidate();
                grafico.repaint();
            }
        });

    } catch (Exception e) {
        e.printStackTrace();
    }

    this.revalidate();
    this.repaint();
    }//GEN-LAST:event_vAcumuladaMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        if (empleadin != null) {
                  
                   remenu.setVisible(true);
                   setVisible(false);
                }
    }//GEN-LAST:event_jButton1ActionPerformed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Base;
    private com.toedter.calendar.JDateChooser FechaFin;
    private com.toedter.calendar.JDateChooser FechaInicio;
    private javax.swing.JPanel grafico;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JButton pMasVendido;
    private javax.swing.JButton vAcumulada;
    private javax.swing.JButton vPorEmpleado;
    // End of variables declaration//GEN-END:variables
}
