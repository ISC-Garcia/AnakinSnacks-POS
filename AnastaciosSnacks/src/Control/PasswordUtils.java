
package Control;
import org.mindrot.jbcrypt.BCrypt;
public class PasswordUtils {
     public static String hashPassword(String password) {
        // Genera un salt y un hash para la contraseña
        String salt = BCrypt.gensalt(10); // El valor "10" es el loground, que puede ajustarse
        return BCrypt.hashpw(password, salt); // Genera el hash
    }

    /**
     * Verifica si una contraseña en texto plano coincide con un hash encriptado.
     *
     * @param password Contraseña en texto plano.
     * @param hashedPassword Hash encriptado.
     * @return true si coincide, false si no.
     */
    public static boolean verifyPassword(String password, String hashedPassword) {
        if (password == null || hashedPassword == null) {
            return false;
        }
        try {
            return BCrypt.checkpw(password, hashedPassword);
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }
}
