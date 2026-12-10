package Control;

import Model.ConexionBaseDatos;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

import java.awt.Color;
import java.io.IOException;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import javax.swing.JOptionPane;

public class GenerarPDF {
    private Date fecha_inicio;
    private Date fecha_final;
    private String cliente;
    private String producte;
    private String min;
    private String max;
    private String empleado;
    private String metoPaguito;
    SimpleDateFormat si = new SimpleDateFormat("yyyy-MM-dd");

    public GenerarPDF(Date fecha1, Date fecha2, String cli, String pro, String min, String max, String emple, String pago) {
        this.fecha_inicio = fecha1;
        this.fecha_final = fecha2;
        this.cliente = cli;
        this.producte = pro;
        this.min = min;
        this.max = max;
        this.empleado = emple;
        this.metoPaguito = pago;
    }
    
    public GenerarPDF(Date fecha1, Date fecha2) {
        this.fecha_inicio = fecha1;
        this.fecha_final = fecha2;
    }

    private String generarConsultaDinamicaVentas() {
        SimpleDateFormat si = new SimpleDateFormat("yyyy-MM-dd");
        StringBuilder queryBuilder = new StringBuilder();

        queryBuilder.append("SELECT ")
            .append("p.nombre AS nombre_producto, ")
            .append("dv.Precio AS precio_unitario, ")
            .append("SUM(dv.Cantidad) AS total_cantidad, ")
            .append("SUM(dv.Cantidad * dv.Precio) AS total_venta ")
            .append("FROM ticket t ")
            .append("JOIN detalleventa dv ON t.IdTicket = dv.IdTicket ")
            .append("JOIN producto p ON dv.IdProducto = p.IdProducto ")
            .append("JOIN cliente c ON t.IdCliente = c.IdCliente ")
            .append("JOIN GenerarTicket gt ON t.IdTicket = gt.IdTicket ")
            .append("JOIN empleado e ON gt.IdEmpleado = e.IdEmpleado ")
            .append("WHERE 1=1 ");


        if (fecha_inicio != null && fecha_final != null) {
            queryBuilder.append("AND t.FechaImpresion BETWEEN '")
                        .append(si.format(fecha_inicio))
                        .append("' AND '")
                        .append(si.format(fecha_final))
                        .append("' ");
        }

        if (!producte.equals("Todos")) {
            queryBuilder.append("AND p.nombre LIKE '%")
                        .append(producte)
                        .append("%' ");
        }

        if (!cliente.equals("Todos")) {
            queryBuilder.append("AND CONCAT(c.Nombre, ' ', c.ApellidoPaterno, ' ', c.ApellidoMaterno) LIKE '%")
                        .append(cliente)
                        .append("%' ");
        }

        if (!empleado.equals("Todos")) {
            queryBuilder.append("AND CONCAT(e.Nombre, ' ', e.ApellidoPaterno, ' ', e.ApellidoMaterno) LIKE '%")
                        .append(empleado)
                        .append("%' ");
        }

        if (!metoPaguito.equals("Todos")) {
            queryBuilder.append("AND t.TipoPago LIKE '%")
                        .append(metoPaguito)
                        .append("%' ");
        }

        if (min != null && !min.isEmpty()) {
            queryBuilder.append("AND dv.Precio >= ")
                        .append(min)
                        .append(" ");
        }

        if (max != null && !max.isEmpty()) {
            queryBuilder.append("AND dv.Precio <= ")
                        .append(max)
                        .append(" ");
        }

            queryBuilder.append("GROUP BY p.nombre, dv.Precio ")
                    .append("ORDER BY total_venta DESC");

        return queryBuilder.toString();
    }

    public void generarPDFVentas() {
        ConexionBaseDatos conexionBD = new ConexionBaseDatos();
        Connection conn = conexionBD.obtenerConexion();
        String query = generarConsultaDinamicaVentas();
        System.out.println(query);

        try (PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            PDDocument document = new PDDocument();
            String userHome = System.getProperty("user.home");
            String downloadsPath = Paths.get(userHome, "Downloads", "reporte_ventas.pdf").toString();

            PDPage page = new PDPage(PDRectangle.LETTER);
            document.addPage(page);

            PDPageContentStream contentStream = new PDPageContentStream(document, page);

            float marginLeft = 50;
            float marginTop = 50;
            float marginBottom = 50;
            float marginRight = 50;
            float yStart = page.getMediaBox().getHeight() - marginTop;
            float tableWidth = page.getMediaBox().getWidth() - marginLeft - marginRight;
            float rowHeight = 20;
            float cellMargin = 5;

            PDImageXObject logo = PDImageXObject.createFromFile("src/Image/LogotipoAnakinSnacksTicket.jpg", document);
            contentStream.drawImage(logo, marginLeft, yStart - 80, 100, 100);

            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 18);
            float desplazamientoIzquierda2 = 10;
            String title = "Anakin's Snacks";
            float titleWidth = (PDType1Font.HELVETICA_BOLD.getStringWidth(title) / 1000) * 16;
            float titleX = ((page.getMediaBox().getWidth() - titleWidth) / 2)-desplazamientoIzquierda2;
            
            contentStream.beginText();
            contentStream.newLineAtOffset(titleX, yStart - 30);
            contentStream.showText(title);
            contentStream.endText();
            
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 14);
            String negocio = "Reporte de Ventas";
            float negocioWidth = (PDType1Font.HELVETICA_BOLD.getStringWidth(negocio) / 1000) * 14;
            float negocioX = (page.getMediaBox().getWidth() - negocioWidth) / 2;
            
            contentStream.beginText();
            contentStream.newLineAtOffset(negocioX, yStart - 70);
            contentStream.showText(negocio);
            contentStream.endText();

            contentStream.setFont(PDType1Font.HELVETICA, 12);
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            String fechaInicioFormateada = formato.format(fecha_inicio);
            String fechaFinalFormateada = formato.format(fecha_final);
            String fechita = "Desde el "+fechaInicioFormateada+ " --------- Hasta el "+fechaFinalFormateada;
            float fechitaWidth = (PDType1Font.HELVETICA_BOLD.getStringWidth(title) / 1000) *12;
            float desplazamientoIzquierda = 90; // Mover 50 puntos a la izquierda
            float fechitaX = ((page.getMediaBox().getWidth() - fechitaWidth) / 2) - desplazamientoIzquierda;
            
            contentStream.beginText();
            contentStream.newLineAtOffset(fechitaX, yStart - 90);
            contentStream.showText(fechita);
            contentStream.endText();
            
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 12);
            float desplazamientoIzquierda3 = 10;
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM 'de' yyyy", Locale.forLanguageTag("es"));
            String pie = "Reporte emitido el: " + LocalDate.now().format(formatter);
            float pieWidth = (PDType1Font.HELVETICA_BOLD.getStringWidth(pie) / 1000) * 12;
            float pieX = ((page.getMediaBox().getWidth() - pieWidth) / 2)-desplazamientoIzquierda3;
            
            contentStream.beginText();
            contentStream.newLineAtOffset(pieX, yStart - 115);
            contentStream.showText(pie);
            contentStream.endText();
            
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 10);
            String datosCompletos= "Filtrado por producto: "+producte +". Cliente: "+cliente+". Empleado: "+empleado+".";
            float datosCompletosWidth = (PDType1Font.HELVETICA_BOLD.getStringWidth(datosCompletos) / 1000) *10;
            float desplazamientoIzquierda1 = 110; // Mover 50 puntos a la izquierda
            float datosCompletosX = ((page.getMediaBox().getWidth() - datosCompletosWidth) / 2) - desplazamientoIzquierda1;
            
            contentStream.beginText();
            contentStream.newLineAtOffset(datosCompletosX + 2, yStart - 135);
            contentStream.showText(datosCompletos);
            contentStream.endText();
            
            // Verifica si los valores de los precios son null o vacíos
            String precioTexto;
            if (min == null || min.isEmpty() || max == null || max.isEmpty()) {
                precioTexto = "Con precios desde: " + (min == null || min.isEmpty() ? "minimo" : "$" + min) +
                              " hasta: " + (max == null || max.isEmpty() ? "maximo" : "$" + max) + ".";
            } else {
                precioTexto = "Con precios desde: $" + min + " hasta: $" + max + ".";
            }
            
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 10);
            String datosCompletos2= precioTexto + ". Metodo de pago: " + metoPaguito;
            float datosCompletos2Width = (PDType1Font.HELVETICA_BOLD.getStringWidth(datosCompletos2) / 1000) *10;
             // Mover 50 puntos a la izquierda
            //float datosCompletos2X = ((page.getMediaBox().getWidth() - datosCompletos2Width) / 2) - desplazamientoIzquierda3;
            
            contentStream.beginText();
            contentStream.newLineAtOffset(datosCompletosX + 2, yStart - 155);
            contentStream.showText(datosCompletos2);
            contentStream.endText();
            
            yStart -= 175;
            Color borderColor = new Color(255,102,0);
            contentStream.setNonStrokingColor(borderColor);
            contentStream.addRect(marginLeft, yStart - rowHeight, tableWidth, rowHeight);
            contentStream.fill();

            contentStream.setNonStrokingColor(Color.BLACK);
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 12);

            String[] headers = {"Producto", "Precio Unitario", "Cantidad", "Total"};
            float[] colWidths = {tableWidth * 0.4f, tableWidth * 0.2f, tableWidth * 0.2f, tableWidth * 0.2f};

            float currentX = marginLeft;
            for (int i = 0; i < headers.length; i++) {
                contentStream.beginText();
                contentStream.newLineAtOffset(currentX + cellMargin, yStart - 15);
                contentStream.showText(headers[i]);
                contentStream.endText();
                currentX += colWidths[i];
            }

            contentStream.setStrokingColor(Color.BLACK);
            contentStream.setLineWidth(0.5f);
            yStart -= rowHeight;
            double totalVentas = 0;
            contentStream.setFont(PDType1Font.HELVETICA, 10);
            while (rs.next()) {
                if (yStart < marginBottom + rowHeight) {
                    contentStream.close();
                    page = new PDPage(PDRectangle.LETTER);
                    document.addPage(page);
                    contentStream = new PDPageContentStream(document, page);
                    yStart = page.getMediaBox().getHeight() - marginTop;
                    contentStream.setFont(PDType1Font.HELVETICA, 10);
                }

                currentX = marginLeft;
                String[] data = {
                    rs.getString("nombre_producto"),
                    String.format("%.2f", rs.getDouble("precio_unitario")),
                    String.valueOf(rs.getInt("total_cantidad")),
                    String.format("%.2f", rs.getDouble("total_venta"))
                };
                totalVentas += rs.getDouble("total_venta");
                for (int i = 0; i < data.length; i++) {
                    contentStream.addRect(currentX, yStart - rowHeight, colWidths[i], rowHeight);
                    contentStream.stroke();

                    contentStream.beginText();
                    contentStream.newLineAtOffset(currentX + cellMargin, yStart - 15);
                    contentStream.showText(data[i]);
                    contentStream.endText();
                    currentX += colWidths[i];
                }
                yStart -= rowHeight;
            }
// Total de ventas
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, 12);
        yStart -= 30;
        String totalTexto = "Total de ventas: $" + String.format("%.2f", totalVentas);
        contentStream.beginText();
        contentStream.newLineAtOffset(marginLeft, yStart);
        contentStream.showText(totalTexto);
        contentStream.endText();

        contentStream.close();
        document.save(downloadsPath);
        document.close();

        System.out.println("Reporte generado correctamente: " + downloadsPath);
        JOptionPane.showMessageDialog(null, "Reporte generado correctamente: " + downloadsPath);
            System.out.println("Reporte generado correctamente: " + downloadsPath);

        } catch (SQLException | IOException e) {
            e.printStackTrace();
        } finally {
            conexionBD.cerrarConexion();
        }
    }
       
    private String generarConsultaDinamicaCompras() {
       
        StringBuilder queryBuilder = new StringBuilder();

        queryBuilder.append("SELECT ")
            .append("pr.Nombre AS nombre_proveedor, ")
            .append("p.nombre AS nombre_producto, ")
            .append("dc.Precio AS precio_unitario, ")
            .append("SUM(dc.Cantidad) AS total_cantidad, ")
            .append("SUM(dc.Cantidad * dc.Precio) AS total_compra ")
            .append("FROM compra c ")
            .append("JOIN detallecompra dc ON dc.IdCompra = c.IdCompra ")
            .append("JOIN producto p ON dc.IdProducto = p.IdProducto ")
            .append("JOIN proveedor pr ON c.IdProveedor = pr.IdProveedor ")
            .append("JOIN obtiene ob ON ob.IdCompra = c.IdCompra ")
            .append("JOIN empleado e ON ob.IdEmpleado = e.IdEmpleado ")
            .append("WHERE 1=1 "); // Asegura que las condiciones de filtro se puedan agregar dinámicamente


        // Filtro por fecha
        if (fecha_inicio != null && fecha_final != null) {
            queryBuilder.append("AND c.FechaCompra BETWEEN '")
                        .append(si.format(fecha_inicio))
                        .append("' AND '")
                        .append(si.format(fecha_final))
                        .append("' ");
        }

        // Filtro por nombre de producto
        if (!producte.equals("Todos")) {
            queryBuilder.append("AND p.nombre LIKE '%")
                        .append(producte)
                        .append("%' ");
        }

        // Filtro por proveedor (en lugar de cliente)
        if (!cliente.equals("Todos")) {
            queryBuilder.append("AND CONCAT(pr.Nombre, ' ', pr.ApellidoPaterno, ' ', pr.ApellidoMaterno) LIKE '%")
                        .append(cliente)
                        .append("%' ");
        }

        // Filtro por empleado
        if (!empleado.equals("Todos")) {
            queryBuilder.append("AND CONCAT(e.Nombre, ' ', e.ApellidoPaterno, ' ', e.ApellidoMaterno) LIKE '%")
                        .append(empleado)
                        .append("%' ");
        }

        // Filtro por precio mínimo
        if (min != null && !min.isEmpty()) {
            queryBuilder.append("AND dc.Precio >= ")
                        .append(min)
                        .append(" ");
        }

        // Filtro por precio máximo
        if (max != null && !max.isEmpty()) {
            queryBuilder.append("AND dc.Precio <= ")
                        .append(max)
                        .append(" ");
        }

        // Agrupamos por proveedor, producto y precio unitario
        queryBuilder.append("GROUP BY pr.Nombre, p.nombre, dc.Precio ")  

        // Ordenamos por total_compra (ya que es una agregación, se usa la expresión completa)
                    .append("ORDER BY SUM(dc.Cantidad * dc.Precio) DESC");

        return queryBuilder.toString();
    }
    
    public void generarPDFCompras() {
        ConexionBaseDatos conexionBD = new ConexionBaseDatos();
        Connection conn = conexionBD.obtenerConexion();
        String query = generarConsultaDinamicaCompras();
        System.out.println(query);

        try (PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            PDDocument document = new PDDocument();
            String userHome = System.getProperty("user.home");
            String downloadsPath = Paths.get(userHome, "Downloads", "reporte_compras.pdf").toString();

            PDPage page = new PDPage(PDRectangle.LETTER);
            document.addPage(page);

            PDPageContentStream contentStream = new PDPageContentStream(document, page);

            float marginLeft = 50;
            float marginTop = 50;
            float marginBottom = 50;
            float marginRight = 50;
            float yStart = page.getMediaBox().getHeight() - marginTop;
            float tableWidth = page.getMediaBox().getWidth() - marginLeft - marginRight;
            float rowHeight = 20;
            float cellMargin = 5;

            PDImageXObject logo = PDImageXObject.createFromFile("src/Image/LogotipoAnakinSnacksTicket.jpg", document);
            contentStream.drawImage(logo, marginLeft, yStart - 80, 100, 100);

            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 18);
            float desplazamientoIzquierda2 = 10;
            String title = "Anakin's Snacks";
            float titleWidth = (PDType1Font.HELVETICA_BOLD.getStringWidth(title) / 1000) * 16;
            float titleX = ((page.getMediaBox().getWidth() - titleWidth) / 2)-desplazamientoIzquierda2;
            
            contentStream.beginText();
            contentStream.newLineAtOffset(titleX, yStart - 30);
            contentStream.showText(title);
            contentStream.endText();
            
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 14);
            String negocio = "Reporte de Compras";
            float negocioWidth = (PDType1Font.HELVETICA_BOLD.getStringWidth(negocio) / 1000) * 14;
            float negocioX = (page.getMediaBox().getWidth() - negocioWidth) / 2;
            
            contentStream.beginText();
            contentStream.newLineAtOffset(negocioX, yStart - 70);
            contentStream.showText(negocio);
            contentStream.endText();

            contentStream.setFont(PDType1Font.HELVETICA, 12);
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            String fechaInicioFormateada = formato.format(fecha_inicio);
            String fechaFinalFormateada = formato.format(fecha_final);
            String fechita = "Desde el "+fechaInicioFormateada+ " --------- Hasta el "+fechaFinalFormateada;
            float fechitaWidth = (PDType1Font.HELVETICA_BOLD.getStringWidth(title) / 1000) *12;
            float desplazamientoIzquierda = 90; // Mover 50 puntos a la izquierda
            float fechitaX = ((page.getMediaBox().getWidth() - fechitaWidth) / 2) - desplazamientoIzquierda;
            
            contentStream.beginText();
            contentStream.newLineAtOffset(fechitaX, yStart - 90);
            contentStream.showText(fechita);
            contentStream.endText();
            
            
             contentStream.setFont(PDType1Font.HELVETICA_BOLD, 12);
            float desplazamientoIzquierda4 = 10;
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM 'de' yyyy", Locale.forLanguageTag("es"));
            String pie = "Reporte emitido el: " + LocalDate.now().format(formatter);
            float pieWidth = (PDType1Font.HELVETICA_BOLD.getStringWidth(pie) / 1000) * 12;
            float pieX = ((page.getMediaBox().getWidth() - pieWidth) / 2)-desplazamientoIzquierda4;
            
            contentStream.beginText();
            contentStream.newLineAtOffset(pieX, yStart - 115);
            contentStream.showText(pie);
            contentStream.endText(); 
            
            
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 10);
            String datosCompletos= "Filtrado por producto: "+producte +". Proveedor: "+cliente+". Empleado: "+empleado+".";
            float datosCompletosWidth = (PDType1Font.HELVETICA_BOLD.getStringWidth(datosCompletos) / 1000) *10;
            float desplazamientoIzquierda1 = 110; // Mover 50 puntos a la izquierda
            float datosCompletosX = ((page.getMediaBox().getWidth() - datosCompletosWidth) / 2) - desplazamientoIzquierda1;
            
            contentStream.beginText();
            contentStream.newLineAtOffset(datosCompletosX + 2, yStart - 140);
            contentStream.showText(datosCompletos);
            contentStream.endText();
            
            // Verifica si los valores de los precios son null o vacíos
            String precioTexto;
            if (min == null || min.isEmpty() || max == null || max.isEmpty()) {
                precioTexto = "Con precios desde: " + (min == null || min.isEmpty() ? "minimo" : "$" + min) +
                              " hasta: " + (max == null || max.isEmpty() ? "maximo" : "$" + max) + ".";
            } else {
                precioTexto = "Con precios desde: $" + min + " hasta: $" + max + ".";
            }
            
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 10);
            String datosCompletos2= precioTexto + ". Metodo de pago: " + metoPaguito;
            float datosCompletos2Width = (PDType1Font.HELVETICA_BOLD.getStringWidth(datosCompletos2) / 1000) *10;
             // Mover 50 puntos a la izquierda
            //float datosCompletos2X = ((page.getMediaBox().getWidth() - datosCompletos2Width) / 2) - desplazamientoIzquierda3;
            
            contentStream.beginText();
            contentStream.newLineAtOffset(datosCompletosX + 2, yStart - 170);
            contentStream.showText(datosCompletos2);
            contentStream.endText();
            
            yStart -= 190;
            Color borderColor = new Color(255,102,0);
            contentStream.setNonStrokingColor(borderColor);
            contentStream.addRect(marginLeft, yStart - rowHeight, tableWidth, rowHeight);
            contentStream.fill();

            contentStream.setNonStrokingColor(Color.BLACK);
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 12);

            String[] headers = {"Producto","Proveedor", "Precio Unitario", "Cantidad", "Total"};
            float[] colWidths = {tableWidth * 0.25f,tableWidth * 0.250f, tableWidth * 0.2f, tableWidth * 0.2f, tableWidth * 0.1f};

            float currentX = marginLeft;
            for (int i = 0; i < headers.length; i++) {
                contentStream.beginText();
                contentStream.newLineAtOffset(currentX + cellMargin, yStart - 15);
                contentStream.showText(headers[i]);
                contentStream.endText();
                currentX += colWidths[i];
            }

            contentStream.setStrokingColor(Color.BLACK);
            contentStream.setLineWidth(0.5f);
            yStart -= rowHeight;

            contentStream.setFont(PDType1Font.HELVETICA, 10);
            while (rs.next()) {
                if (yStart < marginBottom + rowHeight) {
                    contentStream.close();
                    page = new PDPage(PDRectangle.LETTER);
                    document.addPage(page);
                    contentStream = new PDPageContentStream(document, page);
                    yStart = page.getMediaBox().getHeight() - marginTop;
                    contentStream.setFont(PDType1Font.HELVETICA, 10);
                }

                currentX = marginLeft;
                String[] data = {
                    rs.getString("nombre_producto"),
                    rs.getString("nombre_proveedor"),
                    String.format("%.2f", rs.getDouble("precio_unitario")),
                    String.valueOf(rs.getInt("total_cantidad")),
                    String.format("%.2f", rs.getDouble("total_compra"))
                };

                for (int i = 0; i < data.length; i++) {
                    contentStream.addRect(currentX, yStart - rowHeight, colWidths[i], rowHeight);
                    contentStream.stroke();

                    contentStream.beginText();
                    contentStream.newLineAtOffset(currentX + cellMargin, yStart - 15);
                    contentStream.showText(data[i]);
                    contentStream.endText();
                    currentX += colWidths[i];
                }
                yStart -= rowHeight;
            }

            contentStream.close();
            document.save(downloadsPath);
            document.close();

            System.out.println("Reporte generado correctamente: " + downloadsPath);

        } catch (SQLException | IOException e) {
            e.printStackTrace();
        } finally {
            conexionBD.cerrarConexion();
        }
    }
    
    public String generarConsultaRendimiento() {
    StringBuilder queryBuilder = new StringBuilder();
    queryBuilder.append("SELECT ")
            .append("CONCAT(e.Nombre, ' ', e.ApellidoPaterno, ' ', e.ApellidoMaterno) AS nombre_empleado, ")
            .append("SUM(dv.Cantidad * dv.Precio) AS total_venta ")
            .append("FROM generarventa gv ")
            .append("JOIN detalleventa dv ON gv.IdDetalleVenta = dv.IdDetalleVenta ")
            .append("JOIN generarticket gt ON gv.IdTicket = gt.IdTicket ")
            .append("JOIN ticket t ON gt.IdTicket = t.IdTicket ")
            .append("JOIN empleado e ON gt.IdEmpleado = e.IdEmpleado ") // Se cambia t.IdEmpleado por gt.IdEmpleado
            .append("WHERE 1=1 ");  // Se asegura de que los filtros puedan ser agregados dinámicamente


    // Filtro por fecha
    if (fecha_inicio != null && fecha_final != null) {
        queryBuilder.append("AND t.FechaImpresion BETWEEN '")
                    .append(si.format(fecha_inicio))
                    .append("' AND '")
                    .append(si.format(fecha_final))
                    .append("' ");
    }

    queryBuilder.append("GROUP BY e.IdEmpleado ")  // Agrupamos por empleado

    // Ordenamos por el total de ventas
                .append("ORDER BY total_venta DESC");

    return queryBuilder.toString();
}

    public void generarPDFRendimiento() {
        ConexionBaseDatos conexionBD = new ConexionBaseDatos();
        Connection conn = conexionBD.obtenerConexion();
        String query = generarConsultaRendimiento();
        System.out.println(query);

        try (PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            PDDocument document = new PDDocument();
            String userHome = System.getProperty("user.home");
            String downloadsPath = Paths.get(userHome, "Downloads", "reporte_rendimiento.pdf").toString();

            PDPage page = new PDPage(PDRectangle.LETTER);
            document.addPage(page);

            PDPageContentStream contentStream = new PDPageContentStream(document, page);

            float marginLeft = 50;
            float marginTop = 50;
            float marginBottom = 50;
            float marginRight = 50;
            float yStart = page.getMediaBox().getHeight() - marginTop;
            float tableWidth = page.getMediaBox().getWidth() - marginLeft - marginRight;
            float rowHeight = 20;
            float cellMargin = 5;

            PDImageXObject logo = PDImageXObject.createFromFile("src/Image/LogotipoAnakinSnacksTicket.jpg", document);
            contentStream.drawImage(logo, marginLeft, yStart - 80, 100, 100);

            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 18);
            float desplazamientoIzquierda2 = 10;
            String title = "Anakin's Snacks";
            float titleWidth = (PDType1Font.HELVETICA_BOLD.getStringWidth(title) / 1000) * 16;
            float titleX = ((page.getMediaBox().getWidth() - titleWidth) / 2)-desplazamientoIzquierda2;
            
            contentStream.beginText();
            contentStream.newLineAtOffset(titleX, yStart - 30);
            contentStream.showText(title);
            contentStream.endText();
            
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 14);
            String negocio = "Reporte de Rendimiento Empleados";
            float negocioWidth = (PDType1Font.HELVETICA_BOLD.getStringWidth(negocio) / 1000) * 14;
            float negocioX = (page.getMediaBox().getWidth() - negocioWidth) / 2;
            
            contentStream.beginText();
            contentStream.newLineAtOffset(negocioX, yStart - 70);
            contentStream.showText(negocio);
            contentStream.endText();

            contentStream.setFont(PDType1Font.HELVETICA, 12);
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            String fechaInicioFormateada = formato.format(fecha_inicio);
            String fechaFinalFormateada = formato.format(fecha_final);
            String fechita = "Desde el "+fechaInicioFormateada+ " --------- Hasta el "+fechaFinalFormateada;
            float fechitaWidth = (PDType1Font.HELVETICA_BOLD.getStringWidth(title) / 1000) *12;
            float desplazamientoIzquierda = 90; // Mover 50 puntos a la izquierda
            float fechitaX = ((page.getMediaBox().getWidth() - fechitaWidth) / 2) - desplazamientoIzquierda;
            
            contentStream.beginText();
            contentStream.newLineAtOffset(fechitaX, yStart - 100);
            contentStream.showText(fechita);
            contentStream.endText();
            
            
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 12);
            float desplazamientoIzquierda3 = 10;
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM 'de' yyyy", Locale.forLanguageTag("es"));
            String pie = "Reporte emitido el: " + LocalDate.now().format(formatter);
            float pieWidth = (PDType1Font.HELVETICA_BOLD.getStringWidth(pie) / 1000) * 12;
            float pieX = ((page.getMediaBox().getWidth() - pieWidth) / 2)-desplazamientoIzquierda3;
            
            contentStream.beginText();
            contentStream.newLineAtOffset(pieX, yStart - 120);
            contentStream.showText(pie);
            contentStream.endText();
            
            
            yStart -= 160;
            Color borderColor = new Color(255,102,0);
            contentStream.setNonStrokingColor(borderColor);
            contentStream.addRect(marginLeft, yStart - rowHeight, tableWidth, rowHeight);
            contentStream.fill();

            contentStream.setNonStrokingColor(Color.BLACK);
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 12);

            String[] headers = {"Empleado","Total"};
            float[] colWidths = {tableWidth * 0.5f,tableWidth * 0.5f};

            float currentX = marginLeft;
            for (int i = 0; i < headers.length; i++) {
                contentStream.beginText();
                contentStream.newLineAtOffset(currentX + cellMargin, yStart - 15);
                contentStream.showText(headers[i]);
                contentStream.endText();
                currentX += colWidths[i];
            }

            contentStream.setStrokingColor(Color.BLACK);
            contentStream.setLineWidth(0.5f);
            yStart -= rowHeight;

            contentStream.setFont(PDType1Font.HELVETICA, 10);
            while (rs.next()) {
                if (yStart < marginBottom + rowHeight) {
                    contentStream.close();
                    page = new PDPage(PDRectangle.LETTER);
                    document.addPage(page);
                    contentStream = new PDPageContentStream(document, page);
                    yStart = page.getMediaBox().getHeight() - marginTop;
                    contentStream.setFont(PDType1Font.HELVETICA, 10);
                }

                currentX = marginLeft;
                String[] data = {
                    rs.getString("nombre_empleado"),
                    String.format("%.2f", rs.getDouble("total_venta"))
                };

                for (int i = 0; i < data.length; i++) {
                    contentStream.addRect(currentX, yStart - rowHeight, colWidths[i], rowHeight);
                    contentStream.stroke();

                    contentStream.beginText();
                    contentStream.newLineAtOffset(currentX + cellMargin, yStart - 15);
                    contentStream.showText(data[i]);
                    contentStream.endText();
                    currentX += colWidths[i];
                }
                yStart -= rowHeight;
            }
            contentStream.close();
            document.save(downloadsPath);
            document.close();

            System.out.println("Reporte generado correctamente: " + downloadsPath);

        } catch (SQLException | IOException e) {
            e.printStackTrace();
        } finally {
            conexionBD.cerrarConexion();
        }
    }
}
