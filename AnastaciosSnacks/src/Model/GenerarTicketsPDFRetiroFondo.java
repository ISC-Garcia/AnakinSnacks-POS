/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
public class GenerarTicketsPDFRetiroFondo {

    public String genTicketRetiroFondo(int idCajero, String nombreCajero, int idGerente, String nombreGerente, 
                                       BigDecimal saldoAnterior, BigDecimal totalIngresarFondo, BigDecimal totalRetirarFondo,
                                       BigDecimal saldoFinal) {
        // Nombre del archivo
        String fileName = "Retiro_Fondo" + System.currentTimeMillis() + ".pdf";
        String downloadsFolder = System.getProperty("user.home") + "/Downloads/Anakin'sSnacks_PDF's/TicketRetiroFondo/";
        String filePath = Paths.get(downloadsFolder, fileName).toString();

        // Configuración del documento
        Document document = new Document(new Rectangle(160, 666), 5, 5, 1, 1);

        try {
            // Crear documento y escritor
            java.nio.file.Files.createDirectories(Paths.get(downloadsFolder));
            PdfWriter.getInstance(document, new FileOutputStream(filePath));
            document.open();

            // Cargar fuente

            String fuente = Configuracion.valor("TICKET_FONT", "");
            BaseFont baseFont = fuente.isBlank()
                    ? BaseFont.createFont(BaseFont.HELVETICA, BaseFont.WINANSI, BaseFont.NOT_EMBEDDED)
                    : BaseFont.createFont(fuente, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
            Font boldFont = new Font(baseFont, 9, Font.BOLD);
            Font normalFont = new Font(baseFont, 7);

            // Agregar encabezado
            agregarEncabezado(document, boldFont, normalFont);

            // Detalles del fondo del día
            agregarDetallesFondo(document, normalFont, boldFont, saldoAnterior, totalIngresarFondo, totalRetirarFondo, saldoFinal);

            // Detalles del empleado
            agregarDetallesEmpleado(document, normalFont, boldFont, idCajero, nombreCajero, idGerente, nombreGerente);

            agregarEspacioFirma(document, normalFont);
            document.close();
            System.out.println("Ticket de retiro de fondo generado en: " + filePath);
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

    public void agregarDetallesFondo(Document document, Font normalFont, Font boldFont,
                                      BigDecimal saldoAnterior, BigDecimal totalIngresarFondo,
                                      BigDecimal totalRetirarFondo, BigDecimal saldoFinal) throws DocumentException {
        document.add(new Paragraph("RETIRO DE FONDO DEL DÍA", boldFont));
        document.add(new Paragraph("--------------------------------------------------", boldFont));

        document.add(new Paragraph("Saldo anterior de la caja: $" + String.format("%.2f", saldoAnterior), normalFont));
        document.add(new Paragraph("Fondo ingresado hoy: $" + String.format("%.2f", totalIngresarFondo), normalFont));
        document.add(new Paragraph("Fondo retirado hoy: $" + String.format("%.2f", totalRetirarFondo), normalFont));
        document.add(new Paragraph("Saldo final de la caja: $" + String.format("%.2f", saldoFinal), normalFont));

        document.add(new Paragraph("--------------------------------------------------", boldFont));
    }
    public void agregarEspacioFirma(Document document, Font boldFont) throws DocumentException {
        // Espacio para la firma del cajero
        document.add(new Paragraph("Firma del Gerente/Encargado:\n____________________________", boldFont));
        //document.add(new Paragraph("--------------------------------------------------", normalFont));
        document.add(new Paragraph("\nFirma del Cajero:\n_____________________________", boldFont));
        //document.add(new Paragraph("--------------------------------------------------", normalFont));
        
    }

    public void agregarDetallesEmpleado(Document document, Font normalFont, Font boldFont,
                                        int idCajero, String nombreCajero, int idGerente, String nombreGerente) throws DocumentException {
        // Detalles del empleado que autoriza y realiza el retiro
        document.add(new Paragraph(" (ID: " + idGerente + ")" + "Gerente/Encargado: " + nombreGerente, normalFont));
        document.add(new Paragraph(" (ID: " + idCajero + ")" + "Cajero: " + nombreCajero, normalFont));
        

        document.add(new Paragraph("--------------------------------------------------", boldFont));
    }

    public void agregarEncabezado(Document document, Font boldFont, Font normalFont) throws DocumentException {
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
                Configuracion.valor("STORE_ADDRESS", ""), normalFont);
        addressInfo.setAlignment(Element.ALIGN_CENTER);
        document.add(addressInfo);

        document.add(new Paragraph("--------------------------------------------------", boldFont));
    }
}
