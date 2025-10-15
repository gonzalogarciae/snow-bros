package Parser;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class GeneradorNivel {

    public Nivel GenerarNivel(int nivel_numero) throws Exception {
        // Construir la ruta al archivo FLOOR_{nivel_numero}.txt
        String nombreArchivo = "src/Niveles/FLOOR_" + nivel_numero + ".txt";
        Path rutaNivel = Paths.get(nombreArchivo);

        if (!Files.exists(rutaNivel)) {
            throw new Exception(
                "El nivel " + nivel_numero + " no existe en: " + nombreArchivo
            );
        }

        // Leer todas las líneas del archivo
        List<String> lineas = Files.readAllLines(rutaNivel);

        // TODO: Implementar la creación del objeto Nivel utilizando las líneas leídas

        // Crear y devolver el objeto Nivel
        Nivel nivel = new Nivel(nivel_numero, lineas);
        return nivel;
    }
}
