package Control;
import com.toedter.calendar.JDateChooser;
import java.awt.TextField;
import java.awt.event.KeyEvent;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import org.mindrot.jbcrypt.BCrypt;

public class ValidarEntradasTextField {
    public void aceptar_delete_backspace(KeyEvent evt){
        if (evt.getKeyCode() == KeyEvent.VK_DELETE || evt.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
            return; // Permitir estas teclas sin hacer nada más
        }
    }
    /*public void aceptar_delete_backspace(KeyEvent evt, TextField miCampoDeTexto){
        String texto = miCampoDeTexto.getText();  // Reemplaza miCampoDeTexto con el nombre de tu campo de texto

        // Permitir teclas de borrado (Backspace y Delete)
        if (evt.getKeyCode() == KeyEvent.VK_DELETE || evt.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
            return; // Permitir estas teclas sin hacer nada más
        }

        // Permitir la tecla de espacio, pero evitar más de un espacio consecutivo
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            // Si el último carácter es un espacio, evita ingresar un segundo espacio consecutivo
            if (texto.length() > 0 && texto.charAt(texto.length() - 1) == ' ') {
                evt.consume(); // Ignorar el evento para evitar el espacio
            }
        }
    }*/
    public void cancelarEspaciosSeguidos2(KeyEvent evt, JTextField textField) {
        if (textField != null) {
            String texto = textField.getText();
            char keyChar = evt.getKeyChar();

            // Obtener la posición del cursor
            int caretPosition = textField.getCaretPosition();

            // Verificar si el carácter es un espacio
            if (keyChar == ' ') {
                // Espacio antes del cursor
                boolean espacioAntes = caretPosition > 0 && texto.charAt(caretPosition - 1) == ' ';

                // Espacio después del cursor
                boolean espacioDespues = caretPosition < texto.length() && texto.charAt(caretPosition) == ' ';

                // Si hay un espacio antes o después, cancelar el evento
                if (espacioAntes || espacioDespues) {
                    evt.consume(); // Cancela el evento para evitar el espacio
                }
            }
        }
    }


    public void bloquear_pegado(KeyEvent evt){
        if (evt.isControlDown() && evt.getKeyCode() == KeyEvent.VK_V) {
            evt.consume(); // Ignorar el evento para evitar pegar
            return; // Salir del método
        }
    }
    public void validar_caracteres(KeyEvent evt, String caracteres_validos){
        char keyChar = evt.getKeyChar();
        if (caracteres_validos.indexOf(keyChar) == -1) {
            evt.consume(); // Cancela la entrada si no es un número
            return;
        }
    }
    public void validar_caracteres_jtable(KeyEvent evt, String caracteres_validos) {
        char keyChar = evt.getKeyChar();
        // Verificar si el carácter es un dígito (0-9) o una tecla de control (Backspace, Delete)
        if (!Character.isDigit(keyChar) && keyChar != KeyEvent.VK_BACK_SPACE && keyChar != KeyEvent.VK_DELETE) {
            evt.consume(); // Cancela la entrada si no es un número ni una tecla de control
        }
    }
    public void cancela_numero_mayor_max(KeyEvent evt, JTextField in_num, double max) {
    if (in_num != null) {
        char keyChar = evt.getKeyChar();
        String currentText = in_num.getText();
        String newText = currentText + keyChar;

        try {
            // Intentar verificar si el texto ingresado es un número válido
            if (newText.contains(".")) {
                // Si contiene un punto, tratar de parsearlo como un número decimal
                Double.parseDouble(newText); // Esto lanzará una excepción si el texto no es un número válido
            } else {
                // Si no contiene un punto, tratar de parsearlo como un número entero
                Integer.parseInt(newText); // Esto lanzará una excepción si el texto no es un número válido
            }

            // Convertir el texto a un número para verificar si excede el valor máximo
            double newValue = Double.parseDouble(newText);

            // Verificar si el valor excede el límite máximo
            if (newValue > max) {
                evt.consume(); // Cancela la entrada si el número supera el valor máximo
            }
        } catch (NumberFormatException e) {
            // Si el texto no es un número válido, no hacer nada
            // Esto evita que se lance una excepción
        }
    }
}

    public void cancela_numero_mayor_max_jtable(KeyEvent evt, JTextField editorComponent, int maxValue) {
        if (editorComponent != null && editorComponent.getText() != null) {
            String currentText = editorComponent.getText();

            try {
                String newText = currentText + evt.getKeyChar();
                int newValue = Integer.parseInt(newText);

                if (newValue > maxValue) {
                    evt.consume();  // Cancela la acción
                }
            } catch (NumberFormatException e) {
                // Si el texto no es un número válido, no hacer nada
            }
        } else {
            //System.out.println("editorComponent es null");
        }
    }


    public void cancela_numero_menor_min(KeyEvent evt, JTextField in_num, int min){
        if(in_num != null){
            char keyChar = evt.getKeyChar();
            String currentText = in_num.getText();
            String newText = currentText + keyChar;
            if (Integer.parseInt(newText) < min && newText.length() > 1) {
                evt.consume(); // Cancela la entrada si el número es menor a min y hay más de un dígito
            }
        }
    }       
    public void cancela_numero_menor_min2(KeyEvent evt, JTextField in_num, int min){
        if(in_num != null){
            char keyChar = evt.getKeyChar();
            String currentText = in_num.getText();
            String newText = currentText + keyChar;
            if (Integer.parseInt(newText) < min && newText.length() > 5) {
                evt.consume(); // Cancela la entrada si el número es menor a min y hay más de un dígito
            }
        }
    }     
    public void validar_longitud_maxima(KeyEvent evt, JTextField in_num, int maxLongitud) {
        if(in_num != null){
            String currentText = in_num.getText();
            if (currentText.length() >= maxLongitud) {
                evt.consume(); // Cancela la entrada si la longitud máxima es alcanzada
            }
        }
    }
    public void validar_longitud_maxima_contraseña(KeyEvent evt, JPasswordField in_num, int maxLongitud) {
        if(in_num != null){
            String currentText = String.valueOf(in_num.getPassword());
            if (currentText.length() >= maxLongitud) {
                evt.consume(); // Cancela la entrada si la longitud máxima es alcanzada
            }
        }
    }
    public void eliminar_ceros_iniciales(KeyEvent evt, JTextField in_num) {
        if (in_num != null) {
        // Detectar si el evento es Backspace o Delete y permitir la acción
        if (evt.getKeyCode() == KeyEvent.VK_BACK_SPACE || evt.getKeyCode() == KeyEvent.VK_DELETE) {
            return; // No modificar el texto, permitir la acción de borrado
        }

        String text = in_num.getText();
        // Si el texto no está vacío y no es un solo "0"
        if (!text.isEmpty() && !text.equals("0")) {
            try {
                // Detecta si el texto contiene un punto decimal
                if (text.contains(".")) {
                    // Convierte el texto a un número decimal para eliminar ceros a la izquierda
                    double number = Double.parseDouble(text);
                    
                    // Actualiza el campo de texto con el valor convertido
                    in_num.setText(String.valueOf(number));
                } else {
                    // Convierte el texto a un número entero para eliminar ceros a la izquierda
                    int number = Integer.parseInt(text);
                    // Actualiza el campo de texto con el valor convertido
                    in_num.setText(String.valueOf(number));
                }
            } catch (NumberFormatException ex) {
                // En caso de error de conversión, cancela el evento si es necesario
                evt.consume();
            }
        }
    }
    }
    public void cancela_mas_de_un_cero(KeyEvent evt, JTextField in_num) {
        if(in_num != null){
            char keyChar = evt.getKeyChar();
            String currentText = in_num.getText();

            // Bloquear si el campo está vacío y se intenta ingresar un '0'
            if (currentText.isEmpty() && keyChar == '0') {
                evt.consume(); // Cancela la entrada de '0'
                return;
            }

            // Permitir ceros si hay otros caracteres presentes
            if (keyChar == '0' && currentText.equals("0")) {
                evt.consume(); // Si ya hay un '0', bloquea que se agregue otro '0' al principio
                return;
            }
        }
    }
    public void cancela_mas_de_un_punto(KeyEvent evt, JTextField in_num) {
        if (in_num != null) {
            char keyChar = evt.getKeyChar();
            String currentText = in_num.getText();

            // Bloquear si se intenta ingresar un punto al inicio del campo vacío
            if (currentText.isEmpty() && keyChar == '.') {
                evt.consume(); // Cancela la entrada de '.'
                return;
            }

            // Bloquear si ya hay un punto en el texto y se intenta agregar otro
            if (keyChar == '.' && currentText.contains(".")) {
                evt.consume(); // Cancela la entrada de '.'
                return;
            }
        }
    }
    public boolean esFechaValida(JDateChooser  fecha) {
        Date fechaActual = new Date(); // Fecha actua
        if (fecha == null) {
        JOptionPane.showMessageDialog(null, "Error: El campo de fecha es nulo.", 
                                      "Error de validación", JOptionPane.ERROR_MESSAGE);
        fecha.setDate(fechaActual);
        return false;
            }
        Date fechita=fecha.getDate();
        
        /*if (fechita==null) {
            JOptionPane.showMessageDialog(null,"Advertencia", "Por favor ingrese una fecha", JOptionPane.ERROR_MESSAGE);
            fecha.setDate(fechaActual);
        return false;  
        }*/
        LocalDate fechitaa=fechita.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate hoy=LocalDate.now();
        
        if(fechitaa.isBefore(hoy)){
        JOptionPane.showMessageDialog(null, "La fecha no puede ser anterior a hoy", "Advertencia", JOptionPane.ERROR_MESSAGE);
        fecha.setDate(fechaActual);
        return false;
        }
        return true;
}
        public void cancelarEspaciosSeguidos(KeyEvent evt, JTextField textField) {
            if (textField != null) {
               String texto = textField.getText();
               if (texto != null && !texto.isEmpty()) {
                   // Reemplaza múltiples espacios por uno solo
                   texto = texto.trim().replaceAll("\\s+", " ");
                   // Actualiza el contenido del JTextField
                   textField.setText(texto);
               }
           }
       }
          
        public static String hashPassword(String password) {
            if (password == null || password.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Por favor, ingresa una contraseña válida.");
                    return null;
            }else{
                return BCrypt.hashpw(password, BCrypt.gensalt());
            }
        }
}
