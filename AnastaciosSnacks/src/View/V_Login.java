//@author Tikroo
package View;
import Control.EmpleadoControlador;
import Control.PasswordUtils;
import Control.ValidarEntradasTextField;
import Model.ConexionBaseDatos;
import Model.Empleado;
import java.awt.Color;
import javax.swing.JOptionPane;
public class V_Login extends javax.swing.JFrame {
    ValidarEntradasTextField validar;
    private EmpleadoControlador empleadito;
    private int xMouse;
    private int yMouse;
    //SETTER
    public void setxMouse(int xMouse) {this.xMouse = xMouse;}
    public void setyMouse(int yMouse) {this.yMouse = yMouse;}
    //GETTER
    public int getxMouse() {return xMouse;}
    public int getyMouse() {return yMouse;}
    public V_Login() {
        initComponents();
        panel_entrar.requestFocusInWindow();
        validar = new ValidarEntradasTextField();
        empleadito = new EmpleadoControlador();
        //txt_empleado.setText("1");
        //txt_contrasena.setText("Anastacio_2821");
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bg = new javax.swing.JPanel();
        panel_izquierdo = new javax.swing.JPanel();
        logotipo = new javax.swing.JLabel();
        panel_cabecera = new javax.swing.JPanel();
        panel_cerrar = new javax.swing.JPanel();
        label_cerrar = new javax.swing.JLabel();
        label_iniciar_sesion = new javax.swing.JLabel();
        label_empleado = new javax.swing.JLabel();
        txt_empleado = new javax.swing.JTextField();
        separador_empleado = new javax.swing.JSeparator();
        label_contrasena = new javax.swing.JLabel();
        separador_contrasena = new javax.swing.JSeparator();
        txt_contrasena = new javax.swing.JPasswordField();
        panel_entrar = new javax.swing.JPanel();
        label_entrar = new javax.swing.JLabel();
        panel_hotdog = new javax.swing.JPanel();
        label_hotdog = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setLocationByPlatform(true);
        setMaximumSize(new java.awt.Dimension(800, 500));
        setMinimumSize(new java.awt.Dimension(800, 500));
        setUndecorated(true);

        bg.setBackground(new java.awt.Color(255, 255, 255));
        bg.setMaximumSize(new java.awt.Dimension(800, 500));
        bg.setPreferredSize(new java.awt.Dimension(800, 500));
        bg.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panel_izquierdo.setBackground(new java.awt.Color(255, 153, 0));
        panel_izquierdo.setAlignmentX(0.0F);
        panel_izquierdo.setAlignmentY(0.0F);
        panel_izquierdo.setPreferredSize(new java.awt.Dimension(200, 200));

        logotipo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/LogotipoAnakinSnacks.jpg"))); // NOI18N

        javax.swing.GroupLayout panel_izquierdoLayout = new javax.swing.GroupLayout(panel_izquierdo);
        panel_izquierdo.setLayout(panel_izquierdoLayout);
        panel_izquierdoLayout.setHorizontalGroup(
            panel_izquierdoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_izquierdoLayout.createSequentialGroup()
                .addComponent(logotipo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panel_izquierdoLayout.setVerticalGroup(
            panel_izquierdoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_izquierdoLayout.createSequentialGroup()
                .addComponent(logotipo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        bg.add(panel_izquierdo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 200, 200));

        panel_cabecera.setBackground(new java.awt.Color(255, 255, 255));
        panel_cabecera.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                panel_cabeceraMouseDragged(evt);
            }
        });
        panel_cabecera.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                panel_cabeceraMousePressed(evt);
            }
        });

        panel_cerrar.setBackground(new java.awt.Color(255, 255, 255));
        panel_cerrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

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
            .addComponent(label_cerrar, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
        );
        panel_cerrarLayout.setVerticalGroup(
            panel_cerrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(label_cerrar, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout panel_cabeceraLayout = new javax.swing.GroupLayout(panel_cabecera);
        panel_cabecera.setLayout(panel_cabeceraLayout);
        panel_cabeceraLayout.setHorizontalGroup(
            panel_cabeceraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_cabeceraLayout.createSequentialGroup()
                .addGap(0, 750, Short.MAX_VALUE)
                .addComponent(panel_cerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        panel_cabeceraLayout.setVerticalGroup(
            panel_cabeceraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel_cerrar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        bg.add(panel_cabecera, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 800, 50));

        label_iniciar_sesion.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 28)); // NOI18N
        label_iniciar_sesion.setText("Iniciar Sesión");
        bg.add(label_iniciar_sesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 60, -1, -1));

        label_empleado.setFont(new java.awt.Font("Microsoft YaHei UI", 0, 26)); // NOI18N
        label_empleado.setText("Empleado:");
        bg.add(label_empleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 160, -1, -1));

        txt_empleado.setFont(new java.awt.Font("Microsoft YaHei UI", 0, 18)); // NOI18N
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
        bg.add(txt_empleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 200, 500, -1));

        separador_empleado.setBackground(new java.awt.Color(0, 0, 0));
        separador_empleado.setPreferredSize(new java.awt.Dimension(300, 25));
        bg.add(separador_empleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 225, 500, 10));

        label_contrasena.setFont(new java.awt.Font("Microsoft YaHei UI", 0, 26)); // NOI18N
        label_contrasena.setText("Contraseña:");
        bg.add(label_contrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 250, -1, -1));

        separador_contrasena.setBackground(new java.awt.Color(0, 0, 0));
        separador_contrasena.setPreferredSize(new java.awt.Dimension(300, 25));
        bg.add(separador_contrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 310, 500, 10));

        txt_contrasena.setFont(new java.awt.Font("Microsoft YaHei UI", 0, 18)); // NOI18N
        txt_contrasena.setForeground(new java.awt.Color(204, 204, 204));
        txt_contrasena.setText("*************");
        txt_contrasena.setBorder(null);
        txt_contrasena.setPreferredSize(new java.awt.Dimension(50, 16));
        txt_contrasena.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txt_contrasenaMousePressed(evt);
            }
        });
        txt_contrasena.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_contrasenaActionPerformed(evt);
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
        bg.add(txt_contrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 290, 500, -1));

        panel_entrar.setBackground(new java.awt.Color(248, 174, 43));
        panel_entrar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        panel_entrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                panel_entrarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                panel_entrarMouseExited(evt);
            }
        });

        label_entrar.setBackground(new java.awt.Color(0, 0, 0));
        label_entrar.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 16)); // NOI18N
        label_entrar.setForeground(new java.awt.Color(255, 255, 255));
        label_entrar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label_entrar.setText("Entrar");
        label_entrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        label_entrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                label_entrarMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout panel_entrarLayout = new javax.swing.GroupLayout(panel_entrar);
        panel_entrar.setLayout(panel_entrarLayout);
        panel_entrarLayout.setHorizontalGroup(
            panel_entrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_entrarLayout.createSequentialGroup()
                .addComponent(label_entrar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        panel_entrarLayout.setVerticalGroup(
            panel_entrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_entrarLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(label_entrar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        bg.add(panel_entrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 350, 150, 40));

        panel_hotdog.setBackground(new java.awt.Color(255, 255, 255));
        panel_hotdog.setAlignmentX(0.0F);
        panel_hotdog.setAlignmentY(0.0F);
        panel_hotdog.setPreferredSize(new java.awt.Dimension(200, 300));

        label_hotdog.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/FondoHotDog.jpeg"))); // NOI18N
        label_hotdog.setAlignmentY(0.0F);
        label_hotdog.setMaximumSize(new java.awt.Dimension(200, 300));
        label_hotdog.setMinimumSize(new java.awt.Dimension(200, 300));
        label_hotdog.setPreferredSize(new java.awt.Dimension(200, 300));

        javax.swing.GroupLayout panel_hotdogLayout = new javax.swing.GroupLayout(panel_hotdog);
        panel_hotdog.setLayout(panel_hotdogLayout);
        panel_hotdogLayout.setHorizontalGroup(
            panel_hotdogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_hotdogLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(label_hotdog, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        panel_hotdogLayout.setVerticalGroup(
            panel_hotdogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_hotdogLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(label_hotdog, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        bg.add(panel_hotdog, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 200, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    private void txt_contrasenaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_contrasenaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_contrasenaActionPerformed
    private void panel_cabeceraMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_cabeceraMousePressed
        setxMouse(evt.getX());
        setyMouse(evt.getY());
    }//GEN-LAST:event_panel_cabeceraMousePressed
    private void panel_cabeceraMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_cabeceraMouseDragged
        int x = evt.getXOnScreen();
        int y = evt.getYOnScreen();
        this.setLocation(x - getxMouse(), y - getyMouse());
    }//GEN-LAST:event_panel_cabeceraMouseDragged
    private void label_cerrarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_label_cerrarMouseClicked
        System.exit(0);
    }//GEN-LAST:event_label_cerrarMouseClicked
    private void label_cerrarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_label_cerrarMouseEntered
        panel_cerrar.setBackground(Color.red);
        label_cerrar.setForeground(Color.white);
    }//GEN-LAST:event_label_cerrarMouseEntered
    private void label_cerrarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_label_cerrarMouseExited
        panel_cerrar.setBackground(Color.white);
        label_cerrar.setForeground(Color.black);
    }//GEN-LAST:event_label_cerrarMouseExited
    private void panel_entrarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_entrarMouseEntered
        panel_entrar.setBackground(new java.awt.Color(255,156,66));
    }//GEN-LAST:event_panel_entrarMouseEntered
    private void panel_entrarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_entrarMouseExited
        panel_entrar.setBackground(new java.awt.Color(248,174,43));
    }//GEN-LAST:event_panel_entrarMouseExited
    private void txt_empleadoMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txt_empleadoMousePressed
        if(txt_empleado.getText().equals("Ingrese su número de empleado ...")){
            txt_empleado.setText("");
            txt_empleado.setForeground(Color.black);
        }
        if(String.valueOf(txt_contrasena.getPassword()).isEmpty()){
            txt_contrasena.setText("*************");
            txt_contrasena.setForeground(Color.gray);
        }
    }//GEN-LAST:event_txt_empleadoMousePressed
    private void txt_contrasenaMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txt_contrasenaMousePressed
        if(String.valueOf(txt_contrasena.getPassword()).equals("*************")){
            txt_contrasena.setText("");
            txt_contrasena.setForeground(Color.black);
        }
        if(txt_empleado.getText().isEmpty()){
            txt_empleado.setText("Ingrese su número de empleado ...");
            txt_empleado.setForeground(Color.gray);
        }
    }//GEN-LAST:event_txt_contrasenaMousePressed
    private void label_entrarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_label_entrarMouseClicked
        EmpleadoControlador empleadoControlador = new EmpleadoControlador();
    empleadoControlador.setUsuario(this.txt_empleado);
    empleadoControlador.setContra(this.txt_contrasena);

    String resultado = empleadoControlador.validarCampos();
    JOptionPane.showMessageDialog(this, resultado);

    if (resultado.equals("Inicio de sesión exitoso")) {
        Empleado empleado = empleadoControlador.verificarCredenciales(
            txt_empleado.getText().trim(),
            new String(txt_contrasena.getPassword())
        );

        if (empleado != null) {
            // Redirige a la siguiente ventana
            if(empleado.getTipo().equals("Gerente") || empleado.getTipo().equals("gerente") || empleado.getTipo().equals("Encargado") || empleado.getTipo().equals("encargado")){
                V_Principal v = new V_Principal(empleado);
                v.setVisible(true);
                this.setVisible(false);
            }else{
                V_Ingresar_Fondo v = new V_Ingresar_Fondo(empleado);
                v.setVisible(true);
                this.setVisible(false);
            }
            
        }
    }
    
    }//GEN-LAST:event_label_entrarMouseClicked

    private void txt_empleadoFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_empleadoFocusGained
        if(txt_empleado.getText().equals("Ingrese su número de empleado ...")){
            txt_empleado.setText("");
            txt_empleado.setForeground(Color.black);
        }
        if(String.valueOf(txt_contrasena.getPassword()).isEmpty()){
            txt_contrasena.setText("*************");
            txt_contrasena.setForeground(Color.gray);
        }
    }//GEN-LAST:event_txt_empleadoFocusGained

    private void txt_empleadoFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_empleadoFocusLost
        if(String.valueOf(txt_contrasena.getPassword()).equals("*************")){
            txt_contrasena.setText("");
            txt_contrasena.setForeground(Color.black);
        }
        if(txt_empleado.getText().isEmpty()){
            txt_empleado.setText("Ingrese su número de empleado ...");
            txt_empleado.setForeground(Color.gray);
        }
    }//GEN-LAST:event_txt_empleadoFocusLost

    private void txt_empleadoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_empleadoKeyTyped
        validar.cancela_mas_de_un_cero(evt, txt_empleado);
        validar.validar_caracteres(evt, "0123456789");
        validar.validar_longitud_maxima(evt, txt_empleado, 6);
    }//GEN-LAST:event_txt_empleadoKeyTyped

    private void txt_empleadoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_empleadoKeyPressed
        validar.aceptar_delete_backspace(evt); 
        validar.bloquear_pegado(evt);
    }//GEN-LAST:event_txt_empleadoKeyPressed

    private void txt_contrasenaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_contrasenaKeyPressed
        validar.aceptar_delete_backspace(evt); 
        validar.bloquear_pegado(evt);
    }//GEN-LAST:event_txt_contrasenaKeyPressed

    private void txt_contrasenaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_contrasenaKeyTyped
        validar.validar_caracteres(evt, "abcdefghijklmnñopqrstuvwxyzABCDEFGHIJKLMNÑOPQRSTUVWXYZ0123456789!@#$%^&()_+={}[]|\\\\:;'<>.,?/\\`~");
        validar.validar_longitud_maxima(evt, txt_contrasena, 20);
    }//GEN-LAST:event_txt_contrasenaKeyTyped

    private void txt_empleadoKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_empleadoKeyReleased
        validar.eliminar_ceros_iniciales(evt, txt_empleado);
    }//GEN-LAST:event_txt_empleadoKeyReleased

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bg;
    private javax.swing.JLabel label_cerrar;
    private javax.swing.JLabel label_contrasena;
    private javax.swing.JLabel label_empleado;
    private javax.swing.JLabel label_entrar;
    private javax.swing.JLabel label_hotdog;
    private javax.swing.JLabel label_iniciar_sesion;
    private javax.swing.JLabel logotipo;
    private javax.swing.JPanel panel_cabecera;
    private javax.swing.JPanel panel_cerrar;
    private javax.swing.JPanel panel_entrar;
    private javax.swing.JPanel panel_hotdog;
    private javax.swing.JPanel panel_izquierdo;
    private javax.swing.JSeparator separador_contrasena;
    private javax.swing.JSeparator separador_empleado;
    private javax.swing.JPasswordField txt_contrasena;
    private javax.swing.JTextField txt_empleado;
    // End of variables declaration//GEN-END:variables
}
