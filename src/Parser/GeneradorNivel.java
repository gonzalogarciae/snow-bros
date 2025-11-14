package Parser;

import Fabricas.FabricaEntidades;
import Logica.Nivel;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class GeneradorNivel {

    protected List<String> lineas;
    protected boolean[][] procesado;
    protected static final int TILE_SIZE = 44;

    public Nivel generarNivel(String rutaANivel, FabricaEntidades fabricaEntidades) {
        Path rutaNivel = Paths.get(rutaANivel);
        try {
            lineas = Files.readAllLines(rutaNivel);
        } catch (IOException e) {
            return null;
        }
        int altura = lineas.size();
        int ancho = lineas.get(0).length();
        procesado = new boolean[altura][ancho];
        Nivel nivel = new Nivel();
        procesarLineas(fabricaEntidades, nivel);

        return nivel;
    }

    private void procesarLineas(FabricaEntidades fabricaEntidades, Nivel nivel) {
        for (int y = 0; y < lineas.size(); y++) {
            String linea = lineas.get(y);
            for (int x = 1; x < linea.length() - 1; x++) {
                if (procesado[y][x])
                    continue;

                procesado[y][x] = true;
                char c = linea.charAt(x);
                int baseWorldX = (x - 1) * TILE_SIZE;
                int worldY = (lineas.size() - 1 - y) * TILE_SIZE;
                int puntaje = 0;

                switch (c) {
                    case '-':
                    case 'S': {
                        boolean prevIsPlat = (x > 1) && (linea.charAt(x - 1) == '-' || linea.charAt(x - 1) == 'S');
                        boolean nextIsPlat = (x < linea.length() - 2)
                                && (linea.charAt(x + 1) == '-' || linea.charAt(x + 1) == 'S');

                        String tipoPlat;
                        if (!prevIsPlat && nextIsPlat) {
                            tipoPlat = "start";
                        } else if (prevIsPlat && nextIsPlat) {
                            tipoPlat = "unit";
                        } else if (prevIsPlat && !nextIsPlat) {
                            tipoPlat = "end";
                        } else {
                            tipoPlat = "unit";
                        }

                        boolean izquierdaAire = false;
                        boolean derechaAire = false;
                        boolean izquierdaEscalera = linea.charAt(x - 1) == 'E';
                        boolean derechaEscalera = linea.charAt(x + 1) == 'E';

                        if (!nextIsPlat && !derechaEscalera)
                            derechaAire = true;
                        if (!prevIsPlat && !izquierdaEscalera)
                            izquierdaAire = true;

                        var plataforma = fabricaEntidades.getPlataformaEstatica(baseWorldX, worldY, tipoPlat,
                                izquierdaAire, derechaAire);
                        nivel.agregarPlataforma(plataforma);

                        if (c == 'S') {
                            plataforma.setResbaladiza(true);
                            var suelo = fabricaEntidades.getSueloResbaladizo(baseWorldX, worldY);
                            nivel.agregarObstaculo(suelo);
                        }

                        break;
                    }

                    case '|': {

                        break;
                    }

                    case 'D':
                        nivel.agregarCongelableVisitable(fabricaEntidades.getDemonioRojo(baseWorldX, worldY));
                        break;
                    case 'T':
                        nivel.agregarCongelableVisitable(fabricaEntidades.getTrollAmarillo(baseWorldX, worldY));
                        break;
                    case 'R':
                        nivel.agregarCongelableVisitable(fabricaEntidades.getRanaDeFuego(baseWorldX, worldY));
                        break;
                    case 'C':
                        nivel.agregarCongelableVisitable(fabricaEntidades.getCalabaza(baseWorldX, worldY));
                        break;
                    case 'F':
                        nivel.agregarEnemigo(fabricaEntidades.getFantasma(baseWorldX, worldY));
                        break;
                    case 'M':
                        nivel.agregarCongelableVisitable(fabricaEntidades.getMoghera(baseWorldX, worldY));
                        break;
                    case 'K':
                        nivel.agregarCongelableVisitable(fabricaEntidades.getKamakichi(baseWorldX, worldY));
                        break;
                    case 'J':
                        nivel.agregarJugador(fabricaEntidades.getJugador(baseWorldX, worldY));
                        break;
                    case 'Z':
                        nivel.agregarPlataforma(fabricaEntidades.getPlataformaMovil(baseWorldX, worldY));
                        break;
                    case '1':
                        nivel.agregarPowerUp(fabricaEntidades.getPocionAzul(baseWorldX, worldY));
                        break;
                    case '2':
                        nivel.agregarPowerUp(fabricaEntidades.getPocionVerde(baseWorldX, worldY));
                        break;
                    case '3':
                        nivel.agregarPowerUp(fabricaEntidades.getPocionRoja(baseWorldX, worldY));
                        break;

                    case '4':
                        nivel.agregarPowerUp(fabricaEntidades.getVidaExtra(baseWorldX, worldY));
                        break;
                    case '5':
                        nivel.agregarPowerUp(fabricaEntidades.getFruta(baseWorldX, worldY));
                        break;
                    case 'E':
                        nivel.agregarObstaculo(fabricaEntidades.getEscalera(baseWorldX, worldY));
                        break;
                    case 'A':
                        nivel.agregarObstaculo(fabricaEntidades.getTrampa(baseWorldX, worldY));
                        break;
                    case 'X':
                        nivel.agregarObstaculo(fabricaEntidades.getParedDestructible(baseWorldX, worldY));
                        break;
                    case 'Q':
                        nivel.agregarPlataforma(fabricaEntidades.getPlataformaQuebradiza(baseWorldX, worldY, puntaje));
                        break;

                    default:
                        break;
                }
            }
        }
    }

}
