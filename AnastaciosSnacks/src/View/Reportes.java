
package View;

import Model.Empleado;
public class Reportes extends javax.swing.JFrame {
    private FiltrosReportes comprita;
    private RendimientoEmpleados rendi;
    private FiltrosReportesCompras repor;
    private Empleado empleado;
    public Reportes(Empleado empleadito) {
        initComponents();
        this.empleado=empleadito;
        if(empleado != null){
            repor = new FiltrosReportesCompras(empleado, this);
            panelPrincipal.add(fondo, "Panel 1");
            panelPrincipal.add(repor, "Panel 2");
            fondo.setVisible(true);
            repor.setVisible(false);
        }
        if(empleado != null){
            comprita = new FiltrosReportes(empleado, this);
            panelPrincipal.add(fondo, "Panel 1");
            panelPrincipal.add(comprita, "Panel 2");
            fondo.setVisible(true);
            comprita.setVisible(false);
        }
        if(empleado != null){
            rendi = new RendimientoEmpleados(empleado, this);
            panelPrincipal.add(fondo, "Panel 1");
            panelPrincipal.add(rendi, "Panel 2");
            fondo.setVisible(true);
            rendi.setVisible(false);
        }
        MainAnastaciosSnacks.noCerrar(this);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bordeDerec = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        panelPrincipal = new javax.swing.JPanel();
        fondo = new javax.swing.JPanel();
        reporVenta = new javax.swing.JButton();
        reporCompra = new javax.swing.JButton();
        desempeno = new javax.swing.JButton();
        estadisticas = new javax.swing.JButton();
        botonAtras = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        bordeIzq = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1366, 768));
        setUndecorated(true);

        bordeDerec.setBackground(new java.awt.Color(255, 102, 0));
        bordeDerec.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/FondoCompleto.jpg"))); // NOI18N
        jLabel2.setText("jLabel1");
        bordeDerec.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 180, 510));

        panelPrincipal.setMaximumSize(new java.awt.Dimension(994, 768));
        panelPrincipal.setMinimumSize(new java.awt.Dimension(994, 768));
        panelPrincipal.setPreferredSize(new java.awt.Dimension(994, 768));

        fondo.setBackground(new java.awt.Color(255, 255, 255));
        fondo.setMaximumSize(new java.awt.Dimension(994, 768));
        fondo.setMinimumSize(new java.awt.Dimension(994, 768));
        fondo.setPreferredSize(new java.awt.Dimension(994, 768));
        fondo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        reporVenta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/DALL·E 2024-12-05 02.32.17 - Create a vibrant and colorful icon representing sales reports. The icon should feature a dynamic bar graph with multicolored ascending bars (red, blue.jpg"))); // NOI18N
        reporVenta.setText("Reportes de Venta");
        reporVenta.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED, new java.awt.Color(255, 51, 0), new java.awt.Color(255, 255, 0)));
        reporVenta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                reporVentaMouseClicked(evt);
            }
        });
        fondo.add(reporVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 460, 220, 110));

        reporCompra.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/DALL·E 2024-12-05 02.32.41 - Create a vibrant and colorful icon representing purchase reports. The icon should include a shopping cart or bag as the central element, along with a .jpg"))); // NOI18N
        reporCompra.setText("Reportes de Compras");
        reporCompra.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED, new java.awt.Color(255, 51, 0), new java.awt.Color(255, 255, 0)));
        reporCompra.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                reporCompraMouseClicked(evt);
            }
        });
        fondo.add(reporCompra, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 130, 240, 110));

        desempeno.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Designer (7).png"))); // NOI18N
        desempeno.setText("Desempeño de Empleados");
        desempeno.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED, new java.awt.Color(255, 51, 0), new java.awt.Color(255, 255, 0)));
        desempeno.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                desempenoMouseClicked(evt);
            }
        });
        desempeno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                desempenoActionPerformed(evt);
            }
        });
        fondo.add(desempeno, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 130, 270, 110));

        estadisticas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Designer (8).png"))); // NOI18N
        estadisticas.setText("Estadisticas");
        estadisticas.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED, new java.awt.Color(255, 102, 0), new java.awt.Color(255, 255, 0)));
        estadisticas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                estadisticasMouseClicked(evt);
            }
        });
        estadisticas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                estadisticasActionPerformed(evt);
            }
        });
        fondo.add(estadisticas, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 450, 210, 120));

        botonAtras.setBackground(new java.awt.Color(248, 174, 43));
        botonAtras.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 14)); // NOI18N
        botonAtras.setForeground(new java.awt.Color(255, 255, 255));
        botonAtras.setText("Atras");
        botonAtras.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        botonAtras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAtrasActionPerformed(evt);
            }
        });
        fondo.add(botonAtras, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 660, 120, 30));

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/reports2.jpg"))); // NOI18N
        jButton1.setText("Reimpresion deTickets");
        jButton1.setToolTipText("");
        jButton1.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(255, 102, 0), new java.awt.Color(255, 153, 0)));
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });
        fondo.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 320, 250, 80));

        javax.swing.GroupLayout panelPrincipalLayout = new javax.swing.GroupLayout(panelPrincipal);
        panelPrincipal.setLayout(panelPrincipalLayout);
        panelPrincipalLayout.setHorizontalGroup(
            panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(fondo, javax.swing.GroupLayout.PREFERRED_SIZE, 994, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelPrincipalLayout.setVerticalGroup(
            panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(fondo, javax.swing.GroupLayout.PREFERRED_SIZE, 768, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        bordeIzq.setBackground(new java.awt.Color(255, 102, 0));
        bordeIzq.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/FondoCompleto.jpg"))); // NOI18N
        jLabel1.setText("jLabel1");
        bordeIzq.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 190, 510));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(bordeDerec, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(bordeIzq, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bordeIzq, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(bordeDerec, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(panelPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void estadisticasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_estadisticasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_estadisticasActionPerformed

    private void reporVentaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reporVentaMouseClicked
      if (empleado != null) {
           
        fondo.setVisible(false);   // Oculta el panel inicial
        comprita.setVisible(true);   // Muestra el segundo panel
        comprita.setSize(994, 768);
        comprita.setLocation(0, 0);
        panelPrincipal.revalidate();
        panelPrincipal.repaint();
      }
    }//GEN-LAST:event_reporVentaMouseClicked

    private void reporCompraMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reporCompraMouseClicked
       if (empleado != null) {
           
        fondo.setVisible(false);   // Oculta el panel inicial
        repor.setVisible(true);   // Muestra el segundo panel
        repor.setSize(994, 768);
        repor.setLocation(0, 0);
        panelPrincipal.revalidate();
        panelPrincipal.repaint();
        
        // Limpiar cualquier contenido previo en el panel 'fondo'
        /*fondo.removeAll();
        
        // Crear el nuevo panel con filtros de reportes
        

        // Colocarlo en las coordenadas adecuadas
        fondo.add(repor, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 0, fondo.getWidth(), fondo.getHeight()));

        // Actualizar la vista
        fondo.revalidate();
        fondo.repaint();*/
        }
    }//GEN-LAST:event_reporCompraMouseClicked

    private void desempenoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_desempenoMouseClicked
        if (empleado != null) {
           
        fondo.setVisible(false);   // Oculta el panel inicial
        rendi.setVisible(true);   // Muestra el segundo panel
        rendi.setSize(994, 768);
        rendi.setLocation(0, 0);
        panelPrincipal.revalidate();
        panelPrincipal.repaint();
      }
    }//GEN-LAST:event_desempenoMouseClicked

    private void estadisticasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_estadisticasMouseClicked
        if (empleado != null) {
            Graficos zy = new Graficos(empleado, this); 
            this.setVisible(false);
            zy.setVisible(true);
            
        }
    }//GEN-LAST:event_estadisticasMouseClicked

    private void botonAtrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAtrasActionPerformed
        if (empleado != null) {
            V_Principal zy = new V_Principal(empleado); 
            this.setVisible(false);
            zy.setVisible(true);
        }
    }//GEN-LAST:event_botonAtrasActionPerformed

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
        ReimpresionTickets re=new ReimpresionTickets(empleado);
        this.dispose();
        re.setVisible(true);
    }//GEN-LAST:event_jButton1MouseClicked

    private void desempenoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_desempenoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_desempenoActionPerformed

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bordeDerec;
    private javax.swing.JPanel bordeIzq;
    private javax.swing.JButton botonAtras;
    private javax.swing.JButton desempeno;
    private javax.swing.JButton estadisticas;
    public javax.swing.JPanel fondo;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    public javax.swing.JPanel panelPrincipal;
    private javax.swing.JButton reporCompra;
    private javax.swing.JButton reporVenta;
    // End of variables declaration//GEN-END:variables
}
