package Model;

import jakarta.activation.DataHandler;
import jakarta.activation.FileDataSource;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CorreoElectronico {

    public boolean enviarCorreo(String destinatario, String archivoAdjunto) {
        if (destinatario == null || destinatario.isBlank() || archivoAdjunto == null
                || !Files.isRegularFile(Path.of(archivoAdjunto))) {
            return false;
        }
        try {
            // Configuración del servidor SMTP
            String host = Configuracion.valor("MAIL_HOST", "smtp.gmail.com");
            final String usuario = Configuracion.valor("MAIL_USER", "");
            final String contrasena = Configuracion.valor("MAIL_PASSWORD", "");

            if (usuario.isBlank() || contrasena.isBlank()) {
                System.err.println("Configura MAIL_USER y MAIL_PASSWORD para enviar tickets.");
                return false;
            }

            // Configuración de las propiedades SMTP
            Properties props = new Properties();
            props.put("mail.smtp.host", host);
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.starttls.required", "true");
            props.put("mail.smtp.ssl.checkserveridentity", "true");
            props.put("mail.smtp.port", Configuracion.valor("MAIL_PORT", "587"));
            props.put("mail.smtp.connectiontimeout", "5000");
            props.put("mail.smtp.timeout", "5000");
            props.put("mail.smtp.writetimeout", "5000");
            props.put("mail.smtp.auth", "true");

            // Crear sesión
            Session session = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(usuario, contrasena);
                }
            });

            // Crear el mensaje
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(usuario));
            InternetAddress direccion = new InternetAddress(destinatario.trim(), true);
            direccion.validate();
            message.setRecipient(Message.RecipientType.TO, direccion);
            message.setSubject("Ticket de venta Anakin's Snacks");

            // Crear partes del mensaje
            BodyPart texto = new MimeBodyPart();
            texto.setContent("Se adjunta el ticket de su compra", "text/html");

            BodyPart adjunto = new MimeBodyPart();
            adjunto.setDataHandler(new DataHandler(new FileDataSource(archivoAdjunto)));
            adjunto.setFileName("Ticket.pdf");

            // Crear el contenido del mensaje
            MimeMultipart multiparte = new MimeMultipart();
            multiparte.addBodyPart(texto);
            multiparte.addBodyPart(adjunto);
            message.setContent(multiparte);

            // Enviar el mensaje
            Transport.send(message);

            System.out.println("Correo enviado correctamente.");
            return true;

        } catch (MessagingException e) {
            Logger.getLogger(CorreoElectronico.class.getName()).log(Level.SEVERE, null, e);
            System.err.println("Error al enviar el correo: " + e.getMessage());
            return false;
        }
    }
}
