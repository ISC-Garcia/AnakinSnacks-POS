package View;

//import Control.ImpresoraPOS;
import Model.Empleado;
import com.itextpdf.text.pdf.PdfReader;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.File;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;


import org.apache.pdfbox.pdmodel.PDDocument;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import javax.print.PrintService;
import javax.print.PrintServiceLookup;
import javax.print.attribute.HashPrintRequestAttributeSet;
import javax.print.attribute.standard.MediaSizeName;
import javax.print.attribute.standard.PrintQuality;
import org.apache.pdfbox.printing.PDFPageable;
import javax.print.*;
import javax.print.attribute.*;
import javax.print.attribute.standard.*;

import org.apache.pdfbox.pdmodel.PDDocument;
import javax.print.*;
import javax.print.attribute.*;
import javax.print.attribute.standard.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.pdfbox.printing.PDFPrintable;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import javax.print.*;
import javax.print.attribute.*;
import javax.print.attribute.standard.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.print.Printable;
import java.io.*;
import javax.imageio.ImageIO;  // Para guardar imágenes
import javax.print.DocFlavor;
import org.apache.pdfbox.pdmodel.PDDocument;
//import org.apache.pdfbox.printing.PDFPrinter;
import javax.print.*;
import java.io.File;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.rendering.PDFRenderer;
import javax.print.*;
import java.awt.*;
import java.awt.print.*;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.pdfbox.rendering.RenderDestination;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.printing.PDFPrintable;
import org.apache.pdfbox.printing.Scaling;

import javax.print.PrintService;
import javax.print.PrintServiceLookup;
import java.awt.print.PrinterJob;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.printing.PDFPageable;
import javax.print.*;
import java.awt.print.*;
import static java.awt.print.Printable.NO_SUCH_PAGE;
import static java.awt.print.Printable.PAGE_EXISTS;
import java.io.File;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.printing.PDFPageable;

import javax.print.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.print.*;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.*;

public class MainAnastaciosSnacks{
    public static void setGlobalIcon() {
        try {
            URL iconURL = MainAnastaciosSnacks.class.getResource("/Image/LogotipoAnakinSnacks.jpg");
            if (iconURL != null) {
                ImageIcon icon = new ImageIcon(iconURL);
                UIManager.put("Frame.iconImage", icon.getImage());
            } else {
                System.err.println("Ícono no encontrado en la ruta especificada.");
            }
        } catch (Exception e) {
            System.err.println("Error al cargar el ícono global: " + e.getMessage());
        }
    }
    public static void noCerrar(JFrame ventanitaa){
        ImageIcon icon = new ImageIcon(MainAnastaciosSnacks.class.getResource("/Image/LogotipoAnakinSnacks.jpg"));
        ventanitaa.setIconImage(icon.getImage());
        ventanitaa.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);  // Deshabilita el cierre por la "X"
        
        ventanitaa.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                // Mostrar mensaje pero no cerrar la ventana
                JOptionPane.showMessageDialog(null, "Por favor use el botón de cerrar caja.");
                // Evitar que la ventana se cierre al hacer clic en la "X"
                
                e.getWindow().setVisible(true); // Dejar la ventana visible
            }
        });
        // Detectar Alt + F4
        ventanitaa.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_F4 && e.isAltDown()) {
                    // Si se presiona Alt + F4, evitar el cierre
                    e.consume();  // Consume el evento y no cierra la ventana
                    JOptionPane.showMessageDialog(null, "El cierre con Alt + F4 está deshabilitado.");
                }
            }
        });
        ventanitaa.setFocusable(true);
        ventanitaa.requestFocusInWindow();
    }
    public static void main(String args[]){
        
        // Establecer el ícono global
        setGlobalIcon();

        // Llamar al resto del código para crear y mostrar la ventana
        SwingUtilities.invokeLater(() -> {
            try {
                // Configuración explícita del Look-and-Feel si es necesario
                //UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                System.err.println("Error al configurar el Look-and-Feel: " + e.getMessage());
            }

            // Crear y mostrar la ventana principal
            Empleado empleade = new Empleado("1", "Roberto Joaquin", "Garcia", "Hernandez", "Gerente", true, "Anastacio_2821");

            V_Principal v = new V_Principal(empleade);
            v.setVisible(true);
            //V_Login login = new V_Login();
            //login.setVisible(true);
            // Establecer el ícono explícitamente en la ventana principal
            //ImageIcon icon = new ImageIcon(MainAnastaciosSnacks.class.getResource("/Image/LogotipoAnakinSnacks.jpg"));
            //login.setIconImage(icon.getImage());
            
            //login.setVisible(true);
            
        });
    
        /*try {
            InsercionDatosProducto compraP = new InsercionDatosProducto(empleade);
            compraP.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace(); // Puedes manejar el error de otra forma según lo que necesites
        }*/

        //V_Ingresar_Fondo login = new V_Ingresar_Fondo(empleade);
        
        //login.setVisible(true);
    }
}
