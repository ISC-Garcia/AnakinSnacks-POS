package Control;

import Model.ConexionBaseDatos;
import View.CategoriaProducto;
import View.P_Ventas_Empleado;
import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;
import javax.swing.table.DefaultTableModel;

public class CrearBotonesPorCategoria_Empleado {
    private ConexionBaseDatos conexionBaseDatos;
    private JTable tableProductos; // Referencia al JTable

    public CrearBotonesPorCategoria_Empleado(JTable tableProductos) {
        conexionBaseDatos = new ConexionBaseDatos(); // Crear instancia de la conexión
        this.tableProductos = tableProductos;
    }

    public void crearBotones(JPanel panel, JPanel panelProductos) {
        String consultaSQL = "SELECT DISTINCT categoria FROM Producto";
        ResultSet rs = null;

        try {
            rs = conexionBaseDatos.ejecutarConsulta(consultaSQL, new String[]{});
            Set<String> categorias = new HashSet<>();

            while (rs.next()) {
                categorias.add(rs.getString("categoria"));
            }

            // Configurar el tamaño del botón y las separaciones
            int botonAncho = 140;
            int botonAlto = 80;
            int margenIzquierdo = 5;
            int margenSuperior = 5;
            int separacionHorizontal = 5;
            int separacionVertical = 5;

            int panelAncho = 598;
            int x = margenIzquierdo;
            int y = margenSuperior;

            for (String categoria : categorias) {
                JButton boton = new JButton(categoria);

                // Ajustar el tamaño de la fuente para que encaje
                boton.setPreferredSize(new Dimension(botonAncho, botonAlto));
                boton.setBackground(new Color(255, 102, 0)); // Naranja oscuro
                boton.setFont(new Font("Microsoft YaHei UI", Font.ITALIC, 18));
                boton.setBorder(BorderFactory.createEtchedBorder());
                boton.setFocusPainted(false); // Evita el rectángulo sobre el texto al hacer clic
                boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

                // Centrar el texto horizontal y verticalmente
                boton.setHorizontalAlignment(SwingConstants.CENTER);
                boton.setVerticalAlignment(SwingConstants.CENTER);

                // Efecto hover
                boton.setRolloverEnabled(true);
                boton.addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseEntered(java.awt.event.MouseEvent evt) {
                        boton.setBackground(new Color(255, 133, 27)); // Naranja brillante
                    }
                    public void mouseExited(java.awt.event.MouseEvent evt) {
                        boton.setBackground(new Color(255, 102, 0)); // Vuelve al naranja oscuro
                    }
                });

                // Expande el botón si el texto es largo
                FontMetrics fm = boton.getFontMetrics(boton.getFont());
                int textoAncho = fm.stringWidth(categoria);
                if (textoAncho > botonAncho) {
                    botonAncho = textoAncho + 20; // Añadir algo de margen extra
                    boton.setPreferredSize(new Dimension(botonAncho, botonAlto));
                }

                boton.addActionListener(e -> {
                    // Lógica cuando el botón de categoría es presionado
                    panel.setVisible(false);
                    mostrarProductosPorCategoria(categoria, panelProductos);
                });

                // Verificar si el siguiente botón cabe en la fila actual
                if (x + botonAncho >= panelAncho) {
                    // Mover a la siguiente fila
                    x = margenIzquierdo;
                    y += botonAlto + separacionVertical;
                }

                boton.setBounds(x, y, botonAncho, botonAlto);

                // Agregar el botón al panel
                panel.add(boton);

                // Actualizar la posición x para el próximo botón
                x += botonAncho + separacionHorizontal;
            }

            // Actualizar el panel para reflejar los cambios
            panel.setLayout(null); // Usar layout nulo para control absoluto
            panel.revalidate();
            panel.repaint();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al obtener las categorías: " + e.getMessage());
        } finally {
            // Asegurarse de cerrar el ResultSet si está abierto
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Método para mostrar los productos de una categoría seleccionada como botones
    private void mostrarProductosPorCategoria(String categoria, JPanel panelProductos) {
        panelProductos.setVisible(true);
        panelProductos.setLayout(null); // Usamos un layout nulo para colocar los botones manualmente

        String consultaSQL = "SELECT Nombre, PrecioEmpleado, Stock, FechaCaducidad FROM Producto WHERE categoria = ?";
        ResultSet rs = null;

        try {
            rs = conexionBaseDatos.ejecutarConsulta(consultaSQL, new String[]{categoria});

            int botonAncho = 192;
            int botonAlto = 90;
            int margenIzquierdo = 5;
            int margenSuperior = 5;
            int separacionHorizontal = 5;
            int separacionVertical = 5;
            int panelAncho = 598; // El ancho del panel de productos
            int x = margenIzquierdo;
            int y = margenSuperior;

            while (rs.next()) {
                String nombreProducto = rs.getString("Nombre");
                double precioUnitario = rs.getDouble("PrecioEmpleado");
                int stock = rs.getInt("Stock");
                String fechaCaducidad = rs.getString("FechaCaducidad");

                // Convertir la fecha al formato dd/MM/yyyy
                LocalDate fechaCaducidadDate = LocalDate.parse(fechaCaducidad, DateTimeFormatter.ISO_LOCAL_DATE);
                String fechaCaducidadFormateada = fechaCaducidadDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                //JButton botonProducto = new JButton("<html><center>" + "BP " + nombreProducto + "<br>$" + precioUnitario + "-Can." + stock + "<br>" + fechaCaducidadFormateada + "</center></html>");
                JButton botonProducto = new JButton("<html><center>" + "BP " + nombreProducto + "<br>$" + precioUnitario + "<br>" + fechaCaducidadFormateada + "</center></html>");
                botonProducto.setHorizontalAlignment(SwingConstants.CENTER);
                botonProducto.setVerticalAlignment(SwingConstants.CENTER);

                botonProducto.setPreferredSize(new Dimension(botonAncho, botonAlto));
                botonProducto.setBackground(new Color(255, 193, 7)); // Amarillo cálido
                botonProducto.setFont(new Font("Microsoft YaHei UI", Font.ITALIC, 16));
                botonProducto.setBorder(BorderFactory.createEtchedBorder());
                botonProducto.setFocusPainted(false);
                botonProducto.setCursor(new Cursor(Cursor.HAND_CURSOR));

                // Efecto hover para productos
                botonProducto.setRolloverEnabled(true);
                botonProducto.addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseEntered(java.awt.event.MouseEvent evt) {
                        botonProducto.setBackground(new Color(255, 213, 79)); // Amarillo más claro
                    }
                    public void mouseExited(java.awt.event.MouseEvent evt) {
                        botonProducto.setBackground(new Color(255, 193, 7)); // Vuelve al amarillo cálido
                    }
                });

                botonProducto.addActionListener(e -> {
                    agregarProductoATabla(nombreProducto, 1, precioUnitario, stock, fechaCaducidad);
                });

                if (x + botonAncho + separacionHorizontal > panelAncho) {
                    x = margenIzquierdo;
                    y += botonAlto + separacionVertical;
                }

                botonProducto.setBounds(x, y, botonAncho, botonAlto);
                panelProductos.add(botonProducto);
                x += botonAncho + separacionHorizontal;
            }

            panelProductos.revalidate();
            panelProductos.repaint();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al obtener los productos: " + e.getMessage());
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    private void agregarProductoATabla(String nombreProducto, int cantidad, double precioUnitario, int stock, String fechaCaducidad) {
        if (tableProductos.isEditing()) {
        tableProductos.getCellEditor().stopCellEditing();
    }

    DefaultTableModel model = (DefaultTableModel) tableProductos.getModel();

    LocalDate fechaActual = LocalDate.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    LocalDate fechaCaducidadDate = LocalDate.parse(fechaCaducidad, DateTimeFormatter.ISO_LOCAL_DATE);

    if (fechaCaducidadDate.isBefore(fechaActual)) {
        JOptionPane.showMessageDialog(null, "La fecha de caducidad ya ha pasado para el producto: " + nombreProducto);
        return;
    }

    String fechaCaducidadFormateada = fechaCaducidadDate.format(formatter);

    boolean productoExistente = false;
    for (int i = 0; i < model.getRowCount(); i++) {
        Object productoObj = model.getValueAt(i, 0);
        if (productoObj != null) {
            String productoEnTabla = productoObj.toString();
            String fechaExistente = model.getValueAt(i, 4).toString();
            Double precioExistente = (Double) model.getValueAt(i, 2);
            
            // Asegurarse de obtener la cantidad correctamente como Integer
            Object cantidadObj = model.getValueAt(i, 1); // Obtener valor de la celda
            int cantidadExistente = 0;

            if (cantidadObj != null) {
                try {
                    cantidadExistente = Integer.parseInt(cantidadObj.toString()); // Intentar convertirlo a Integer
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Error al obtener la cantidad: " + cantidadObj.toString() + " no es un número válido.");
                    return;
                }
            }

            if (productoEnTabla.equalsIgnoreCase(nombreProducto) && 
                fechaExistente.equals(fechaCaducidadFormateada) && 
                precioExistente == precioUnitario) {

                if (cantidadExistente + cantidad <= stock) {
                    double totalExistente = (double) model.getValueAt(i, 3);
                    model.setValueAt(cantidadExistente + cantidad, i, 1);
                    model.setValueAt(totalExistente + (cantidad * precioUnitario), i, 3);
                    productoExistente = true;
                    break;
                } else {
                    JOptionPane.showMessageDialog(null, "No hay suficiente stock para el producto: " + nombreProducto + ". Stock disponible: " + stock);
                    return;
                }
            }
        }
    }

    if (!productoExistente) {
        if (cantidad > stock) {
            JOptionPane.showMessageDialog(null, "No hay suficiente stock para el producto: " + nombreProducto + ". Stock disponible: " + stock);
        } else {
            double total = cantidad * precioUnitario;
            model.addRow(new Object[]{nombreProducto, cantidad, precioUnitario, total, fechaCaducidadFormateada});
        }
    }
}
}
