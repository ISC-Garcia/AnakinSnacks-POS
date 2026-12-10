package View;

import Model.ConexionBaseDatos;
import java.awt.FlowLayout;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.function.IntConsumer;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

final class Paginacion {
    private Paginacion() {
    }

    static Connection abrir(ConexionBaseDatos base) throws SQLException {
        Connection conn = base.conectar();
        if (conn == null) {
            throw new SQLException("No hay conexión con MySQL.");
        }
        return conn;
    }

    static int totalPaginas(Connection conn, String tabla, int filas) throws SQLException {
        try (var consulta = conn.prepareStatement("SELECT COUNT(*) FROM " + tabla);
             var resultado = consulta.executeQuery()) {
            resultado.next();
            return Math.ceilDiv(resultado.getInt(1), filas);
        }
    }

    static int limitar(int solicitada, int total) {
        return Math.clamp(solicitada, 1, Math.max(1, total));
    }

    static void mostrarNavegacion(JPanel panel, JButton regresar, int actual, int total, IntConsumer cargar) {
        panel.removeAll();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER));
        if (total > 1) {
            JButton anterior = new JButton("Anterior");
            anterior.setEnabled(actual > 1);
            anterior.addActionListener(e -> cargar.accept(actual - 1));
            panel.add(anterior);

            int primera = Math.max(1, Math.min(actual - 2, total - 4));
            for (int pagina = primera; pagina <= Math.min(total, primera + 4); pagina++) {
                int destino = pagina;
                JButton numero = new JButton(Integer.toString(pagina));
                numero.setEnabled(pagina != actual);
                numero.addActionListener(e -> cargar.accept(destino));
                panel.add(numero);
            }

            JButton siguiente = new JButton("Siguiente");
            siguiente.setEnabled(actual < total);
            siguiente.addActionListener(e -> cargar.accept(actual + 1));
            panel.add(siguiente);
        }
        panel.add(new JLabel(total == 0 ? "Sin páginas" : "Página " + actual + " de " + total));
        panel.add(regresar);
        panel.revalidate();
        panel.repaint();
    }
}
