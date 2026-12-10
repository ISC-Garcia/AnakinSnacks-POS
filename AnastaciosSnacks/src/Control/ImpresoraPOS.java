package Control;


import java.awt.print.PageFormat;
import java.awt.print.Paper;
import java.awt.print.PrinterJob;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.io.File;
import javax.print.PrintService;
import javax.print.PrintServiceLookup;
import org.apache.pdfbox.printing.PDFPrintable;
import org.apache.pdfbox.printing.Scaling;


public class ImpresoraPOS {
    private String nom_impresora;
    public ImpresoraPOS() {
        this(Model.Configuracion.valor("PRINTER_NAME", ""));
    }

    public ImpresoraPOS(String nom_impresora){
        this.nom_impresora = nom_impresora;
    }
    
    public boolean imprimirTicket(String rutaPDF) {
        if (nom_impresora.isBlank() || rutaPDF == null || rutaPDF.isBlank()) {
            return false;
        }
        PDDocument documento = null;
        try {
            File archivoPDF = new File(rutaPDF);

            if (!archivoPDF.exists()) {
                System.out.println("El archivo no existe.");
                return false;
            }

            documento = PDDocument.load(archivoPDF);

            // Encontrar la impresora específica
            PrintService[] servicios = PrintServiceLookup.lookupPrintServices(null, null);
            PrintService servicioImpresora = null;

            for (PrintService servicio : servicios) {
                System.out.println("Impresora encontrada: " + servicio.getName());
                if (servicio.getName().equalsIgnoreCase(nom_impresora)) {
                    servicioImpresora = servicio;
                    break;
                }
            }

            if (servicioImpresora == null) {
                System.out.println("No se encontró la impresora especificada.");
                return false;
            }

            // Configurar el trabajo de impresión
            PrinterJob trabajoImpresion = PrinterJob.getPrinterJob();
            trabajoImpresion.setPrintService(servicioImpresora);

            // Configurar el tamaño de papel
            PageFormat formatoPagina = trabajoImpresion.defaultPage();
            Paper papel = new Paper();

            // Dimensiones del papel en puntos (1 pulgada = 72 puntos, 58 mm = ~163.2 puntos, 210 mm = ~595 puntos)
            double anchoPapel = 163.2;
            double altoPapel = 595;
            papel.setSize(anchoPapel, altoPapel);

            // Ajustar los márgenes del papel
            papel.setImageableArea(0, 0, anchoPapel, altoPapel);
            formatoPagina.setPaper(papel);

            // Escalar al 84%
            PDFPrintable printable = new PDFPrintable(documento, Scaling.SHRINK_TO_FIT);
            trabajoImpresion.setPrintable(printable, formatoPagina);

            // Iniciar la impresión
            trabajoImpresion.print();
            return true;
        } catch (Exception e) {
            System.err.println("No se pudo enviar el ticket a la impresora: " + e.getMessage());
            return false;
        } finally {
            if (documento != null) {
                try {
                    documento.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void setNom_impresora(String nom_impresora) {
        this.nom_impresora = nom_impresora;
    }

    public String getNom_impresora() {
        return nom_impresora;
    }
    
}
