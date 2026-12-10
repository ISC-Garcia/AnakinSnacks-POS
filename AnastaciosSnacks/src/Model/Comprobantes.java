package Model;

import Control.ImpresoraPOS;
import java.util.function.Supplier;

final class Comprobantes {
    private Comprobantes() {
    }

    static String entregar(String medio, String destinatario, Supplier<String> generarPdf) {
        if (!"Impreso".equals(medio) && !"Correo electronico".equals(medio)) {
            return "";
        }
        try {
            String pdf = generarPdf.get();
            if (pdf == null) {
                return "No se pudo generar el PDF del comprobante.";
            }
            if ("Impreso".equals(medio)) {
                return new ImpresoraPOS().imprimirTicket(pdf)
                        ? "" : "El PDF se guardó, pero no se pudo imprimir.";
            }
            return new CorreoElectronico().enviarCorreo(destinatario, pdf)
                    ? "" : "El PDF se guardó, pero no se pudo enviar por correo.";
        } catch (RuntimeException ex) {
            System.err.println("No se pudo preparar el comprobante: " + ex.getMessage());
            return "No se pudo preparar el comprobante.";
        }
    }
}
