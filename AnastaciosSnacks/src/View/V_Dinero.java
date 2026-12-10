package View;

import Control.EmpleadoControlador;
import Control.ValidarEntradasTextField;
import Model.ConexionBaseDatos;
import Model.Empleado;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;
import java.util.Date;
import javax.swing.Timer;
public class V_Dinero extends javax.swing.JFrame {
    private ConexionBaseDatos conectar;
    private ValidarEntradasTextField validar;
    private EmpleadoControlador empleadito;
    private Empleado empleado;
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    private int xMouse;
    private int yMouse;
    //SETTER
    public void setxMouse(int xMouse) {this.xMouse = xMouse;}
    public void setyMouse(int yMouse) {this.yMouse = yMouse;}
    //GETTER
    public int getxMouse() {return xMouse;}
    public int getyMouse() {return yMouse;}
    public V_Principal pvd2e;
    private ConexionBaseDatos conexion;
    public V_Dinero(Empleado empleadin, V_Principal vde) {
        initComponents();
        Panel_principal.requestFocusInWindow();
        validar = new ValidarEntradasTextField();
        empleadito = new EmpleadoControlador();
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String fechaHoraActual = "Fecha: " + sdf.format(new Date());
                label_fecha_hora.setText(fechaHoraActual);
            }
        });
        timer.start();
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                timer.stop();
                pvd2e.setEnabled(true);
            }
        });
        this.empleado = empleadin;
        this.pvd2e = vde;

        label_cajero.setText("Cajero: " + empleado.getNombre() + " " + empleado.getApellido_paterno() + " " + empleado.getApellido_materno());
        // Forzar el foco en esta ventana
        addWindowFocusListener(new WindowAdapter() {
            @Override
            public void windowLostFocus(WindowEvent e) {
                toFront(); // Si pierde el foco, vuelve a traer esta ventana al frente
            }
        });
        conexion = new ConexionBaseDatos();
        BigDecimal saldo = conexion.ejecutarFuncion("obtenerSaldoCajaHoy");

        // Mostrar el resultado en el JLabel
        if (saldo != null) {
            label_dinero_caja.setText("$" + saldo);
        } else {
            label_dinero_caja.setText("Error al obtener el saldo.");
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Panel_principal = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        label_cajero = new javax.swing.JLabel();
        label_fecha_hora = new javax.swing.JLabel();
        panel_cerrar = new javax.swing.JPanel();
        label_cerrar = new javax.swing.JLabel();
        label_empleado = new javax.swing.JLabel();
        txt_empleado = new javax.swing.JTextField();
        label_contrasena = new javax.swing.JLabel();
        txt_contrasena = new javax.swing.JPasswordField();
        separador_empleado = new javax.swing.JSeparator();
        boton_autorizar = new javax.swing.JButton();
        separador_contrasena = new javax.swing.JSeparator();
        jComboBoxRetiros = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        label_dinero_caja = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setUndecorated(true);

        Panel_principal.setBackground(new java.awt.Color(255, 255, 255));
        Panel_principal.setPreferredSize(new java.awt.Dimension(550, 320));
        Panel_principal.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 135, 50));

        label_cajero.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 12)); // NOI18N
        label_cajero.setText("Cajero: cargando...");

        label_fecha_hora.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 12)); // NOI18N
        label_fecha_hora.setText("Fecha: cargando...   Hora: cargando...");

        panel_cerrar.setBackground(new java.awt.Color(255, 135, 50));

        label_cerrar.setFont(new java.awt.Font("Microsoft YaHei UI", 0, 16)); // NOI18N
        label_cerrar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label_cerrar.setText("X");
        label_cerrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                label_cerrarMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                label_cerrarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                label_cerrarMouseExited(evt);
            }
        });

        javax.swing.GroupLayout panel_cerrarLayout = new javax.swing.GroupLayout(panel_cerrar);
        panel_cerrar.setLayout(panel_cerrarLayout);
        panel_cerrarLayout.setHorizontalGroup(
            panel_cerrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(label_cerrar, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
        );
        panel_cerrarLayout.setVerticalGroup(
            panel_cerrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(label_cerrar, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addComponent(panel_cerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 237, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(label_cajero)
                    .addComponent(label_fecha_hora))
                .addGap(175, 175, 175))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(panel_cerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGap(0, 17, Short.MAX_VALUE)
                        .addComponent(label_cajero)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(label_fecha_hora)))
                .addContainerGap())
        );

        Panel_principal.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 670, -1));

        label_empleado.setFont(new java.awt.Font("Microsoft YaHei UI", 0, 14)); // NOI18N
        label_empleado.setText("Gerente/Encargado:");
        Panel_principal.add(label_empleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, -1, -1));

        txt_empleado.setFont(new java.awt.Font("Microsoft YaHei UI", 0, 14)); // NOI18N
        txt_empleado.setForeground(new java.awt.Color(204, 204, 204));
        txt_empleado.setText("Ingrese su número de empleado ...");
        txt_empleado.setBorder(null);
        txt_empleado.setPreferredSize(new java.awt.Dimension(300, 25));
        txt_empleado.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txt_empleadoFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_empleadoFocusLost(evt);
            }
        });
        txt_empleado.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txt_empleadoMousePressed(evt);
            }
        });
        txt_empleado.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txt_empleadoKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txt_empleadoKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_empleadoKeyTyped(evt);
            }
        });
        Panel_principal.add(txt_empleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, 320, -1));

        label_contrasena.setFont(new java.awt.Font("Microsoft YaHei UI", 0, 14)); // NOI18N
        label_contrasena.setText("Contraseña:");
        Panel_principal.add(label_contrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, -1, -1));

        txt_contrasena.setFont(new java.awt.Font("Microsoft YaHei UI", 0, 14)); // NOI18N
        txt_contrasena.setForeground(new java.awt.Color(204, 204, 204));
        txt_contrasena.setText("*************");
        txt_contrasena.setBorder(null);
        txt_contrasena.setPreferredSize(new java.awt.Dimension(50, 16));
        txt_contrasena.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txt_contrasenaFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_contrasenaFocusLost(evt);
            }
        });
        txt_contrasena.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txt_contrasenaMousePressed(evt);
            }
        });
        txt_contrasena.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txt_contrasenaKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_contrasenaKeyTyped(evt);
            }
        });
        Panel_principal.add(txt_contrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, 320, -1));

        separador_empleado.setBackground(new java.awt.Color(0, 0, 0));
        separador_empleado.setPreferredSize(new java.awt.Dimension(300, 25));
        Panel_principal.add(separador_empleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, 320, 10));

        boton_autorizar.setBackground(new java.awt.Color(248, 174, 43));
        boton_autorizar.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 14)); // NOI18N
        boton_autorizar.setForeground(new java.awt.Color(255, 255, 255));
        boton_autorizar.setText("Autorizar Retiro");
        boton_autorizar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        boton_autorizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                boton_autorizarActionPerformed(evt);
            }
        });
        Panel_principal.add(boton_autorizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 295, 170, -1));

        separador_contrasena.setBackground(new java.awt.Color(0, 0, 0));
        separador_contrasena.setPreferredSize(new java.awt.Dimension(300, 25));
        Panel_principal.add(separador_contrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, 320, 10));

        jComboBoxRetiros.setBackground(new java.awt.Color(248, 174, 43));
        jComboBoxRetiros.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jComboBoxRetiros.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Retirar dinero", "Retirar fondo" }));
        jComboBoxRetiros.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jComboBoxRetirosMouseExited(evt);
            }
        });
        Panel_principal.add(jComboBoxRetiros, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 75, -1, -1));

        jLabel2.setFont(new java.awt.Font("Microsoft YaHei UI", 0, 14)); // NOI18N
        jLabel2.setText("Se necesita autorización por parte del genrente o encargado");
        Panel_principal.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, -1, -1));

        label_dinero_caja.setFont(new java.awt.Font("Microsoft YaHei UI", 0, 12)); // NOI18N
        label_dinero_caja.setText("cargando...");
        Panel_principal.add(label_dinero_caja, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 80, -1, -1));

        jLabel4.setFont(new java.awt.Font("Microsoft YaHei UI", 0, 12)); // NOI18N
        jLabel4.setText("Dinero en caja:");
        Panel_principal.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 80, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(Panel_principal, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Panel_principal, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    
    
    private void txt_empleadoFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_empleadoFocusGained
        if(txt_empleado.getText().equals("Ingrese su número de empleado ...")){
            txt_empleado.setText("");
            txt_empleado.setForeground(Color.black);
        }
    }//GEN-LAST:event_txt_empleadoFocusGained

    private void txt_empleadoFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_empleadoFocusLost
        if(txt_empleado.getText().isEmpty()){
            txt_empleado.setText("Ingrese su número de empleado ...");
            txt_empleado.setForeground(Color.gray);
        }
    }//GEN-LAST:event_txt_empleadoFocusLost

    private void txt_empleadoMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txt_empleadoMousePressed
        if(txt_empleado.getText().equals("Ingrese su número de empleado ....")){
            txt_empleado.setText("");
            txt_empleado.setForeground(Color.black);
        }
    }//GEN-LAST:event_txt_empleadoMousePressed

    private void txt_empleadoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_empleadoKeyPressed
        validar.aceptar_delete_backspace(evt); 
        validar.bloquear_pegado(evt);
    }//GEN-LAST:event_txt_empleadoKeyPressed

    private void txt_empleadoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_empleadoKeyTyped
        validar.cancela_mas_de_un_cero(evt, txt_empleado);
        validar.validar_caracteres(evt, "0123456789");
        validar.validar_longitud_maxima(evt, txt_empleado, 6);
    }//GEN-LAST:event_txt_empleadoKeyTyped

    private void txt_contrasenaMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txt_contrasenaMousePressed
        if(txt_contrasena.getPassword().equals("*************")){
            txt_contrasena.setText("");
            txt_contrasena.setForeground(Color.black);
        }
    }//GEN-LAST:event_txt_contrasenaMousePressed

    private void txt_contrasenaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_contrasenaKeyPressed
        validar.aceptar_delete_backspace(evt);
        validar.bloquear_pegado(evt);
    }//GEN-LAST:event_txt_contrasenaKeyPressed

    private void txt_contrasenaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_contrasenaKeyTyped
        validar.validar_caracteres(evt, "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%^&()_+={}[]|\\\\:;'<>.,?/\\`~");
        validar.validar_longitud_maxima(evt, txt_contrasena, 20);
    }//GEN-LAST:event_txt_contrasenaKeyTyped

    private void boton_autorizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton_autorizarActionPerformed
        String usuario = txt_empleado.getText().trim();
        String clave = new String(txt_contrasena.getPassword());
        Empleado responsable = new EmpleadoControlador().verificarCredenciales(usuario, clave);
        if (!EmpleadoControlador.puedeAutorizar(responsable)) {
            JOptionPane.showMessageDialog(this, "Autorización fallida.");
            return;
        }

        int idResponsable = Integer.parseInt(responsable.getId_empleado());
        int idCajero = Integer.parseInt(empleado.getId_empleado());
        String nombreResponsable = responsable.getNombre() + " " + responsable.getApellido_paterno()
                + " " + responsable.getApellido_materno();
        String nombreCajero = empleado.getNombre() + " " + empleado.getApellido_paterno()
                + " " + empleado.getApellido_materno();
        boolean retiroAutomatico = jComboBoxRetiros.getSelectedIndex() == 0;
        boolean registrado = retiroAutomatico
                ? conexion.registrarRetiroAutomatico(idResponsable, nombreResponsable, idCajero, nombreCajero)
                : conexion.procesarRetiroFondoDia(idResponsable, nombreResponsable, idCajero, nombreCajero);

        if (!registrado) {
            JOptionPane.showMessageDialog(this, "No se registró el retiro. Revisa el saldo y el fondo disponible.");
            return;
        }

        String aviso = conexion.getAvisoComprobante();
        JOptionPane.showMessageDialog(this, aviso.isEmpty() ? "Retiro registrado." : "Retiro registrado. " + aviso);
        dispose();
    }//GEN-LAST:event_boton_autorizarActionPerformed
    
    
    private void txt_contrasenaFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_contrasenaFocusGained
        if(String.valueOf(txt_contrasena.getPassword()).equals("*************")){
            txt_contrasena.setText("");
            txt_contrasena.setForeground(Color.black);
        }
    }//GEN-LAST:event_txt_contrasenaFocusGained

    private void txt_contrasenaFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_contrasenaFocusLost
        if(String.valueOf(txt_contrasena.getPassword()).isEmpty()){
            txt_contrasena.setText("*************");
            txt_contrasena.setForeground(Color.gray);
        }
    }//GEN-LAST:event_txt_contrasenaFocusLost

    private void txt_empleadoKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_empleadoKeyReleased
        validar.eliminar_ceros_iniciales(evt, txt_empleado);
    }//GEN-LAST:event_txt_empleadoKeyReleased

    private void label_cerrarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_label_cerrarMouseClicked

        this.dispose();
        pvd2e.setVisible(true);
        pvd2e.setEnabled(true);
        
        
    }//GEN-LAST:event_label_cerrarMouseClicked

    private void label_cerrarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_label_cerrarMouseEntered
        panel_cerrar.setBackground(Color.red);
        label_cerrar.setForeground(Color.white);
    }//GEN-LAST:event_label_cerrarMouseEntered

    private void label_cerrarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_label_cerrarMouseExited
        panel_cerrar.setBackground(new Color(255,135,50));
        label_cerrar.setForeground(Color.black);
    }//GEN-LAST:event_label_cerrarMouseExited

    private void jComboBoxRetirosMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jComboBoxRetirosMouseExited
        jComboBoxRetiros.setBackground(new Color(248,174,43));
    }//GEN-LAST:event_jComboBoxRetirosMouseExited

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Panel_principal;
    private javax.swing.JButton boton_autorizar;
    private javax.swing.JComboBox<String> jComboBoxRetiros;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel label_cajero;
    private javax.swing.JLabel label_cerrar;
    private javax.swing.JLabel label_contrasena;
    private javax.swing.JLabel label_dinero_caja;
    private javax.swing.JLabel label_empleado;
    private javax.swing.JLabel label_fecha_hora;
    private javax.swing.JPanel panel_cerrar;
    private javax.swing.JSeparator separador_contrasena;
    private javax.swing.JSeparator separador_empleado;
    private javax.swing.JPasswordField txt_contrasena;
    private javax.swing.JTextField txt_empleado;
    // End of variables declaration//GEN-END:variables
}
