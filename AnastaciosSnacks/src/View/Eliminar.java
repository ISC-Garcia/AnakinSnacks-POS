
package View;
import Model.ConexionBaseDatos;
import java.sql.SQLException;


public class Eliminar extends javax.swing.JFrame {
    private ConexionBaseDatos conexionBD = new ConexionBaseDatos();
    private int currentPage = 1;
    PaginacionProductos pag = new PaginacionProductos();
    public Eliminar() {
        initComponents();
        MainAnastaciosSnacks.noCerrar(this);
    }

      private void eliminarProducto(int idProducto) {
        
        
        String query = "DELETE FROM producto WHERE IdProducto = ?";
                try (var ps = conexionBD.conectar().prepareStatement(query)) {
                    ps.setInt(1, idProducto);
                    ps.executeUpdate();
                    //pag.cargarDatos(currentPage);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                
     }

    
    
   
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
