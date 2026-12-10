package View;
import Control.ValidarEntradasTextField;
import Model.ConexionBaseDatos;
import Model.Empleado;
import com.toedter.calendar.JDateChooser;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.text.SimpleDateFormat;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.Timer;

public class InsercionDatos extends javax.swing.JFrame {
    public Empleado hi;
    public ConexionBaseDatos conexionBD;
    private Actualizar n= new Actualizar();
    public ValidarEntradasTextField val=new ValidarEntradasTextField();
    public ABCProductos abc;
    public String tipoEmpleado;
    JComboBox<String> permisos = new JComboBox<>();
    DefaultComboBoxModel<String> modelo= new DefaultComboBoxModel<>();
    JComboBox<String> tiposEmpleado = new JComboBox<>(modelo);//<>(); 
    
    public InsercionDatos(Empleado Empleadito, String tabla, ABCProductos abc) {
        initComponents();
        this.tipoEmpleado="";
        permisos.addItem("Si");permisos.addItem("No");
        modelo.addElement("Cajero");modelo.addElement("Encargado");modelo.addElement("Gerente");
        this.conexionBD = new ConexionBaseDatos();
        tiposEmpleado.setSelectedIndex(0);
        permisos.setEnabled(false);  // Deshabilitar permisos para Cajero
        permisos.setSelectedIndex(1); // "No permisos"
        this.hi = Empleadito;
        if (this.hi == null) {
            throw new IllegalArgumentException("El empleado no puede ser nulo.");
        }
        this.abc = abc;
        // Inicialización y configuración de paneles
        base = new JPanel();
        base.setLayout(null); // Layout nulo para posicionar los componentes manualmente
        base.setSize(1366, 768);
        
        contenedor = new JPanel();
        contenedor.setLayout(null);
        contenedor.setBounds(0, 100, 1366, 682);

        // Crear los JLabels para los bordes
        //bordeder = new JLabel();
        bordeder.setLayout(null);
        bordeder.setBounds(-5, 100, 230, 718); 

        //bordeizq = new JLabel();
        bordeizq.setLayout(null);
        bordeizq.setBounds(1129, 100, 220, 718);
        base.add(bordeder);  // Añadir borde derecho
        base.add(bordeizq);
        base.add(contenedor);// Añadir borde izquierdo

        // Configuración de la ventana principal
        this.setContentPane(base);
        this.setSize(1366, 768);
        configurarCabecera();
        LlenarVentana(tabla);
        base.revalidate();
        base.repaint();
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
        

        MainAnastaciosSnacks.noCerrar(this);
    }

    private void configurarCabecera() {
        // Panel cabecera
        JPanel cabecera = new JPanel();
        cabecera.setLayout(null); 
        cabecera.setBackground(new Color(255, 102, 0)); 
        cabecera.setBounds(0, 0, 1366, 100);

        

        
        // Label del cajero
        JLabel label_cajero = new JLabel();
        label_cajero.setText("Cajero: " + hi.getNombre() + " " + hi.getApellido_paterno() + " " + hi.getApellido_materno());
        label_cajero.setFont(new Font("Arial", Font.BOLD, 16)); 
        label_cajero.setBounds(1000, 30, 300, 30);

        // Label de la fecha y hora
        JLabel label_fecha_hora = new JLabel();
        label_fecha_hora.setFont(new Font("Arial", Font.PLAIN, 14)); 
        label_fecha_hora.setOpaque(true);
        label_fecha_hora.setBackground(new Color(255, 102, 0)); 
        label_fecha_hora.setForeground(Color.BLACK); 
        label_fecha_hora.setBounds(1000, 60, 300, 30); 

        // Timer para actualizar la hora cada segundo
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String fechaHoraActual = "Fecha: " + new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new java.util.Date());
                label_fecha_hora.setText(fechaHoraActual);
            }
        });
        timer.start();

        cabecera.add(label_cajero);
        cabecera.add(label_fecha_hora);
        this.add(cabecera);
    }
        
  public void LlenarVentana(String tabla){  
      JButton atras=new JButton();atras.setText("Atras"); atras.setLayout(null);
      atras.setBackground(new Color(248,174,43));atras.setBounds(230, 10, 120, 30);
      atras.setFont(new Font("Arias",Font.PLAIN,14));
                atras.addActionListener(e -> {
                    if (hi != null) {
                        String a=atras.getText();
                        ABCProductos abcc= new ABCProductos(hi); 
                        abcc.actualizarTabla();   
                        abcc.TextField_Busqueda.setText("");
                        abcc.TextField_Busqueda.repaint();
                        abcc.setVisible(true);
                        this.setVisible(false);

                    }
                });
                contenedor.add(atras);
        switch(tabla){
            
            case("Productos"):
                

                botonAtras = new javax.swing.JButton();

                botonAtras.setBackground(new java.awt.Color(248, 174, 43));

                botonAtras.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 14)); // NOI18N

                botonAtras.setForeground(new java.awt.Color(255, 255, 255));

                botonAtras.setText("Atras");

                botonAtras.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

                cabecera.add(botonAtras, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, 120, 30));
                this.revalidate();
                JLabel label=new JLabel("Nombre:");
                label.setBounds(450, 50, 200, 30);
                label.setFont(new Font("Arial", Font.PLAIN, 14));
                
                JTextField nombre = new JTextField("Ingrese nombre del producto aquí...");
                nombre.setForeground(Color.GRAY);
                nombre.setBounds(600, 50, 300, 30);
                nombre.setFont(new Font("Arial", Font.PLAIN, 14));
                n.configurarnombreP(nombre, true);
                nombre.setBackground(Color.WHITE);
                nombre.setForeground(Color.GRAY);
                
                nombre.addFocusListener(new FocusAdapter() {
                        @Override
                        public void focusGained(FocusEvent e) {
                        if (nombre.getText().equals("Ingrese nombre del producto aquí...")) {
                            nombre.setText(""); // Limpiar texto
                            nombre.setForeground(Color.BLACK); // Cambiar color del texto
                        }
                    }
                        public void focusLost(FocusEvent e) {
                            // Al perder el foco, si el texto está vacío, restaura el placeholder
                            if (nombre.getText().isEmpty()) {
                                nombre.setText("Ingrese nombre del producto aquí...");
                                nombre.setForeground(Color.GRAY);
                                }
                            }  
                        private void nombreMousePressed(java.awt.event.MouseEvent evt) {                                    
                            if(nombre.getText().equals("Ingrese nombre del producto aquí...")){
                                nombre.setText("");
                                nombre.setForeground(Color.black);
                            }
                        } 
                        private void nombreKeyTyped(java.awt.event.KeyEvent evt) {                                
                            val.cancelarEspaciosSeguidos2(evt, nombre);
                            val.validar_caracteres(evt, " abcdefghijklmnñopqrstuvwxyzABCDEFGHIJKLMNÑOPQRSTUVWXYZ0123456789");
                            val.validar_longitud_maxima(evt, nombre, 30);
                        } 
                        private void nombreKeyReleased(java.awt.event.KeyEvent evt) {                                   
                            // TODO add your handling code here:
                        }
                        private void nombreKeyPressed(java.awt.event.KeyEvent evt) {                                  
                            val.aceptar_delete_backspace(evt); 
                            val.bloquear_pegado(evt);
                        } 
                        
                    });
                JLabel pe=new JLabel("Precio Empleado:");
                pe.setBounds(450, 135, 200, 30);
                pe.setFont(new Font("Arial", Font.PLAIN, 14));
                JTextField PrecioE = new JTextField("Ingrese precio del producto aquí...");n.configurarprecio(PrecioE, true);
                PrecioE.setForeground(Color.GRAY);
                PrecioE.setBounds(600, 135, 300, 30);
                PrecioE.setFont(new Font("Arial", Font.PLAIN, 14));
                
                PrecioE.setBackground(Color.WHITE);
                PrecioE.setForeground(Color.GRAY);
                PrecioE.addFocusListener(new FocusAdapter() {
                        @Override
                        public void focusGained(FocusEvent e) {
                        if (PrecioE.getText().equals("Ingrese precio del producto aquí...")) {
                            PrecioE.setText(""); // Limpiar texto
                            PrecioE.setForeground(Color.BLACK); // Cambiar color del texto
                        }
                    }
                        @Override
                        public void focusLost(FocusEvent e) {
                            // Al perder el foco, si el texto está vacío, restaura el placeholder
                            if (PrecioE.getText().isEmpty()) {
                                PrecioE.setText("Ingrese precio del producto aquí...");
                                PrecioE.setForeground(Color.GRAY);
                                }
                            } 
                        private void PrecioEMousePressed(java.awt.event.MouseEvent evt) {                                     
                            if(PrecioE.getText().equals("Ingrese precio del producto aquí...")){
                                PrecioE.setText("");
                                PrecioE.setForeground(Color.black);
                            }
                        } 
                        private void PrecioEKeyTyped(java.awt.event.KeyEvent evt) {                                 
        val.cancela_mas_de_un_cero(evt, PrecioE);
        val.validar_caracteres(evt, "0123456789");
        val.validar_longitud_maxima(evt, PrecioE, 4);
    }
                        private void PrecioEKeyReleased(java.awt.event.KeyEvent evt) {                                    
        val.eliminar_ceros_iniciales(evt, PrecioE);
    } 
                        private void PrecioEKeyPressed(java.awt.event.KeyEvent evt) {                                   
        val.aceptar_delete_backspace(evt); 
        val.bloquear_pegado(evt);
    }
                        
                        
                        });
                
                JLabel pi=new JLabel("Precio Invitado:");
                pi.setBounds(450, 205, 200, 30);
                pi.setFont(new Font("Arial", Font.PLAIN, 14));
                JTextField PrecioI = new JTextField("Ingrese precio del producto aquí...");n.configurarprecio(PrecioI, true);
                PrecioI.setForeground(Color.GRAY);
                PrecioI.setBounds(600, 205, 300, 30);
                PrecioI.setFont(new Font("Arial", Font.PLAIN, 14));
                
                PrecioI.setBackground(Color.WHITE);
                PrecioI.setForeground(Color.GRAY);
                PrecioI.addFocusListener(new FocusAdapter() {
                        @Override
                        public void focusGained(FocusEvent e) {
                        if (PrecioI.getText().equals("Ingrese precio del producto aquí...")) {
                            PrecioI.setText(""); // Limpiar texto
                            PrecioI.setForeground(Color.BLACK); // Cambiar color del texto
                        }
                    }
                        @Override
                        public void focusLost(FocusEvent e) {
                            // Al perder el foco, si el texto está vacío, restaura el placeholder
                            if (PrecioI.getText().isEmpty()) {
                                PrecioI.setText("Ingrese precio del producto aquí...");
                                PrecioI.setForeground(Color.GRAY);
                                }
                            }  
                        
                });
                
                JLabel stocky=new JLabel("Stock:");
                stocky.setBounds(450, 275, 200, 30);
                stocky.setFont(new Font("Arial", Font.PLAIN, 14));
                JTextField stock = new JTextField("Ingrese stock del producto aquí...");n.configurarStock(stock, true);
                stock.setForeground(Color.GRAY);
                stock.setBounds(600, 275, 300, 30);
                stock.setFont(new Font("Arial", Font.PLAIN, 14));
                
                stock.setBackground(Color.WHITE);
                stock.setForeground(Color.GRAY);
                stock.addFocusListener(new FocusAdapter() {
                        @Override
                        public void focusGained(FocusEvent e) {
                        if (stock.getText().equals("Ingrese stock del producto aquí...")) {
                            stock.setText(""); // Limpiar texto
                            stock.setForeground(Color.BLACK); // Cambiar color del texto
                        }
                    }
                        @Override
                        public void focusLost(FocusEvent e) {
                            // Al perder el foco, si el texto está vacío, restaura el placeholder
                            if (stock.getText().isEmpty()) {
                                stock.setText("Ingrese stock del producto aquí...");
                                stock.setForeground(Color.GRAY);
                                }
                            }    
                        });
                
                /*
                Date fechaCaducidadField = (Date) producto[5];
                dateChooser.setDateFormatString("dd/MM/yyyy");
                dateChooser.setDate(fechaCaducidadField);
                dateChooser.setBounds(500, 220, 200, 30);
                Contenedor.add(dateChooser);configurarFecha(dateChooser,true);
                dateField = ((JTextField) dateChooser.getDateEditor().getUiComponent());
                dateField.setFont(new Font("Arial", Font.BOLD, 14));
                dateField.setEditable(false); // Deshabilitar escritura manual
                dateField.setBackground(Color.WHITE);
                */
                JLabel fech=new JLabel("Fecha Caducidad:");
                fech.setBounds(450, 345, 200, 30);
                fech.setFont(new Font("Arial", Font.PLAIN, 14));
                JDateChooser fechita = new JDateChooser(); fechita.getDateEditor().getUiComponent().setFocusable(false);
                fechita.setDateFormatString("dd/MM/yyyy");
                fechita.setBounds(600,345, 200, 30);
                // Evento para manejar la selección de la fecha
                
                fechita.addPropertyChangeListener("date", evt -> {
                if (fechita.getDate() != null) {
                        val.esFechaValida(fechita);
                    }
                });
                
                
                JLabel cat=new JLabel("Categoria:");
                cat.setBounds(450, 415, 200, 30);
                cat.setFont(new Font("Arial", Font.PLAIN, 14));
                JTextField categoria = new JTextField("Ingrese categoria del producto aquí...");n.configurarcategoria(categoria, true);
                categoria.setForeground(Color.GRAY);
                categoria.setBounds(600, 415, 300, 30);
                categoria.setFont(new Font("Arial", Font.PLAIN, 14));
                
                categoria.setBackground(Color.WHITE);
                categoria.setForeground(Color.GRAY);
                categoria.addFocusListener(new FocusAdapter() {
                        @Override
                        public void focusGained(FocusEvent e) {
                        if (categoria.getText().equals("Ingrese categoria del producto aquí...")) {
                            categoria.setText(""); // Limpiar texto
                            categoria.setForeground(Color.BLACK); // Cambiar color del texto
                        }
                    }
                        @Override
                        public void focusLost(FocusEvent e) {
                            // Al perder el foco, si el texto está vacío, restaura el placeholder
                            if (categoria.getText().isEmpty()) {
                                categoria.setText("Ingrese categoria del producto aquí...");
                                categoria.setForeground(Color.GRAY);
                                }
                            }    
                        });
                 
                
                JButton insertar=new JButton();insertar.setText("Agregar Registro"); insertar.setLayout(null);insertar.setBounds(600, 500, 300, 30);
                
                
                insertar.setFont(new Font("Arias",Font.PLAIN,14));
                insertar.addActionListener(e -> {
                String a=nombre.getText();
                int d=Integer.parseInt(stock.getText());
                int c=Integer.parseInt(PrecioI.getText());
                int b=Integer.parseInt(PrecioE.getText());
                String r=categoria.getText();java.util.Date utilDate = fechita.getDate();
                java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
                InsertarProducte(a,b,c,d,sqlDate,r);
                nombre.setText("");fechita.setDate(utilDate);PrecioI.setText("");PrecioE.setText("");
                categoria.setText("");stock.setText("");
                });contenedor.add(fechita);contenedor.add(insertar);
                contenedor.add(label);contenedor.add(nombre);contenedor.add(pe);
                contenedor.add(pi);contenedor.add(stocky);contenedor.add(fech);contenedor.add(cat);
                contenedor.add(nombre);contenedor.add(PrecioE);contenedor.add(PrecioI);
                contenedor.add(stock);contenedor.add(categoria);
                contenedor.revalidate();
                contenedor.repaint();
            break;
            case("Clientes"):

            botonAtras = new javax.swing.JButton();

            botonAtras.setBackground(new java.awt.Color(248, 174, 43));

            botonAtras.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 14)); // NOI18N

            botonAtras.setForeground(new java.awt.Color(255, 255, 255));

            botonAtras.setText("Atras");

            botonAtras.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

            cabecera.add(botonAtras, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, 120, 30));
                JLabel nomb=new JLabel("Nombre:");
                nomb.setBounds(380, 100, 200, 30);
                nomb.setFont(new Font("Arial", Font.PLAIN, 14));
                JTextField nombreC = new JTextField("Ingrese nombre del cliente aquí...");
                n.configurarnombreC(nombreC, true);
                nombreC.setBounds(500, 100, 350, 30);
                nombreC.setFont(new Font("Arial", Font.PLAIN, 14));
                nombreC.setBackground(Color.WHITE);
                nombreC.setForeground(Color.GRAY);
                nombreC.addFocusListener(new FocusAdapter() {
                        @Override
                        public void focusGained(FocusEvent e) {
                        if (nombreC.getText().equals("Ingrese nombre del cliente aquí...")) {
                            nombreC.setText(""); // Limpiar texto
                            nombreC.setForeground(Color.BLACK); // Cambiar color del texto
                        }
                    }
                        @Override
                        public void focusLost(FocusEvent e) {
                            // Al perder el foco, si el texto está vacío, restaura el placeholder
                            if (nombreC.getText().isEmpty()) {
                                nombreC.setText("Ingrese nombre del cliente aquí...");
                                nombreC.setForeground(Color.GRAY);
                                }
                            }    
                        });
                JLabel apP=new JLabel("Apellido Paterno:");
                apP.setBounds(380, 200, 200, 30);
                apP.setFont(new Font("Arial", Font.PLAIN, 14));
                JTextField apPat = new JTextField("Ingrese apellido paterno del cliente aquí...");n.configurarAP(apPat, true);
                apPat.setBounds(500, 200, 400, 30);
                apPat.setFont(new Font("Arial", Font.PLAIN, 14));
                apPat.setBackground(Color.WHITE);
                apPat.setForeground(Color.GRAY);
                apPat.addFocusListener(new FocusAdapter() {
                        @Override
                        public void focusGained(FocusEvent e) {
                        if (apPat.getText().equals("Ingrese apellido paterno del cliente aquí...")) {
                            apPat.setText(""); // Limpiar texto
                            apPat.setForeground(Color.BLACK); // Cambiar color del texto
                        }
                    }
                        @Override
                        public void focusLost(FocusEvent e) {
                            // Al perder el foco, si el texto está vacío, restaura el placeholder
                            if (apPat.getText().isEmpty()) {
                                apPat.setText("Ingrese apellido paterno del cliente aquí...");
                                apPat.setForeground(Color.GRAY);
                                }
                            }    
                        });

                JLabel apM=new JLabel("Apellido Materno:");
                apM.setBounds(380, 300, 200, 30);
                apM.setFont(new Font("Arial", Font.PLAIN, 14));
                JTextField apMa = new JTextField("Ingrese pellido materno del cliente aquí...");n.configurarAP(apMa, true);
                apMa.setBounds(500, 300, 400, 30);
                apMa.setFont(new Font("Arial", Font.PLAIN, 14));
                apMa.setBackground(Color.WHITE);
                apMa.setForeground(Color.GRAY);
                apMa.addFocusListener(new FocusAdapter() {
                        @Override
                        public void focusGained(FocusEvent e) {
                        if (apMa.getText().equals("Ingrese pellido materno del cliente aquí...")) {
                            apMa.setText(""); // Limpiar texto
                            apMa.setForeground(Color.BLACK); // Cambiar color del texto
                        }
                    }
                        @Override
                        public void focusLost(FocusEvent e) {
                            // Al perder el foco, si el texto está vacío, restaura el placeholder
                            if (apMa.getText().isEmpty()) {
                                apMa.setText("Ingrese pellido materno del cliente aquí...");
                                apMa.setForeground(Color.GRAY);
                                }
                            }    
                        });
                JLabel ncel=new JLabel("Celular:");
                ncel.setBounds(380, 400, 200, 30);
                ncel.setFont(new Font("Arial", Font.PLAIN, 14));
                JTextField cel = new JTextField("Ingrese numero celular del cliente aquí...");n.configurarTelefono(cel, true);
                cel.setBounds(500, 400, 400, 30);
                cel.setFont(new Font("Arial", Font.PLAIN, 14));
                cel.setBackground(Color.WHITE);
                cel.setForeground(Color.GRAY);
                cel.addFocusListener(new FocusAdapter() {
                        @Override
                        public void focusGained(FocusEvent e) {
                        if (cel.getText().equals("Ingrese numero celular del cliente aquí...")) {
                            cel.setText(""); // Limpiar texto
                            cel.setForeground(Color.BLACK); // Cambiar color del texto
                        }
                    }
                        @Override
                        public void focusLost(FocusEvent e) {
                            // Al perder el foco, si el texto está vacío, restaura el placeholder
                            if (cel.getText().isEmpty()) {
                                cel.setText("Ingrese numero celular del cliente aquí...");
                                cel.setForeground(Color.GRAY);
                                }
                            }    
                });
                JLabel cor=new JLabel("Correo:");
                cor.setBounds(380, 500, 200, 30);
                cor.setFont(new Font("Arial", Font.PLAIN, 14));
                JTextField corre = new JTextField("Ingrese correo electronico del cliente aquí...");
                n.configurarCorreo(corre);
                corre.setBounds(500, 500, 400, 30);
                corre.setFont(new Font("Arial", Font.PLAIN, 14));
                corre.setBackground(Color.WHITE);
                corre.setForeground(Color.GRAY);
                corre.addFocusListener(new FocusAdapter() {
                        @Override
                        public void focusGained(FocusEvent e) {
                        if (corre.getText().equals("Ingrese correo electronico del cliente aquí...")) {
                            corre.setText(""); // Limpiar texto
                            corre.setForeground(Color.BLACK); // Cambiar color del texto
                        }
                    }
                        @Override
                        public void focusLost(FocusEvent e) {
                            // Al perder el foco, si el texto está vacío, restaura el placeholder
                            if (corre.getText().isEmpty()) {
                                corre.setText("Ingrese correo electronico del cliente aquí...");
                                corre.setForeground(Color.GRAY);
                                }
                            }    
                        });
                 JButton insertar1=new JButton();
                 insertar1.setText("Agregar Registro");
                 insertar1.setLayout(null);
                insertar1.setBounds(500, 550, 300, 30);
                insertar1.setFont(new Font("Arias",Font.PLAIN,14));
                insertar1.addActionListener(e -> {
                    String a = nombreC.getText().trim();
                    String d = apPat.getText().trim();
                    String c = apMa.getText().trim();
                    String b = cel.getText().trim();
                    String r = corre.getText().trim();

                    // Validación de campos
                    if (a.isEmpty() || a.equals("Ingrese nombre del cliente aquí...")) {
                        JOptionPane.showMessageDialog(null, "El campo 'Nombre' no puede estar vacío.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if (d.isEmpty() || d.equals("Ingrese apellido paterno del cliente aquí...")) {
                        JOptionPane.showMessageDialog(null, "El campo 'Apellido Paterno' no puede estar vacío.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if (c.isEmpty() || c.equals("Ingrese pellido materno del cliente aquí...")) {
                        JOptionPane.showMessageDialog(null, "El campo 'Apellido Materno' no puede estar vacío.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if (b.isEmpty() || b.equals("Ingrese numero celular del cliente aquí...")) {
                        JOptionPane.showMessageDialog(null, "El campo 'Celular' no puede estar vacío.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if (r.isEmpty() || r.equals("Ingrese correo electronico del cliente aquí...")) {
                        JOptionPane.showMessageDialog(null, "El campo 'Correo' no puede estar vacío.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    // Inserción si todas las validaciones son correctas
                    InsertarCliente(a, d, c, b, r);

                    // Restaurar los campos de texto
                    nombreC.setText("Ingrese nombre del cliente aquí...");
                    nombreC.setForeground(Color.GRAY);

                    apPat.setText("Ingrese apellido paterno del cliente aquí...");
                    apPat.setForeground(Color.GRAY);

                    apMa.setText("Ingrese pellido materno del cliente aquí...");
                    apMa.setForeground(Color.GRAY);

                    cel.setText("Ingrese numero celular del cliente aquí...");
                    cel.setForeground(Color.GRAY);

                    corre.setText("Ingrese correo electronico del cliente aquí...");
                    corre.setForeground(Color.GRAY);
                });
                
                
                contenedor.add(insertar1);
                contenedor.add(nomb);contenedor.add(apP);contenedor.add(apM);
                contenedor.add(cel);contenedor.add(corre);contenedor.add(nombreC);contenedor.add(apPat);
                contenedor.add(apMa);contenedor.add(ncel);contenedor.add(cor);
                contenedor.revalidate();
                contenedor.repaint();
            break;
        case("Proveedores"):

                botonAtras = new javax.swing.JButton();

                botonAtras.setBackground(new java.awt.Color(248, 174, 43));

                botonAtras.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 14)); // NOI18N

                botonAtras.setForeground(new java.awt.Color(255, 255, 255));

                botonAtras.setText("Atras");

                botonAtras.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

                cabecera.add(botonAtras, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, 120, 30));
                JLabel nombr=new JLabel("Nombre:");
                nombr.setBounds(380, 100, 200, 30);
                nombr.setFont(new Font("Arial", Font.PLAIN, 14));
                JTextField nombreee = new JTextField("Ingrese nombre del proveedor aquí...");n.configurarnombreC(nombreee, true);
                nombreee.setBounds(500, 100, 350, 30);
                nombreee.setFont(new Font("Arial", Font.PLAIN, 14));
                nombreee.setBackground(Color.WHITE);
                nombreee.setForeground(Color.GRAY);
                nombreee.addFocusListener(new FocusAdapter() {
                        @Override
                        public void focusGained(FocusEvent e) {
                        if (nombreee.getText().equals("Ingrese nombre del proveedor aquí...")) {
                            nombreee.setText(""); // Limpiar texto
                            nombreee.setForeground(Color.BLACK); // Cambiar color del texto
                        }
                    }
                        @Override
                        public void focusLost(FocusEvent e) {
                            // Al perder el foco, si el texto está vacío, restaura el placeholder
                            if (nombreee.getText().isEmpty()) {
                                nombreee.setText("Ingrese nombre del proveedor aquí...");
                                nombreee.setForeground(Color.GRAY);
                                }
                            }    
                        });
                JLabel ap=new JLabel("Apellido Paterno:");
                ap.setBounds(380, 200, 200, 30);
                ap.setFont(new Font("Arial", Font.PLAIN, 14));
                JTextField apt = new JTextField("Ingrese apellido paterno del proveedor aquí...");n.configurarAP(apt, true);
                apt.setBounds(500, 200, 400, 30);
                apt.setFont(new Font("Arial", Font.PLAIN, 14));
                apt.setBackground(Color.WHITE);
                apt.setForeground(Color.GRAY);
                apt.addFocusListener(new FocusAdapter() {
                        @Override
                        public void focusGained(FocusEvent e) {
                        if (apt.getText().equals("Ingrese apellido paterno del proveedor aquí...")) {
                            apt.setText(""); // Limpiar texto
                            apt.setForeground(Color.BLACK); // Cambiar color del texto
                        }
                    }
                        @Override
                        public void focusLost(FocusEvent e) {
                            // Al perder el foco, si el texto está vacío, restaura el placeholder
                            if (apt.getText().isEmpty()) {
                                apt.setText("Ingrese apellido paterno del proveedor aquí...");
                                apt.setForeground(Color.GRAY);
                                }
                            }    
                        });

                JLabel am=new JLabel("Apellido Materno:");
                am.setBounds(380, 300, 200, 30);
                am.setFont(new Font("Arial", Font.PLAIN, 14));
                JTextField apm = new JTextField("Ingrese pellido materno del proveedor aquí...");n.configurarAP(apm, true);
                apm.setBounds(500, 300, 400, 30);
                apm.setFont(new Font("Arial", Font.PLAIN, 14));
                apm.setBackground(Color.WHITE);
                apm.setForeground(Color.GRAY);
                apm.addFocusListener(new FocusAdapter() {
                        @Override
                        public void focusGained(FocusEvent e) {
                        if (apm.getText().equals("Ingrese pellido materno del proveedor aquí...")) {
                            apm.setText(""); // Limpiar texto
                            apm.setForeground(Color.BLACK); // Cambiar color del texto
                        }
                    }
                        @Override
                        public void focusLost(FocusEvent e) {
                            // Al perder el foco, si el texto está vacío, restaura el placeholder
                            if (apm.getText().isEmpty()) {
                                apm.setText("Ingrese pellido materno del proveedor aquí...");
                                apm.setForeground(Color.GRAY);
                                }
                            }    
                        });
                JLabel nl=new JLabel("Correo:");
                nl.setBounds(380, 400, 200, 30);
                nl.setFont(new Font("Arial", Font.PLAIN, 14));
                JTextField cok = new JTextField("Ingrese correo electronico del proveedor aquí...");
                n.configurarCorreo(cok);
                cok.setBounds(500, 400, 400, 30);
                cok.setFont(new Font("Arial", Font.PLAIN, 14));
                cok.setBackground(Color.WHITE);
                cok.setForeground(Color.GRAY);
                cok.addFocusListener(new FocusAdapter() {
                        @Override
                        public void focusGained(FocusEvent e) {
                        if (cok.getText().equals("Ingrese correo electronico del proveedor aquí...")) {
                            cok.setText(""); // Limpiar texto
                            cok.setForeground(Color.BLACK); // Cambiar color del texto
                        }
                    }
                        @Override
                        public void focusLost(FocusEvent e) {
                            // Al perder el foco, si el texto está vacío, restaura el placeholder
                            if (cok.getText().isEmpty()) {
                                cok.setText("Ingrese correo electronico del proveedor aquí...");
                                cok.setForeground(Color.GRAY);
                                }
                            }    
                });
                 JButton insertar2=new JButton();
                 insertar2.setText("Agregar Registro");
                 insertar2.setLayout(null);
                insertar2.setBounds(500, 550, 300, 30);
                insertar2.setFont(new Font("Arias",Font.PLAIN,14));
                insertar2.addActionListener(e -> {
                    String a = nombreee.getText().trim();
                    String d = apt.getText().trim();
                    String c = apm.getText().trim();
                    String b = cok.getText().trim();

                    // Validación de campos
                    if (a.isEmpty() || a.equals("Ingrese nombre del proveedor aquí...")) {
                        JOptionPane.showMessageDialog(null, "El campo 'Nombre' no puede estar vacío.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if (d.isEmpty() || d.equals("Ingrese apellido paterno del proveedor aquí...")) {
                        JOptionPane.showMessageDialog(null, "El campo 'Apellido Paterno' no puede estar vacío.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if (c.isEmpty() || c.equals("Ingrese pellido materno del proveedor aquí...")) {
                        JOptionPane.showMessageDialog(null, "El campo 'Apellido Materno' no puede estar vacío.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if (b.isEmpty() || b.equals("Ingrese correo electronico del proveedor aquí...")) {
                        JOptionPane.showMessageDialog(null, "El campo 'Correo' no puede estar vacío.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    // Inserción si todas las validaciones son correctas
                    InsertarProveedores(a, d, c, b);

                    // Restaurar los campos de texto
                    nombreee.setText("Ingrese nombre del proveedor aquí...");
                    nombreee.setForeground(Color.GRAY);

                    apt.setText("Ingrese apellido paterno del proveedor aquí...");
                    apt.setForeground(Color.GRAY);

                    apm.setText("Ingrese pellido materno del proveedor aquí...");
                    apm.setForeground(Color.GRAY);

                    cok.setText("Ingrese correo electronico del proveedor aquí...");
                    cok.setForeground(Color.GRAY);
                });

                
                contenedor.add(insertar2);
                contenedor.add(nombreee);n.configurarnombreP(nombreee, true);contenedor.add(apt);contenedor.add(apm);n.configurarAP(apt, true);
                contenedor.add(cok);contenedor.add(nombr);contenedor.add(ap);contenedor.add(am);n.configurarAP(apm, true);
                contenedor.add(nl);n.configurarCorreo(cok);
                contenedor.revalidate();
                contenedor.repaint();
                break;
            case("Empleados"):

    botonAtras = new javax.swing.JButton();
    botonAtras.setBackground(new java.awt.Color(248, 174, 43));
    botonAtras.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 14)); // NOI18N
    botonAtras.setForeground(new java.awt.Color(255, 255, 255));
    botonAtras.setText("Atras");
    botonAtras.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
    cabecera.add(botonAtras, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, 120, 30));

    JLabel no = new JLabel("Nombre:");
    no.setBounds(380, 100, 200, 30);
    no.setFont(new Font("Arial", Font.PLAIN, 14));

    JTextField q = new JTextField("Ingrese nombre del empleado aquí...");
    n.configurarnombreC(q, true);
    q.setBounds(500, 100, 350, 30);
    q.setFont(new Font("Arial", Font.PLAIN, 14));
    q.setBackground(Color.WHITE);
    q.setForeground(Color.GRAY);
    q.addFocusListener(new FocusAdapter() {
        @Override
        public void focusGained(FocusEvent e) {
            if (q.getText().equals("Ingrese nombre del empleado aquí...")) {
                q.setText(""); // Limpiar texto
                q.setForeground(Color.BLACK); // Cambiar color del texto
            }
        }
        @Override
        public void focusLost(FocusEvent e) {
            if (q.getText().isEmpty()) {
                q.setText("Ingrese nombre del empleado aquí...");
                q.setForeground(Color.GRAY);
            }
        }
    });

    JLabel o = new JLabel("Apellido Paterno:");
    o.setBounds(380, 180, 200, 30);
    o.setFont(new Font("Arial", Font.PLAIN, 14));

    JTextField v = new JTextField("Ingrese apellido paterno del empleado aquí...");
    n.configurarAP(v, true);
    v.setBounds(500, 180, 400, 30);
    v.setFont(new Font("Arial", Font.PLAIN, 14));
    v.setBackground(Color.WHITE);
    v.setForeground(Color.GRAY);
    v.addFocusListener(new FocusAdapter() {
        @Override
        public void focusGained(FocusEvent e) {
            if (v.getText().equals("Ingrese apellido paterno del empleado aquí...")) {
                v.setText(""); // Limpiar texto
                v.setForeground(Color.BLACK); // Cambiar color del texto
            }
        }
        @Override
        public void focusLost(FocusEvent e) {
            if (v.getText().isEmpty()) {
                v.setText("Ingrese apellido paterno del empleado aquí...");
                v.setForeground(Color.GRAY);
            }
        }
    });

    JLabel s = new JLabel("Apellido Materno:");
    s.setBounds(380, 260, 200, 30);
    s.setFont(new Font("Arial", Font.PLAIN, 14));

    JTextField p = new JTextField("Ingrese apellido materno del empleado aquí...");
    n.configurarAP(p, true);
    p.setBounds(500, 260, 400, 30);
    p.setFont(new Font("Arial", Font.PLAIN, 14));
    p.setBackground(Color.WHITE);
    p.setForeground(Color.GRAY);
    p.addFocusListener(new FocusAdapter() {
        @Override
        public void focusGained(FocusEvent e) {
            if (p.getText().equals("Ingrese apellido materno del empleado aquí...")) {
                p.setText(""); // Limpiar texto
                p.setForeground(Color.BLACK); // Cambiar color del texto
            }
        }
        @Override
        public void focusLost(FocusEvent e) {
            if (p.getText().isEmpty()) {
                p.setText("Ingrese apellido materno del empleado aquí...");
                p.setForeground(Color.GRAY);
            }
        }
    });

    JLabel r = new JLabel("Permisos:");
    r.setBounds(380, 320, 200, 30);
    r.setFont(new Font("Arial", Font.PLAIN, 14));
    permisos.setBounds(500, 320, 200, 30);
    permisos.setEnabled(false); // Deshabilitar permisos por defecto

    JLabel tip = new JLabel("Tipo:");
    tip.setBounds(380, 380, 200, 30);
    tip.setFont(new Font("Arial", Font.PLAIN, 14));

    tiposEmpleado.setFont(new Font("Arial", Font.PLAIN, 14));
    tiposEmpleado.setBackground(Color.WHITE);
    tiposEmpleado.setForeground(Color.GRAY);
    tiposEmpleado.setBounds(500, 380, 150, 30);
    tiposEmpleado.setSelectedIndex(0); // Por defecto Cajero
        permisos.setEnabled(false);  // Deshabilitar permisos para Cajero
        permisos.setSelectedIndex(1); // "No permisos"
    // Establecer el estado del ComboBox de permisos basado en el tipo de empleado
    if ("Gerente".equals(tiposEmpleado)) {
        permisos.setEnabled(false);  // Deshabilitar el ComboBox
        permisos.setSelectedIndex(0);  // Establecer en "Sí"
    } else if ("Cajero".equals(tiposEmpleado)) {
        permisos.setEnabled(false);  // Deshabilitar el ComboBox
        permisos.setSelectedIndex(1);  // Establecer en "No"
    } else if ("Encargado".equals(tiposEmpleado)) {
        permisos.setEnabled(true);  // Habilitar el ComboBox
    }

    // Acción para manejar el cambio en el ComboBox de tipo
    tiposEmpleado.addItemListener(new ItemListener() {
        @Override
        public void itemStateChanged(ItemEvent e) {
            String tipoSeleccionado = (String) tiposEmpleado.getSelectedItem();
            if ("Gerente".equals(tipoSeleccionado)) {
                // Si es Gerente, habilitar permisos en "Sí" y deshabilitar el ComboBox de permisos
                permisos.setEnabled(false);
                permisos.setSelectedIndex(0);  // Establecer en "Sí"
            } else if ("Cajero".equals(tipoSeleccionado)) {
                // Si es Cajero, deshabilitar el ComboBox de permisos
                permisos.setEnabled(false);
                permisos.setSelectedIndex(1);  // Establecer en "No"
            } else if ("Encargado".equals(tipoSeleccionado)) {
                // Si es Encargado, habilitar el ComboBox de permisos para elegir entre "Sí" o "No"
                permisos.setEnabled(true);
            }
        }
    });

    JLabel cont = new JLabel("Contraseña:");
    cont.setBounds(380, 460, 200, 30);
    cont.setFont(new Font("Arial", Font.PLAIN, 14));

    JTextField contras = new JTextField("Ingrese la contraseña del empleado aquí...");
    n.configurarContra(contras, true);
    contras.setBounds(500, 460, 400, 30);
    contras.setFont(new Font("Arial", Font.PLAIN, 14));
    contras.setBackground(Color.WHITE);
    contras.setForeground(Color.GRAY);
    contras.addFocusListener(new FocusAdapter() {
        @Override
        public void focusGained(FocusEvent e) {
            if (contras.getText().equals("Ingrese la contraseña del empleado aquí...")) {
                contras.setText(""); // Limpiar texto
                contras.setForeground(Color.BLACK); // Cambiar color del texto
            }
        }
        @Override
        public void focusLost(FocusEvent e) {
            if (contras.getText().isEmpty()) {
                contras.setText("Ingrese la contraseña del empleado aquí...");
                contras.setForeground(Color.GRAY);
            }
        }
    });

    JButton insertar3 = new JButton();
    insertar3.setText("Agregar Registro");
    insertar3.setBounds(500, 540, 300, 30);
    insertar3.setFont(new Font("Arias", Font.PLAIN, 14));
    insertar3.addActionListener(e -> {
        String nombreE = q.getText().trim();
        String apellidoPaterno = v.getText().trim();
        String apellidoMaterno = p.getText().trim();
        String contraseña = contras.getText().trim();  
        int permisosSeleccionados = permisos.getSelectedIndex();
        int tipoSeleccionado = tiposEmpleado.getSelectedIndex();

        // Validación de campos de texto
        if (nombreE.isEmpty() || nombreE.equals("Ingrese nombre del empleado aquí...")) {
            JOptionPane.showMessageDialog(null, "El campo 'Nombre' no puede estar vacío.", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (apellidoPaterno.isEmpty() || apellidoPaterno.equals("Ingrese apellido paterno del empleado aquí...")) {
            JOptionPane.showMessageDialog(null, "El campo 'Apellido Paterno' no puede estar vacío.", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (apellidoMaterno.isEmpty() || apellidoMaterno.equals("Ingrese apellido materno del empleado aquí...")) {
            JOptionPane.showMessageDialog(null, "El campo 'Apellido Materno' no puede estar vacío.", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (contraseña.isEmpty() || contraseña.equals("Ingrese la contraseña del empleado aquí...")) {
            JOptionPane.showMessageDialog(null, "El campo 'Contraseña' no puede estar vacío.", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validación de tipo de empleado y permisos
        if (tipoSeleccionado == 0 && permisosSeleccionados != 1) {  // Cajero sin permisos
            JOptionPane.showMessageDialog(null, "Un Cajero no puede tener permisos.", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (tipoSeleccionado == 2 && permisosSeleccionados != 0) {  // Gerente con permisos
            JOptionPane.showMessageDialog(null, "Un Gerente debe tener permisos.", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Hash de la contraseña
        String contraseñaHasheada = val.hashPassword(contraseña);

        // Determinar el valor de permisos
        String permisosTexto = (permisosSeleccionados == 1) ? "0" : "1";
        // Obtener el texto seleccionado del JComboBox
        String tipoE = (String) tiposEmpleado.getSelectedItem();  // Esto obtiene el texto del tipo de empleado

        // Insertar en la base de datos
        InsertarEmpleado(nombreE, apellidoPaterno, apellidoMaterno, permisosTexto, tipoE, contraseñaHasheada);

        // Restablecer campos a sus valores predeterminados
        q.setText("Ingrese nombre del empleado aquí...");
        q.setForeground(Color.GRAY);
        v.setText("Ingrese apellido paterno del empleado aquí...");
        v.setForeground(Color.GRAY);
        p.setText("Ingrese apellido materno del empleado aquí...");
        p.setForeground(Color.GRAY);
        contras.setText("Ingrese la contraseña del empleado aquí...");
        contras.setForeground(Color.GRAY);

        tiposEmpleado.setSelectedIndex(0);  // Predeterminado: Cajero
        permisos.setSelectedIndex(1);      // Predeterminado: Sin permisos
        permisos.setEnabled(false);        // Actualización de permisos

        

        // Redibujar el contenedor
        contenedor.revalidate();
        contenedor.repaint();
    });
    contenedor.add(insertar3);
    contenedor.add(r);
    contenedor.add(q);
    contenedor.add(v);
    contenedor.add(p);
    contenedor.add(cont);
    contenedor.add(tip);
    contenedor.add(s);
    contenedor.add(o);
    contenedor.add(no);
    contenedor.add(permisos);
    contenedor.add(tiposEmpleado);
    contenedor.add(contras);

    contenedor.revalidate();
    contenedor.repaint();
    break;

        }
        
    }
    
    
    public void InsertarProducte(String nombre,int precioE,int precioI,int stock,java.sql.Date fechaCad,String cat){
    ConexionBaseDatos conexionBD=new ConexionBaseDatos();
    Connection conexion=conexionBD.conectar();
        if(conexion!=null){
            try{
                String query="INSERT INTO producto (nombre,precioEmpleado,precioInvitado,stock,fechaCaducidad,categoria) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement ps=conexion.prepareStatement(query);
                ps.setString(1, nombre);
                ps.setInt(2, precioE);
                ps.setInt(3, precioI);
                ps.setInt(4, stock);
                ps.setDate(5, fechaCad);
                ps.setString(6, cat);
                int resultado=ps.executeUpdate();
                if(resultado>0){
                JOptionPane.showMessageDialog(null, "Registro agregado correctamente");
                base.add(bordeder);  // Añadir borde derecho
                base.add(bordeizq);base.repaint();
                base.add(contenedor);// Añadir borde izquierdo

                // Configuración de la ventana principal
                this.setContentPane(base);
                }else{JOptionPane.showMessageDialog(null, "No se ha podido agregar el registro");}
                ps.close();
                base.add(bordeder);  // Añadir borde derecho
                base.add(bordeizq);base.repaint();
                base.add(contenedor);// Añadir borde izquierdo

                // Configuración de la ventana principal
                this.setContentPane(base);
                }catch(SQLException e){System.err.println("Error al insertar: " + e.getMessage());
                base.add(bordeder);  // Añadir borde derecho
                base.add(bordeizq);base.repaint();
                }
                finally{conexionBD.cerrarConexion();}
        }
         base.add(bordeder);  // Añadir borde derecho
                base.add(bordeizq);base.repaint();
                 base.add(contenedor);// Añadir borde izquierdo

        // Configuración de la ventana principal
        this.setContentPane(base);base.revalidate();
        base.repaint();
    }
    public void InsertarCliente(String nombre, String app, String apm, String cel, String correo) {
        // Validación de campos vacíos, null o espacios en blanco
        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El nombre no puede estar vacío.");
            return;
        }
        if (app == null || app.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El apellido paterno no puede estar vacío.");
            return;
        }
        if (apm == null || apm.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El apellido materno no puede estar vacío.");
            return;
        }
        if (cel == null || cel.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El número de teléfono no puede estar vacío.");
            return;
        }
        if (!cel.matches("\\d{10}")) { // Ejemplo de validación para teléfono (10 dígitos numéricos)
            JOptionPane.showMessageDialog(null, "El número de teléfono debe tener 10 dígitos.");
            return;
        }
        if (correo == null || correo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El correo no puede estar vacío.");
            return;
        }
        if (!correo.matches("^[a-zA-Z0-9._%+-]+@gmail\\.com$")) {
            JOptionPane.showMessageDialog(null, "El correo debe ser válido y tener el formato @gmail.com.");
            return;
        }

        // Conectar y ejecutar la consulta
        ConexionBaseDatos conexionBD = new ConexionBaseDatos();
        Connection conexion = conexionBD.conectar();
        if (conexion != null) {
            try {
                String query = "INSERT INTO cliente (Nombre, ApellidoPaterno, ApellidoMaterno, NumeroTelefono, Correo) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement ps = conexion.prepareStatement(query);
                ps.setString(1, nombre);
                ps.setString(2, app);
                ps.setString(3, apm);
                ps.setString(4, cel);
                ps.setString(5, correo);
                int resultado = ps.executeUpdate();
                if (resultado > 0) {
                    JOptionPane.showMessageDialog(null, "Registro agregado correctamente");
                    base.add(bordeder);  // Añadir borde derecho
                base.add(bordeizq);base.repaint();
                } else {
                    JOptionPane.showMessageDialog(null, "No se ha podido agregar el registro");
                    base.add(bordeder);  // Añadir borde derecho
                base.add(bordeizq);base.repaint();
                }
                ps.close();
            } catch (SQLException e) {
                System.err.println("Error al insertar: " + e.getMessage());
                base.add(bordeder);  // Añadir borde derecho
                base.add(bordeizq);base.repaint();
            } finally {
                conexionBD.cerrarConexion();
            }
        }
         base.add(bordeder);  // Añadir borde derecho
                base.add(bordeizq);base.repaint();
                 base.add(contenedor);// Añadir borde izquierdo

        // Configuración de la ventana principal
        this.setContentPane(base);base.revalidate();
        base.repaint();
    }

    public void InsertarProveedores(String nombre, String apt, String apm, String cok) {
        // Validación de campos vacíos, null o espacios en blanco
        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El nombre no puede estar vacío.");
            return;
        }
        if (apt == null || apt.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El apellido paterno no puede estar vacío.");
            return;
        }
        if (apm == null || apm.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El apellido materno no puede estar vacío.");
            return;
        }
        if (cok == null || cok.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El correo no puede estar vacío.");
            return;
        }
        if (!cok.matches("^[a-zA-Z0-9._%+-]+@gmail\\.com$")) {
            JOptionPane.showMessageDialog(null, "El correo debe ser válido y tener el formato @gmail.com.");
            return;
        }

        // Conectar y ejecutar la consulta
        ConexionBaseDatos conexionBD = new ConexionBaseDatos();
        Connection conexion = conexionBD.conectar();
        if (conexion != null) {
            try {
                String query = "INSERT INTO proveedor (Nombre, ApellidoPaterno, ApellidoMaterno, Correo) VALUES (?, ?, ?, ?)";
                PreparedStatement ps = conexion.prepareStatement(query);
                ps.setString(1, nombre);
                ps.setString(2, apt);
                ps.setString(3, apm);
                ps.setString(4, cok);
                int resultado = ps.executeUpdate();
                if (resultado > 0) {
                    JOptionPane.showMessageDialog(null, "Registro agregado correctamente");
                    base.add(bordeder);  // Añadir borde derecho
                base.add(bordeizq);base.repaint();
                } else {
                    JOptionPane.showMessageDialog(null, "No se ha podido agregar el registro");
                    base.add(bordeder);  // Añadir borde derecho
                base.add(bordeizq);base.repaint();
                }
                ps.close();
            } catch (SQLException e) {
                System.err.println("Error al insertar: " + e.getMessage());
                base.add(bordeder);  // Añadir borde derecho
                base.add(bordeizq);base.repaint();
            } finally {
                conexionBD.cerrarConexion();
            }
        }
         base.add(bordeder);  // Añadir borde derecho
                base.add(bordeizq);base.repaint();
                 base.add(contenedor);// Añadir borde izquierdo

        // Configuración de la ventana principal
        this.setContentPane(base);base.revalidate();
        base.repaint();
    }

    public void InsertarEmpleado(String a, String d, String c, String b, String l, String k) {
        // Validación de campos vacíos, null o espacios en blanco
        if (a == null || a.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El nombre no puede estar vacío.");
            return;
        }
        if (d == null || d.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El apellido paterno no puede estar vacío.");
            return;
        }
        if (c == null || c.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El apellido materno no puede estar vacío.");
            return;
        }
        if (b == null || b.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El campo permisos no puede estar vacío.");
            return;
        }
        if (l == null || l.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El tipo no puede estar vacío.");
            return;
        }
        if (k == null || k.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "La contraseña no puede estar vacía.");
            return;
        }

        // Conectar y ejecutar la consulta
        ConexionBaseDatos conexionBD = new ConexionBaseDatos();
        Connection conexion = conexionBD.conectar();
        if (conexion != null) {
            try {
                String query = "INSERT INTO empleado (Nombre, ApellidoPaterno, ApellidoMaterno, Permisos, Tipo, Contrasena) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement ps = conexion.prepareStatement(query);
                ps.setString(1, a);
                ps.setString(2, d);
                ps.setString(3, c);
                ps.setString(4, b);
                ps.setString(5, l);
                ps.setString(6, k);
                int resultado = ps.executeUpdate();
                if (resultado > 0) {
                    // Mensaje de confirmación
                    JOptionPane.showMessageDialog(null, "Empleado agregado correctamente!");
                    base.add(bordeder);  // Añadir borde derecho
                base.add(bordeizq);base.repaint();
                } else {
                    JOptionPane.showMessageDialog(null, "No se ha podido agregar el registro");
                    base.add(bordeder);  // Añadir borde derecho
                base.add(bordeizq);base.repaint();
                }
                ps.close();
            } catch (SQLException e) {
                System.err.println("Error al insertar: " + e.getMessage());
                base.add(bordeder);  // Añadir borde derecho
                base.add(bordeizq);base.repaint();
            } finally {
                conexionBD.cerrarConexion();
            }
            
        }
        base.add(bordeder);  // Añadir borde derecho
                base.add(bordeizq);base.repaint();
                 base.add(contenedor);// Añadir borde izquierdo

        // Configuración de la ventana principal
        this.setContentPane(base);base.revalidate();
        base.repaint();
    }



    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        base = new javax.swing.JPanel();
        contenedor = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        botonAtras = new javax.swing.JButton();
        cabecera = new javax.swing.JPanel();
        bordeder = new javax.swing.JLabel();
        bordeizq = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setMinimumSize(new java.awt.Dimension(1366, 768));
        setUndecorated(true);

        base.setBackground(new java.awt.Color(255, 255, 255));
        base.setMaximumSize(new java.awt.Dimension(1366, 768));
        base.setMinimumSize(new java.awt.Dimension(1366, 768));
        base.setPreferredSize(new java.awt.Dimension(1366, 768));
        base.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        contenedor.setBackground(new java.awt.Color(255, 255, 255));
        contenedor.setOpaque(false);
        contenedor.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setText("jButton1");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        contenedor.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 530, -1, -1));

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
        contenedor.add(botonAtras, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 120, 30));

        base.add(contenedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 110, 850, 670));

        cabecera.setBackground(new java.awt.Color(255, 102, 0));
        cabecera.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        base.add(cabecera, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1370, 110));

        bordeder.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/FondoCompleto.jpg"))); // NOI18N
        bordeder.setMaximumSize(new java.awt.Dimension(220, 718));
        bordeder.setMinimumSize(new java.awt.Dimension(220, 718));
        bordeder.setPreferredSize(new java.awt.Dimension(220, 718));
        bordeder.setVerifyInputWhenFocusTarget(false);
        base.add(bordeder, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 250, 670));

        bordeizq.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/FondoCompleto2.jpg"))); // NOI18N
        bordeizq.setMaximumSize(new java.awt.Dimension(220, 718));
        bordeizq.setMinimumSize(new java.awt.Dimension(220, 718));
        bordeizq.setPreferredSize(new java.awt.Dimension(220, 718));
        bordeizq.setVerifyInputWhenFocusTarget(false);
        base.add(bordeizq, new org.netbeans.lib.awtextra.AbsoluteConstraints(1110, 110, 260, 670));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(base, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(base, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void botonAtrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAtrasActionPerformed
        //abc.setVisible(true);
        //this.setVisible(false);
        if (hi != null) {
            
            ABCProductos abcc= new ABCProductos(hi); 
            abcc.actualizarTabla();   
            abcc.TextField_Busqueda.setText("");
            abcc.TextField_Busqueda.repaint();
            abcc.setVisible(true);
            this.setVisible(false);
            
        }
    }//GEN-LAST:event_botonAtrasActionPerformed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel base;
    private javax.swing.JLabel bordeder;
    private javax.swing.JLabel bordeizq;
    private javax.swing.JButton botonAtras;
    private javax.swing.JPanel cabecera;
    private javax.swing.JPanel contenedor;
    private javax.swing.JButton jButton1;
    // End of variables declaration//GEN-END:variables
}
