package Model;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GenerarTicketPDF {
    public ConexionBaseDatos conexion;
    public String gen_pdf(Cliente clientito, Empleado empleadin, String direccion, List<Producto> productos,
                          String tipoPago, Double cantidadRecibida, int idTicket) {

        // Agrupar productos por nombre y precio
        List<Producto> productosAgrupados = agruparProductos(productos);

        //String fileName = "ticket_" + idTicket + "_" + System.currentTimeMillis() + ".pdf";
        String fileName = "ticket_" + idTicket + ".pdf";
        String downloadsFolder = System.getProperty("user.home") + "/Downloads/Anakin'sSnacks_PDF's/TicketsVenta/Invitado/";
        String filePath = Paths.get(downloadsFolder, fileName).toString();

        // Configuración para un documento de 58 mm con altura suficiente
        // Ajusta los márgenes en función de la impresora
        Document document = new Document(new Rectangle(160, 666), 5, 5, 1, 5); // 5px de margen

        try {
            java.nio.file.Files.createDirectories(Paths.get(downloadsFolder));
            PdfWriter.getInstance(document, new FileOutputStream(filePath));
            document.open();

            String fuente = Configuracion.valor("TICKET_FONT", "");
            BaseFont baseFont = fuente.isBlank()
                    ? BaseFont.createFont(BaseFont.HELVETICA, BaseFont.WINANSI, BaseFont.NOT_EMBEDDED)
                    : BaseFont.createFont(fuente, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
            
            // Configuración de fuentes
            Font boldFont = new Font(baseFont, 9, Font.BOLD);
            Font normalFont = new Font(baseFont, 7);

            // Encabezado del ticket
            agregarEncabezado(document, boldFont, normalFont, direccion);

            // Productos y totales con tabla
            boldFont = new Font(baseFont, 7, Font.BOLD);
            normalFont = new Font(baseFont, 8);
            double total = agregarProductos(document, productosAgrupados, normalFont, boldFont);
            boldFont = new Font(baseFont, 8, Font.BOLD);
            normalFont = new Font(baseFont, 7);
            // Totales, método de pago y detalles finales
            agregarTotalesYMetodoPago(document, tipoPago, cantidadRecibida, total, boldFont, normalFont);
            int totalArticulos = obtenerTotalArticulosPorTicket(idTicket);
            agregarDetallesFinales(document, total, totalArticulos, empleadin, idTicket, clientito, normalFont, boldFont);

            document.close();
            System.out.println("Ticket generado en: " + filePath);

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
    
    public int obtenerTotalArticulosPorTicket(int idTicket) {
        conexion = new ConexionBaseDatos();
        int totalArticulos = 0;
        String query = "SELECT SUM(Cantidad) AS Total FROM detalleventa WHERE idTicket = ?";

        if (conexion == null || !conexion.isConexionActiva()) { // Verifica que la conexión esté activa
            conexion.conectar();
        }

        if (conexion == null) {
            System.err.println("Error: La conexión es nula. No se puede ejecutar la consulta.");
            return totalArticulos; // Devuelve 0 en lugar de null
        }

        try (PreparedStatement ps = conexion.prepareStatement(query)) {
            ps.setInt(1, idTicket); // Asigna el parámetro a la consulta

            try (ResultSet rs = ps.executeQuery()) { // Ejecuta la consulta
                if (rs.next()) {
                    totalArticulos = rs.getInt("Total"); // Obtiene el total
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener el total de artículos por ticket: " + e.getMessage());
        }
        return totalArticulos;
    }



    // Modificación para usar PdfPTable para la tabla de productos
    

    /**
     * Agrupa productos por nombre y precio, sumando las cantidades de los productos iguales.
     *
     * @param productos Lista de productos a agrupar.
     * @return Lista agrupada de productos.
     */
    public List<Producto> agruparProductos(List<Producto> productos) {
        Map<String, Producto> mapaProductos = new HashMap<>();

        for (Producto producto : productos) {
            // Crear una clave única basada en el nombre y el precio
            String clave = producto.getNombre() + "-" + producto.getPrecioEmpleado();

            if (mapaProductos.containsKey(clave)) {
                // Si el producto ya existe, sumar la cantidad
                Producto existente = mapaProductos.get(clave);
                existente.setStock(existente.getStock() + producto.getStock());
            } else {
                // Si no existe, agregarlo al mapa
                mapaProductos.put(clave, producto);
            }
        }

        // Convertir el mapa en una lista y devolverlo
        return new ArrayList<>(mapaProductos.values());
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
                "Dirección: " + direccion + "\n\n", normalFont);
        addressInfo.setAlignment(Element.ALIGN_CENTER);
        document.add(addressInfo);

        document.add(new Paragraph("--------------------------------------------------\n", boldFont));
    }

    public double agregarProductos(Document document, List<Producto> productos, Font normalFont, Font boldFont) throws DocumentException {
    // Crear una tabla con 4 columnas: Cantidad, Producto, Precio y Total
    PdfPTable table = new PdfPTable(4);
    table.setWidthPercentage(100); // Hacer que la tabla ocupe todo el ancho de la página

    // Configuración de las columnas (especificar el ancho de cada columna)
    float[] columnWidths = { 7f, 16f, 9f, 9f }; // CANT, PRODUCTO, PRECIO, TOTAL
    table.setWidths(columnWidths);

    // Encabezado de la tabla, sin bordes pero con texto en negrita
    table.addCell(getCell("CANT.", boldFont, Element.ALIGN_CENTER));
    table.addCell(getCell("PRODUCTO", boldFont, Element.ALIGN_CENTER));
    table.addCell(getCell("PRECIO", boldFont, Element.ALIGN_CENTER));
    table.addCell(getCell("TOTAL", boldFont, Element.ALIGN_CENTER));

    // Datos de los productos
    double total = 0.0;
    for (Producto producto : productos) {
        double subtotal = producto.getStock() * producto.getPrecioEmpleado();

        // Formatear cantidad, precio y total
        String cantidad = String.format("%-5s", producto.getStock());
        String precio = String.format("$%-8.2f", producto.getPrecioEmpleado());
        String totalProducto = String.format("$%-9.2f", subtotal);

        // Validar el nombre del producto y dividirlo en líneas si es necesario
        String nombreProducto = producto.getNombre() != null ? producto.getNombre() : "Producto desconocido";
        List<String> lineasNombre = dividirTextoEnLineas(nombreProducto, 14);

        // Para cada producto, agregar la fila correspondiente a la tabla
        boolean esPrimeraLinea = true;
        for (String lineaNombre : lineasNombre) {
            table.addCell(getCell(esPrimeraLinea ? cantidad : "", normalFont, Element.ALIGN_LEFT)); // Mostrar cantidad solo en la primera línea
            table.addCell(getCell(lineaNombre, normalFont, Element.ALIGN_LEFT)); // Siempre mostrar parte del nombre
            table.addCell(getCell(esPrimeraLinea ? precio : "", normalFont, Element.ALIGN_LEFT)); // Mostrar precio solo en la primera línea
            table.addCell(getCell(esPrimeraLinea ? totalProducto : "", normalFont, Element.ALIGN_LEFT)); // Mostrar total solo en la primera línea
            esPrimeraLinea = false; // Después de la primera línea, no repetir cantidad, precio ni total
        }

        total += subtotal;
    }

    // Añadir la tabla al documento
    document.add(table);

    return total;
}


// Función para crear celdas con texto alineado y sin bordes
private PdfPCell getCell(String content, Font font, int alignment) {
    PdfPCell cell = new PdfPCell(new Phrase(content, font));
    cell.setBorder(PdfPCell.NO_BORDER); // Sin bordes
    cell.setHorizontalAlignment(alignment);
    return cell;
}

    public List<String> dividirTextoEnLineas(String texto, int maxLongitud) {
        List<String> lineas = new ArrayList<>();
        while (texto.length() > maxLongitud) {
            int corte = texto.lastIndexOf(" ", maxLongitud); // Intenta dividir en un espacio
            if (corte == -1) {
                corte = maxLongitud; // Si no hay espacio, corta al límite
            }
            lineas.add(texto.substring(0, corte).trim());
            texto = texto.substring(corte).trim();
        }
        lineas.add(texto); // Agrega el resto
        return lineas;
    }
    public void agregarTotalesYMetodoPago(Document document, String tipoPago, Double cantidadRecibida, double total,
                                       Font boldFont, Font normalFont) throws DocumentException {
    // Mostrar el total alineado a la derecha
    Paragraph totalParagraph = new Paragraph("TOTAL: $" + String.format("%.2f", total), boldFont);
    totalParagraph.setAlignment(Element.ALIGN_RIGHT);
    document.add(totalParagraph);
    document.add(new Paragraph("-------------------------------------------------------\n", boldFont));
    // Información del pago según el tipo (Efectivo o Tarjeta de Débito)
    double cambio = cantidadRecibida - total;
    String metodoPago = (tipoPago.equalsIgnoreCase("Efectivo"))
            ? "Método de pago: EFECTIVO\nEfectivo recibido: $" + String.format("%.2f", cantidadRecibida)
            + "\nCambio: $" + String.format("%.2f", cambio)
            : "Método de pago: VF DEBITO PROSA\nCantidad pagada: $" + String.format("%.2f", cantidadRecibida)
            + "\nCambio: $" + String.format("%.2f", cambio);

    // Crear el párrafo para mostrar el método de pago y el cambio
    Paragraph paymentParagraph = new Paragraph(metodoPago, normalFont);

    // Agregar al documento
    document.add(paymentParagraph);
}


    public void agregarDetallesFinales(Document document, double total, int totalArticulos, Empleado empleadin,
                                        int idTicket, Cliente clientito, Font normalFont, Font boldFont) throws DocumentException {
        // Cantidad total en letras
        document.add(new Paragraph("\n*****" + NumeroALetras.convertirCantidadALetras(total) + "*****\n", normalFont));

        // Mostrar IVA
        double iva = total * 0.16;
        document.add(new Paragraph("**IVA 16%: $" + String.format("%.2f", iva) + "**", normalFont));

        // Mostrar total de artículos
        document.add(new Paragraph("TOTAL DE ARTÍCULOS: " + totalArticulos, normalFont));

        // Detalles del empleado, fecha y hora
        String fechaHora = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());
        document.add(new Paragraph("\nLE ATENDIÓ: " + empleadin.getNombre() + " " + empleadin.getApellido_paterno() + " " + empleadin.getApellido_materno(), normalFont));
        document.add(new Paragraph("Fecha y Hora: " + fechaHora, normalFont));

        // Mostrar el folio
        document.add(new Paragraph("***FOLIO: " + idTicket + "***", boldFont));

        // Información del cliente
        document.add(new Paragraph("\nCliente: " + clientito.getNombre() + " " + clientito.getApellido_paterno() + " " + clientito.getApellido_materno(), normalFont));

        // Mostrar mensaje de despedida
        Paragraph footer = new Paragraph("GRACIAS POR SU COMPRA, VUELVA PRONTO\n", boldFont);
        footer.setAlignment(Element.ALIGN_CENTER);
        document.add(footer);
    }
}



/*
private double[] agregarTablaProductos(Document document, List<Producto> productos, Font boldFont, Font normalFont) throws DocumentException {
    PdfPTable table = new PdfPTable(4); // Cuatro columnas: CANT., ARTICULO, PRECIO, TOTAL
    table.setWidthPercentage(100);
    table.setWidths(new float[]{1, 3, 2, 2}); // Proporciones de ancho

    // Encabezados de la tabla
    agregarCelda(table, "CANT.", boldFont);
    agregarCelda(table, "ARTICULO", boldFont);
    agregarCelda(table, "PRECIO", boldFont);
    agregarCelda(table, "TOTAL", boldFont);

    // Variables para cálculos
    double total = 0.0;
    int totalArticulos = 0;

    // Detalles de los productos
    for (Producto producto : productos) {
        double precioTotal = producto.getStock() * producto.getPrecioEmpleado();
        agregarCelda(table, String.valueOf(producto.getStock()), normalFont);
        agregarCelda(table, producto.getNombre(), normalFont);
        agregarCelda(table, "$" + String.format("%.2f", producto.getPrecioEmpleado()), normalFont);
        agregarCelda(table, "$" + String.format("%.2f", precioTotal), normalFont);
        total += precioTotal;
        totalArticulos += producto.getStock();
    }

    document.add(table);
    return new double[]{total, totalArticulos}; // Devuelve ambos valores
}

private void agregarDetallesFinales(Document document, double total, int totalArticulos, Empleado empleadin,
                                    int idTicket, Font normalFont, Font boldFont, Font smallFont, Cliente clientito) throws DocumentException {
    // Cantidad total en letras
    document.add(new Paragraph("\n*****" + NumeroALetras.convertirCantidadALetras(total) + "*****\n", normalFont));

    // Mostrar IVA
    double iva = total * 0.16;
    document.add(new Paragraph("**IVA 16%: $" + String.format("%.2f", iva) + "**", normalFont));

    // Mostrar total de artículos
    document.add(new Paragraph("TOTAL DE ARTÍCULOS: " + totalArticulos, boldFont));

    // Detalles finales
    document.add(new Paragraph("\nLE ATENDIÓ: " + empleadin.getNombre() + " " + empleadin.getApellido_paterno() + " " + empleadin.getApellido_materno(), normalFont));
    String fechaHora = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());
    document.add(new Paragraph("Fecha y Hora: " + fechaHora, smallFont));
    document.add(new Paragraph("***FOLIO: " + idTicket + "***", boldFont));
    document.add(new Paragraph("\nCliente: " + clientito.getNombre() + " " + clientito.getApellido_paterno() + " " + clientito.getApellido_materno(), normalFont));
    // Mensaje de despedida
    Paragraph footer = new Paragraph("GRACIAS POR SU COMPRA, VUELVA PRONTO\n", boldFont);
    footer.setAlignment(Element.ALIGN_CENTER);
    document.add(footer);
}

*/