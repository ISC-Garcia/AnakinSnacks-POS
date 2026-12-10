package Control;

import Model.ConexionBaseDatos;
import View.CategoriaProducto;
import View.P_Ventas;
import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;
import javax.swing.table.DefaultTableModel;

public class CrearBotonesPorCategoria {
    private ConexionBaseDatos conexionBaseDatos;
    private JTable tableProductos; // Referencia al JTable
    
    public CrearBotonesPorCategoria(JTable tableProductos) {
        conexionBaseDatos = new ConexionBaseDatos(); // Crear instancia de la conexión
        this.tableProductos = tableProductos;
    }

    public void crearBotones(JPanel panel, JPanel panelProductos) {
        String consultaSQL = "SELECT DISTINCT categoria FROM Producto WHERE IdProducto";
        ResultSet rs = null;

        try {
            rs = conexionBaseDatos.ejecutarConsulta(consultaSQL, new String[]{});            
            Set<String> categorias = new HashSet<>();

            while (rs.next()) {
                categorias.add(rs.getString("categoria"));
            }

            // Configuración del tamaño de los botones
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

                // Configuración del botón
                boton.setPreferredSize(new Dimension(botonAncho, botonAlto));
                boton.setBackground(new Color(0, 86, 179)); // Azul oscuro
                boton.setForeground(Color.WHITE); // Texto blanco
                boton.setFont(new Font("Microsoft YaHei UI", Font.ITALIC, 18));
                boton.setBorder(BorderFactory.createEtchedBorder());
                boton.setFocusPainted(false);
                boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

                // Efecto hover para categorías
                boton.addMouseListener(new java.awt.event.MouseAdapter() {
                    Color colorOriginal = boton.getBackground();

                    @Override
                    public void mouseEntered(java.awt.event.MouseEvent evt) {
                        boton.setBackground(new Color(0, 123, 255)); // Azul más claro
                    }

                    @Override
                    public void mouseExited(java.awt.event.MouseEvent evt) {
                        boton.setBackground(colorOriginal); // Restaurar color original
                    }
                });

                boton.addActionListener(e -> {
                    panel.setVisible(false);
                    mostrarProductosPorCategoria(categoria, panelProductos);
                });

                if (x + botonAncho >= panelAncho) {
                    x = margenIzquierdo;
                    y += botonAlto + separacionVertical;
                }

                boton.setBounds(x, y, botonAncho, botonAlto);
                panel.add(boton);
                x += botonAncho + separacionHorizontal;
            }

            // Actualizar el panel
            panel.setLayout(null);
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

    private void mostrarProductosPorCategoria(String categoria, JPanel panelProductos) {
        panelProductos.setVisible(true);
        panelProductos.setLayout(null);

        String consultaSQL = "SELECT Nombre, PrecioInvitado, Stock, FechaCaducidad FROM Producto WHERE categoria = ?";
        ResultSet rs = null;

        try {
            rs = conexionBaseDatos.ejecutarConsulta(consultaSQL, new String[]{categoria});

            int botonAncho = 140;
            int botonAlto = 90;
            int margenIzquierdo = 5;
            int margenSuperior = 5;
            int separacionHorizontal = 5;
            int separacionVertical = 5;
            int panelAncho = 598; 
            int x = margenIzquierdo;
            int y = margenSuperior;

            while (rs.next()) {
                String nombreProducto = rs.getString("Nombre");
                double precioUnitario = rs.getDouble("PrecioInvitado");
                int stock = rs.getInt("Stock");
                String fechaCaducidad = rs.getString("FechaCaducidad");

                LocalDate fechaCaducidadDate = LocalDate.parse(fechaCaducidad, DateTimeFormatter.ISO_LOCAL_DATE);
                String fechaCaducidadFormateada = fechaCaducidadDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                //JButton botonProducto = new JButton("<html><center>" + nombreProducto + "<br>$" + precioUnitario + " Can." + stock + "<br>" + fechaCaducidadFormateada + "</center></html>");
                JButton botonProducto = new JButton("<html><center>" + nombreProducto + "<br>$" + precioUnitario + "<br>" + fechaCaducidadFormateada + "</center></html>");
                botonProducto.setHorizontalAlignment(SwingConstants.CENTER);
                botonProducto.setVerticalAlignment(SwingConstants.CENTER);

                botonProducto.setPreferredSize(new Dimension(botonAncho, botonAlto));
                botonProducto.setBackground(new Color(40, 167, 69)); // Verde suave
                botonProducto.setForeground(Color.WHITE); 
                botonProducto.setFont(new Font("Microsoft YaHei UI", Font.ITALIC, 16));
                botonProducto.setBorder(BorderFactory.createEtchedBorder());
                botonProducto.setFocusPainted(false);
                botonProducto.setCursor(new Cursor(Cursor.HAND_CURSOR));

                botonProducto.addMouseListener(new java.awt.event.MouseAdapter() {
                    Color colorOriginal = botonProducto.getBackground();

                    @Override
                    public void mouseEntered(java.awt.event.MouseEvent evt) {
                        botonProducto.setBackground(new Color(52, 199, 89));
                    }

                    @Override
                    public void mouseExited(java.awt.event.MouseEvent evt) {
                        botonProducto.setBackground(colorOriginal);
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
