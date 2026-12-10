package View;
import Model.ConexionBaseDatos;
import Model.Empleado;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.UnsupportedLookAndFeelException;
/**
 *
 * @author Tikroo
 */
public class V_Principal extends javax.swing.JFrame {
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    public Empleado empleado;
    public String ee;
    public V_Dinero autorizacion;
    public V_Principal(Empleado empleadin) {
        //ImageIcon icon = new ImageIcon(MainAnastaciosSnacks.class.getResource("/Image/LogotipoAnakinSnacks.jpg"));
        //this.setIconImage(icon.getImage());
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String fechaHoraActual = "Fecha: " + sdf.format(new Date());
                label_fecha_hora.setText(fechaHoraActual);
            }
        });
        
        
        
        initComponents();
        timer.start();
        this.empleado = empleadin;
        if(!((empleado.getTipo().equals("Gerente") || empleado.getTipo().equals("Encargado")) && empleado.isPermiso())){
            p_op_reportes.setVisible(false);
            p_op_productos1.setVisible(false);
        }
        label_cajero.setText("Cajero: " + empleado.getNombre() + " " + empleado.getApellido_paterno() + " " + empleado.getApellido_materno());
        abrir_ventas();
        MainAnastaciosSnacks.noCerrar(this);
    }
    public void abrir_ventas(){
        if (empleado != null) {
            //Panel que voy a abrir
            P_Ventas p_ventas = new P_Ventas(empleado, this);
            p_ventas.setSize(1196, 700);
            p_ventas.setLocation(0, 0);
            panel_central.removeAll();
            //p_ventas.p_izquierdo1.setVisible(true);
            //p_ventas.p_izquierdo2.setVisible(false);
            //p_ventas.p_izquierdo2.removeAll();
            panel_central.add(p_ventas, null);
            panel_central.revalidate();
            panel_central.repaint();
        }
    }
    public void abrir_ventasEmpleado(){
        if (empleado != null) {
            //Panel que voy a abrir
            P_Ventas_Empleado p_ventas = new P_Ventas_Empleado(empleado, this);
            p_ventas.setSize(1196, 700);
            p_ventas.setLocation(0, 0);
            panel_central.removeAll();
            //p_ventas.p_izquierdo1.setVisible(true);
            //p_ventas.p_izquierdo2.setVisible(false);
            //p_ventas.p_izquierdo2.removeAll();
            panel_central.add(p_ventas, null);
            panel_central.revalidate();
            panel_central.repaint();
        }
        
    }
    public V_Principal() {MainAnastaciosSnacks.noCerrar(this);}
    //@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Panel_Principal = new javax.swing.JPanel();
        panel_izquierdo_menu = new javax.swing.JPanel();
        p_op_ventasEmpleado = new javax.swing.JPanel();
        ico_op_ventasEmpleado = new javax.swing.JLabel();
        label_op_ventasEmpleado = new javax.swing.JLabel();
        p_op_ventas = new javax.swing.JPanel();
        ico_op_ventas = new javax.swing.JLabel();
        label_op_ventas = new javax.swing.JLabel();
        p_op_reportes = new javax.swing.JPanel();
        label_op_reportes = new javax.swing.JLabel();
        ico_op_reportes = new javax.swing.JLabel();
        p_op_productos1 = new javax.swing.JPanel();
        label_op_productos1 = new javax.swing.JLabel();
        ico_op_ventas1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        panel_cabecera = new javax.swing.JPanel();
        label_fecha_hora = new javax.swing.JLabel();
        label_cajero = new javax.swing.JLabel();
        panel_central = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setUndecorated(true);

        Panel_Principal.setBackground(new java.awt.Color(255, 255, 255));
        Panel_Principal.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panel_izquierdo_menu.setBackground(new java.awt.Color(227, 126, 33));
        panel_izquierdo_menu.setMinimumSize(new java.awt.Dimension(0, 0));
        panel_izquierdo_menu.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        p_op_ventasEmpleado.setBackground(new java.awt.Color(87, 204, 0));
        p_op_ventasEmpleado.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        p_op_ventasEmpleado.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                p_op_ventasEmpleadoMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                p_op_ventasEmpleadoMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                p_op_ventasEmpleadoMouseExited(evt);
            }
        });
        p_op_ventasEmpleado.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ico_op_ventasEmpleado.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ico_op_ventasEmpleado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/ventas_empleado.png"))); // NOI18N
        p_op_ventasEmpleado.add(ico_op_ventasEmpleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 50, 50));

        label_op_ventasEmpleado.setFont(new java.awt.Font("Microsoft YaHei UI", 3, 18)); // NOI18N
        label_op_ventasEmpleado.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label_op_ventasEmpleado.setText("<html><div style='text-align: center;'>Ventas<br>Empleado</div></html>");
        p_op_ventasEmpleado.add(label_op_ventasEmpleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, 120, 50));

        panel_izquierdo_menu.add(p_op_ventasEmpleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 170, 50));

        p_op_ventas.setBackground(new java.awt.Color(87, 204, 0));
        p_op_ventas.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        p_op_ventas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                p_op_ventasMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                p_op_ventasMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                p_op_ventasMouseExited(evt);
            }
        });
        p_op_ventas.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ico_op_ventas.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ico_op_ventas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/ventas (1).png"))); // NOI18N
        p_op_ventas.add(ico_op_ventas, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 50, 50));

        label_op_ventas.setFont(new java.awt.Font("Microsoft YaHei UI", 3, 18)); // NOI18N
        label_op_ventas.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label_op_ventas.setText("Ventas");
        p_op_ventas.add(label_op_ventas, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, 120, 50));

        panel_izquierdo_menu.add(p_op_ventas, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 170, 50));

        p_op_reportes.setBackground(new java.awt.Color(87, 204, 0));
        p_op_reportes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        p_op_reportes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                p_op_reportesMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                p_op_reportesMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                p_op_reportesMouseExited(evt);
            }
        });
        p_op_reportes.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        label_op_reportes.setFont(new java.awt.Font("Microsoft YaHei UI", 3, 18)); // NOI18N
        label_op_reportes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label_op_reportes.setText("Reportes");
        p_op_reportes.add(label_op_reportes, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, 120, 50));

        ico_op_reportes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ico_op_reportes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/reportes.png"))); // NOI18N
        p_op_reportes.add(ico_op_reportes, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 50, 50));

        panel_izquierdo_menu.add(p_op_reportes, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 150, 170, 50));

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

        label_op_productos1.setFont(new java.awt.Font("Microsoft YaHei UI", 3, 18)); // NOI18N
        label_op_productos1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label_op_productos1.setText("Administrar");
        p_op_productos1.add(label_op_productos1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, 120, 50));

        ico_op_ventas1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ico_op_ventas1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/administrar.png"))); // NOI18N
        p_op_productos1.add(ico_op_ventas1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 50, 50));

        panel_izquierdo_menu.add(p_op_productos1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 200, 170, 50));

        jPanel2.setBackground(new java.awt.Color(87, 204, 0));
        jPanel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel2MouseExited(evt);
            }
        });
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 18)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Dinero");
        jLabel3.setPreferredSize(new java.awt.Dimension(120, 50));
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, -1, -1));

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/dinero.png"))); // NOI18N
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 50, 50));

        panel_izquierdo_menu.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 170, 50));

        jPanel1.setBackground(new java.awt.Color(87, 204, 0));
        jPanel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel1MouseExited(evt);
            }
        });
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Cerrar caja");
        jLabel1.setPreferredSize(new java.awt.Dimension(120, 50));
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, -1, -1));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/cerrar.png"))); // NOI18N
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 50, 50));

        panel_izquierdo_menu.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 650, 170, 50));

        Panel_Principal.add(panel_izquierdo_menu, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 68, 170, 700));

        panel_cabecera.setBackground(new java.awt.Color(255, 135, 50));
        panel_cabecera.setPreferredSize(new java.awt.Dimension(1366, 67));
        panel_cabecera.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        label_fecha_hora.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 14)); // NOI18N
        label_fecha_hora.setText("Fecha: cargando...   Hora: cargando...");
        panel_cabecera.add(label_fecha_hora, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 40, -1, -1));

        label_cajero.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 14)); // NOI18N
        label_cajero.setText("Cajero: cargando...");
        panel_cabecera.add(label_cajero, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 0, -1, -1));

        Panel_Principal.add(panel_cabecera, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1366, 68));

        panel_central.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout panel_centralLayout = new javax.swing.GroupLayout(panel_central);
        panel_central.setLayout(panel_centralLayout);
        panel_centralLayout.setHorizontalGroup(
            panel_centralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1196, Short.MAX_VALUE)
        );
        panel_centralLayout.setVerticalGroup(
            panel_centralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 700, Short.MAX_VALUE)
        );

        Panel_Principal.add(panel_central, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 68, 1196, 700));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Panel_Principal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(Panel_Principal, javax.swing.GroupLayout.PREFERRED_SIZE, 768, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void p_op_ventasMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_op_ventasMouseEntered
        p_op_ventas.setBackground(new Color(0,195,65));
    }//GEN-LAST:event_p_op_ventasMouseEntered

    private void p_op_ventasMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_op_ventasMouseExited
        p_op_ventas.setBackground(new Color(87,204,0));
    }//GEN-LAST:event_p_op_ventasMouseExited

    private void p_op_ventasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_op_ventasMouseClicked
        if (empleado != null) {
            //Panel que voy a abrir
            P_Ventas p_ventas = new P_Ventas(empleado, this);
            p_ventas.setSize(1196, 700);
            p_ventas.setLocation(0, 0);
            panel_central.removeAll();
            //p_ventas.p_izquierdo1.setVisible(true);
            //p_ventas.p_izquierdo2.setVisible(false);
            //p_ventas.p_izquierdo2.removeAll();
            panel_central.add(p_ventas, null);
            panel_central.revalidate();
            panel_central.repaint();
        }
    }//GEN-LAST:event_p_op_ventasMouseClicked

    private void p_op_productos1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_op_productos1MouseClicked
        if (empleado != null) {
            ABCProductos p_prod = new ABCProductos(empleado);
            p_prod.setVisible(true);
            this.setVisible(false);
        }
    }//GEN-LAST:event_p_op_productos1MouseClicked

    private void p_op_productos1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_op_productos1MouseEntered
        p_op_productos1.setBackground(new Color(0,195,65));
    }//GEN-LAST:event_p_op_productos1MouseEntered

    private void p_op_productos1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_op_productos1MouseExited
        p_op_productos1.setBackground(new Color(87,204,0));
    }//GEN-LAST:event_p_op_productos1MouseExited

    private void p_op_ventasEmpleadoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_op_ventasEmpleadoMouseClicked
        if (empleado != null) {
            //Panel que voy a abrir
            P_Ventas_Empleado p_ventas = new P_Ventas_Empleado(empleado, this);
            p_ventas.setSize(1196, 700);
            p_ventas.setLocation(0, 0);
            panel_central.removeAll();
            //p_ventas.p_izquierdo1.setVisible(true);
            //p_ventas.p_izquierdo2.setVisible(false);
            //p_ventas.p_izquierdo2.removeAll();
            panel_central.add(p_ventas, null);
            panel_central.revalidate();
            panel_central.repaint();
        }
    }//GEN-LAST:event_p_op_ventasEmpleadoMouseClicked

    private void p_op_ventasEmpleadoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_op_ventasEmpleadoMouseEntered
        p_op_ventasEmpleado.setBackground(new Color(0,195,65));
    }//GEN-LAST:event_p_op_ventasEmpleadoMouseEntered

    private void p_op_ventasEmpleadoMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_op_ventasEmpleadoMouseExited
        p_op_ventasEmpleado.setBackground(new Color(87,204,0));
    }//GEN-LAST:event_p_op_ventasEmpleadoMouseExited

    private void jPanel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MouseClicked
        System.exit(0);
    }//GEN-LAST:event_jPanel1MouseClicked

    private void jPanel1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MouseEntered
        jPanel1.setBackground(new Color(0,195,65));
    }//GEN-LAST:event_jPanel1MouseEntered

    private void jPanel1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MouseExited
        jPanel1.setBackground(new Color(87,204,0));
    }//GEN-LAST:event_jPanel1MouseExited

    private void jPanel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel2MouseClicked
        if(empleado != null){
            this.setEnabled(false);
            //ventanaPrincipal.setEnabled(false);
            autorizacion = new V_Dinero(empleado, this);
            this.autorizacion.setVisible(true);
        }
    }//GEN-LAST:event_jPanel2MouseClicked

    private void jPanel2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel2MouseEntered
        jPanel2.setBackground(new Color(0,195,65));
    }//GEN-LAST:event_jPanel2MouseEntered

    private void jPanel2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel2MouseExited
        jPanel2.setBackground(new Color(87,204,0));
    }//GEN-LAST:event_jPanel2MouseExited

    private void p_op_reportesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_op_reportesMouseClicked
        System.out.println("Generar reportes");
        //Panel que voy a abrir
        /*
            P_Ventas_Empleado p_ventas = new P_Ventas_Empleado(empleado, this);
            p_ventas.setSize(1196, 700);
            p_ventas.setLocation(0, 0);
            panel_central.removeAll();
            p_ventas.p_izquierdo1.setVisible(true);
            p_ventas.p_izquierdo2.setVisible(false);
            p_ventas.p_izquierdo2.removeAll();
            panel_central.add(p_ventas, null);
            panel_central.revalidate();
            panel_central.repaint();
*/      if(empleado!=null){
            Reportes reporte = new Reportes(empleado);
            this.dispose();
            reporte.setVisible(true);
            }
        
        
        //filtros.setLocation(0, 0);
        //panel_central.removeAll();
        //P_Ventas_Empleado p_ventas = new P_Ventas_Empleado(empleado, this);
        //p_ventas.p_izquierdo1.setVisible(true);
        //p_ventas.p_izquierdo2.setVisible(false);
        //p_ventas.p_izquierdo2.removeAll();
        //panel_central.add(filtros,null);
        //panel_central.revalidate();
        //panel_central.repaint();
        
    }//GEN-LAST:event_p_op_reportesMouseClicked

    private void p_op_reportesMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_op_reportesMouseEntered
        p_op_reportes.setBackground(new Color(0,195,65));
    }//GEN-LAST:event_p_op_reportesMouseEntered

    private void p_op_reportesMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_op_reportesMouseExited
        p_op_reportes.setBackground(new Color(87,204,0));
    }//GEN-LAST:event_p_op_reportesMouseExited
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Panel_Principal;
    private javax.swing.JLabel ico_op_reportes;
    private javax.swing.JLabel ico_op_ventas;
    private javax.swing.JLabel ico_op_ventas1;
    private javax.swing.JLabel ico_op_ventasEmpleado;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel label_cajero;
    private javax.swing.JLabel label_fecha_hora;
    private javax.swing.JLabel label_op_productos1;
    private javax.swing.JLabel label_op_reportes;
    private javax.swing.JLabel label_op_ventas;
    private javax.swing.JLabel label_op_ventasEmpleado;
    private javax.swing.JPanel p_op_productos1;
    private javax.swing.JPanel p_op_reportes;
    private javax.swing.JPanel p_op_ventas;
    private javax.swing.JPanel p_op_ventasEmpleado;
    private javax.swing.JPanel panel_cabecera;
    public javax.swing.JPanel panel_central;
    private javax.swing.JPanel panel_izquierdo_menu;
    // End of variables declaration//GEN-END:variables
}
