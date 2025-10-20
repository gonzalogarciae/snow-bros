package Parser;

import Fabricas.FabricaEntidades;
import Grafica.ConstantesVistas;
import Logica.Nivel;
import Plataforma.Plataforma;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class GeneradorNivel {

   protected List<String> lineas;
   protected boolean[][] procesado;
   protected static final int TILE_SIZE = 44;

   public Nivel generarNivel(int nivelNumero, FabricaEntidades fabricaEntidades) {

      String nombreArchivo = "src/Parser/FLOOR_" + nivelNumero + ".txt";
      Path rutaNivel = Paths.get(nombreArchivo);

      try {
         lineas = Files.readAllLines(rutaNivel);
      } catch (IOException e) {
         System.err.println("Error leyendo archivo: " + e.getMessage());
         return null;
      }

      int altura = lineas.size();
      int ancho = lineas.get(0).length();
      procesado = new boolean[altura][ancho];

      Nivel nivel = new Nivel(nivelNumero);
      procesarLineas(fabricaEntidades, nivel);

      return nivel;
   }

    private void procesarLineas(FabricaEntidades fabricaEntidades, Nivel nivel) {
        for (int y = 0; y < lineas.size(); y++) {
            String linea = lineas.get(y);
            for (int x = 0; x < linea.length(); x++) {
                if (procesado[y][x]) continue;

                procesado[y][x] = true;
                char c = linea.charAt(x);

                // compute world position
                
                int worldX = x * TILE_SIZE;
                int worldY = (lineas.size() - 1 - y) * TILE_SIZE;

                switch (c) {
                    case '-': {
                        int lastHeight = plataformaAltura(y, x);
                        int startX = x;
                        int length = 0;

                        while (x < linea.length()) {
                            c = linea.charAt(x);
                            if (c != '-') break;
                            if (plataformaAltura(y, x) != lastHeight) break;

                            for (int yy = y; yy < y + lastHeight && yy < lineas.size(); yy++) {
                                procesado[yy][x] = true;
                            }
                            x++;
                            length++;
                        }

                        int worldWidth = length * TILE_SIZE;
                        int worldHeight = lastHeight * TILE_SIZE;

                        Plataforma plataforma = fabricaEntidades.getPlataformaEstatica(worldX, worldY, worldWidth, worldHeight);
                        nivel.agregarPlataforma(plataforma);

                        System.out.println("[DEBUG] Plataforma generada en: (" + worldX + ", " + worldY + ") con tamaño (" + worldWidth + "x" + worldHeight + ")");
                        break;
                    }

                    case '|': {
                        // Uncomment and add debug if you later spawn walls
                        // Plataforma pared = fabricaEntidades.getPared(worldX, worldY, TILE_SIZE, TILE_SIZE);
                        // nivel.agregarEntidad(pared);
                        // System.out.println("[DEBUG] Pared generada en: (" + worldX + ", " + worldY + ")");
                        break;
                    }

                    case 'D':
                    case 'T':
                    case 'R':
                    case 'C':
                    case 'F':
                    case 'M':
                    case 'K':
                    case 'J': {
                        int count = 1;

                        if (x + 1 < linea.length() && linea.charAt(x + 1) == c) {
                            procesado[y][x + 1] = true;
                            count = 2;
                        }

                        worldX = ((2 * x + (count - 1)) * TILE_SIZE) / 2;
                        worldY = (lineas.size() - 1 - y) * TILE_SIZE;

                        switch (c) {
                            case 'D': 
                            nivel.agregarEnemigo(fabricaEntidades.getDemonioRojo(worldX, worldY)); 
                                System.out.println("[DEBUG] Demonio Rojo generado en: (" + worldX + ", " + worldY + ")");
                                break;
                            case 'T': 
                                nivel.agregarEnemigo(fabricaEntidades.getTrollAmarillo(worldX, worldY)); 
                                System.out.println("[DEBUG] Troll Amarillo generado en: (" + worldX + ", " + worldY + ")");
                                break;
                            case 'R': 
                                nivel.agregarEnemigo(fabricaEntidades.getRanaDeFuego(worldX, worldY)); 
                                System.out.println("[DEBUG] Rana de Fuego generada en: (" + worldX + ", " + worldY + ")");
                                break;
                            case 'C': 
                                nivel.agregarEnemigo(fabricaEntidades.getCalabaza(worldX, worldY)); 
                                System.out.println("[DEBUG] Calabaza generada en: (" + worldX + ", " + worldY + ")");
                                break;
                            case 'F': 
                                nivel.agregarEnemigo(fabricaEntidades.getFantasma(worldX, worldY)); 
                                System.out.println("[DEBUG] Fantasma generado en: (" + worldX + ", " + worldY + ")");
                                break;
                            case 'M': 
                                nivel.agregarEnemigo(fabricaEntidades.getMoghera(worldX, worldY)); 
                                System.out.println("[DEBUG] Moghera generado en: (" + worldX + ", " + worldY + ")");
                                break;
                            case 'K': 
                                nivel.agregarEnemigo(fabricaEntidades.getKamakichi(worldX, worldY)); 
                                System.out.println("[DEBUG] Kamakichi generado en: (" + worldX + ", " + worldY + ")");
                                break;
                            case 'J': 
                                nivel.agregarJugador(fabricaEntidades.getJugador(worldX, worldY)); 
                                System.out.println("[DEBUG] jugador enerado en: (" + worldX + ", " + worldY + ")");
                                break;
                        }
                        break;
                    }
                    default:
                        // espacio u otros caracteres = vacío
                        break;
                }
            }
        }
    }

   private int plataformaAltura(int lineasY, int lineasX) {
      int height = 0;
      while (lineasY + height < lineas.size()) {
         String lineaActual = lineas.get(lineasY + height);
         if (lineasX >= lineaActual.length()) break;
         if (lineaActual.charAt(lineasX) != '-') break;
         height++;
      }
      return height;
   }
}
