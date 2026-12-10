
package View;

import java.sql.SQLException;
import Control.GenerarPDF;
import Model.Empleado;
import com.toedter.calendar.JDateChooser;
import java.util.Date;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.Calendar;
import javax.swing.JOptionPane;

public class RendimientoEmpleados extends javax.swing.JPanel {
    Empleado empleadin;
    Reportes remenu;
    public RendimientoEmpleados(Empleado empleado, Reportes re) {
        initComponents();
        this.remenu=re;
        this.empleadin=empleado;
        
        Calendar today = Calendar.getInstance();
        fecha1.setDate(today.getTime());
        fecha2.setDate(today.getTime());
        System.out.println("Fecha1: " + fecha1.getDate());
        System.out.println("Fecha2: " + fecha2.getDate());
        fecha1.repaint();fecha2.repaint();
        this.setSize(994, 762);
        this.setBackground(new Color(255,255,255));
        
        revalidate();
        repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        fecha1 = new com.toedter.calendar.JDateChooser();
        fecha2 = new com.toedter.calendar.JDateChooser();
        cerrar=new JButton();
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        
        cerrar.setText("Regresar");
        add(cerrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 500, 100, 50));
        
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
        jLabel1.setText("REPORTES DE RENDIMIENTO EMPLEADOS");
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 50, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 20)); // Subtítulo
        jLabel2.setText("FILTRAR POR:");
        add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, -1, -1));

       

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel3.setText("Desde:");
        add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 185, -1, -1));
        add(fecha1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 185, 170, 50));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel4.setText("Hasta:");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 250, -1, -1));
        add(fecha2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 250, 170, 50));

       
        

        // Botón para generar reporte
        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 16));
        jButton1.setText("Generar reporte");
        add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 450, 150, 60));

        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 450, -1, -1));
        add(fecha1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 190, 170, -1));
        add(fecha2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 255, 170, -1));
        fecha1.getDateEditor().getUiComponent().setFocusable(false);
        fecha2.getDateEditor().getUiComponent().setFocusable(false);
        
       
        revalidate();
        repaint();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
    
// Obtener las fechas seleccionadas desde los JDateChooser
    Date fecha1 = this.fecha1.getDate();
    Date fecha2 = this.fecha2.getDate();

    // Obtener la fecha actual
    Date today = new Date();

    // Verificar si ambas fechas fueron seleccionadas
    if (fecha1 != null && fecha2 != null) {
        
        // Verificar si fecha2 no es mayor a la fecha actual
        if (fecha2.after(today)) {
            JOptionPane.showMessageDialog(
                this,
                "La fecha final no puede ser mayor a la fecha actual.",
                "Fecha inválida",
                JOptionPane.WARNING_MESSAGE
            );
            // Restablecer fecha2 al valor actual
             this.fecha2.setDate(today); 
            return; // Salir del método para evitar continuar con el reporte
        }

        // Verificar si fecha1 es anterior o igual a fecha2
        if (fecha1.before(fecha2) || fecha1.equals(fecha2)) {
            System.out.println("Generar reporte en un rango de fechas.");
            GenerarPDF pdf = new GenerarPDF(fecha1, fecha2);
            pdf.generarPDFRendimiento();
            JOptionPane.showMessageDialog(null, "Reporte generado exitosamente");  
        } else {
            JOptionPane.showMessageDialog(
                this,
                "La primera fecha debe ser anterior o igual a la fecha final.",
                "Advertencia",
                JOptionPane.WARNING_MESSAGE
            );
        }
        
    } else if (fecha1 != null && fecha2 == null) {
        // Asignar la fecha actual como fecha final si no se seleccionó
        fecha2 = today;
        System.out.println("Generar reporte con fecha final actual.");
        GenerarPDF pdf = new GenerarPDF(fecha1, fecha2);
        pdf.generarPDFRendimiento();
    } else {
        // Mostrar mensaje si ninguna fecha fue seleccionada
        JOptionPane.showMessageDialog(
            this,
            "Debe ingresar al menos una fecha para generar el reporte.",
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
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
    private JButton cerrar;
    
    // End of variables declaration//GEN-END:variables
    
}
