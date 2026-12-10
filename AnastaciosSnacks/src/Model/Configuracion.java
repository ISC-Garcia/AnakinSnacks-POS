package Model;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public final class Configuracion {
    private static final Map<String, String> LOCAL = cargar();

    private Configuracion() {
    }

    public static String valor(String clave, String predeterminado) {
        String variable = System.getenv(clave);
        return variable != null ? variable : LOCAL.getOrDefault(clave, predeterminado);
    }

    private static Map<String, String> cargar() {
        Path directorio = Path.of("").toAbsolutePath();
        String datosLocales = System.getenv("LOCALAPPDATA");
        Path configuracionUsuario = datosLocales == null ? Path.of(System.getProperty("user.home"), ".anakin-snacks")
                : Path.of(datosLocales, "AnakinSnacks");
        Path[] candidatos = {
            configuracionUsuario.resolve(".env"),
            directorio.resolve(".env"),
            directorio.resolve("AnastaciosSnacks/.env"),
            directorio.resolve("../.env")
        };
        var valores = new HashMap<String, String>();
        for (Path ruta : candidatos) {
            if (!Files.isRegularFile(ruta)) {
                continue;
            }
            try {
                for (String linea : Files.readAllLines(ruta, StandardCharsets.UTF_8)) {
                    linea = linea.replace("\uFEFF", "").strip();
                    int separador = linea.indexOf('=');
                    if (linea.startsWith("#") || separador < 1) {
                        continue;
                    }
                    String valor = linea.substring(separador + 1).strip();
                    if (valor.length() >= 2 && ((valor.startsWith("\"") && valor.endsWith("\""))
                            || (valor.startsWith("'") && valor.endsWith("'")))) {
                        valor = valor.substring(1, valor.length() - 1);
                    }
                    valores.put(linea.substring(0, separador).strip(), valor);
                }
                break;
            } catch (IOException ex) {
                throw new IllegalStateException("No se pudo leer la configuración: " + ruta, ex);
            }
        }
        return valores;
    }
}
