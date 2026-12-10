package Model;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;

public class GenerarTicketsPDFRetiros {

    public String genTicketRetiro(int idCajero, String nombreCajero, int idGerente, String nombreGerente,
                                  BigDecimal saldoAnterior, BigDecimal cantidadRetiro, BigDecimal saldoNuevo) {
        // Definir el nombre del archivo
        String fileName = "Retiro_Caja" + System.currentTimeMillis() + ".pdf";
        String downloadsFolder = System.getProperty("user.home") + "/Downloads/Anakin'sSnacks_PDF's/TicketsPDFRetiros/";
        String filePath = Paths.get(downloadsFolder, fileName).toString();

        // Configuración para un documento de 58 mm de ancho con suficiente altura
        Document document = new Document(new Rectangle(160, 666), 5, 5, 1, 1); // 5px de margen

        try {
            // Crear el documento y el escritor
            java.nio.file.Files.createDirectories(Paths.get(downloadsFolder));
            PdfWriter.getInstance(document, new FileOutputStream(filePath));
            document.open();

            // Cargar la fuente Arial

            String fuente = Configuracion.valor("TICKET_FONT", "");
            BaseFont baseFont = fuente.isBlank()
                    ? BaseFont.createFont(BaseFont.HELVETICA, BaseFont.WINANSI, BaseFont.NOT_EMBEDDED)
                    : BaseFont.createFont(fuente, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
            Font boldFont = new Font(baseFont, 9, Font.BOLD);
            Font normalFont = new Font(baseFont, 7);

            // Encabezado del ticket
            agregarEncabezado(document, boldFont, normalFont, Model.Configuracion.valor("STORE_ADDRESS", ""));
            //boldFont = new Font(baseFont, 7, Font.BOLD);
            boldFont = new Font(baseFont, 9, Font.BOLD);
            normalFont = new Font(baseFont, 8);
            // Detalles del retiro
            agregarDetallesRetiro(document, normalFont, boldFont, saldoAnterior, cantidadRetiro, saldoNuevo);
            //normalFont = new Font(baseFont, 6);
            // Detalles del empleado que autoriza el retiro (Gerente)
            agregarDetallesEmpleado(document, normalFont, boldFont, nombreCajero, nombreGerente, idCajero, idGerente);
            normalFont = new Font(baseFont, 7);
            // Espacio para la firma del cajero
            agregarEspacioFirma(document, normalFont);

            document.close();
            System.out.println("Ticket de retiro generado en: " + filePath);
        } catch (DocumentException | IOException e) {
            System.err.println("Error al generar el ticket: " + e.getMessage());
            return null;
        } finally {
            if (document.isOpen()) {
                document.close();
            }
        }

        return filePath;
    }

    public void agregarDetallesRetiro(Document document, Font normalFont, Font boldFont,
                                      BigDecimal saldoAnterior, BigDecimal cantidadRetiro, BigDecimal saldoNuevo) throws DocumentException {
        // Mostrar información del retiro
        document.add(new Paragraph("RETIRO DE CAJA", boldFont));
        document.add(new Paragraph("--------------------------------------------------", boldFont));

        document.add(new Paragraph("Saldo de caja anterior: $" + String.format("%.2f", saldoAnterior), normalFont));
        document.add(new Paragraph("Cantidad retirada de la caja: $" + String.format("%.2f", cantidadRetiro), normalFont));
        document.add(new Paragraph("Nuevo saldo en la caja: $" + String.format("%.2f", saldoNuevo), normalFont));

        document.add(new Paragraph("--------------------------------------------------", boldFont));
    }

    public void agregarDetallesEmpleado(Document document, Font normalFont, Font boldFont,
                                         String nombreCajero, String nombreGerente,
                                         int idCajero, int idGerente) throws DocumentException {
        // Detalles del empleado que autoriza y realiza el retiro
        document.add(new Paragraph(" (ID: " + idGerente + ")" + "Gerente/Encargado: " + nombreGerente, normalFont));
        document.add(new Paragraph(" (ID: " + idCajero + ")" + "Cajero: " + nombreCajero, normalFont));
        

        document.add(new Paragraph("--------------------------------------------------", boldFont));
    }

    public void agregarEspacioFirma(Document document, Font boldFont) throws DocumentException {
        // Espacio para la firma del cajero
        document.add(new Paragraph("Firma del Gerente/Encargado:\n____________________________", boldFont));
        //document.add(new Paragraph("--------------------------------------------------", normalFont));
        document.add(new Paragraph("\nFirma del Cajero:\n_____________________________", boldFont));
        //document.add(new Paragraph("--------------------------------------------------", normalFont));
        
    }

    public void agregarEncabezado(Document document, Font boldFont, Font normalFont, String direccion) throws DocumentException {
        Paragraph header = new Paragraph("TIENDA ANAKIN'S SNACKS\n", boldFont);
        header.setAlignment(Element.ALIGN_CENTER);
        document.add(header);

        try {
            Image logo = Image.getInstance(getClass().getResource("/Image/LogotipoAnakinSnacksTicket.jpg"));
            logo.scaleToFit(60, 60);
            logo.setAlignment(Element.ALIGN_CENTER);
            document.add(logo);
        } catch (Exception e) {
            System.err.println("No se pudo cargar el logotipo: " + e.getMessage());
        }

        Paragraph addressInfo = new Paragraph(
                "Dirección: " + direccion, normalFont);
        addressInfo.setAlignment(Element.ALIGN_CENTER);
        document.add(addressInfo);

        document.add(new Paragraph("--------------------------------------------------", boldFont));
    }
}
