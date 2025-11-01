package Logica;

import java.util.*;
import java.io.*;
import Grafica.ConstantesValidacion;

public class Top5Usuarios {
        protected ArrayList<Usuario> jugadores;
        private static final String archivo = "Posiciones/Posiciones.txt";;
        protected Usuario jugador;
        protected Usuario jugadorMenor;

        public Top5Usuarios() {
            jugadores = cargarDesdeArchivo();
            ordenarYLimitarJugadores();
        }

        public void agregarAlTop5(String nombre, int puntuacion) {
            int indiceJugador = encontrarJugadorPorNombre(nombre);

            if (indiceJugador != ConstantesValidacion.FUERA_DE_RANGO) {
                actualizarPuntajeSiEsMayor(indiceJugador, puntuacion);
            } else {
                agregarNuevoJugadorSiCorresponde(nombre, puntuacion);
            }

            ordenarYLimitarJugadores();
            guardarEnArchivo();
        }

        public ArrayList<Usuario> mostrarTop5() {
            return jugadores;
        }

        private void actualizarPuntajeSiEsMayor(int indiceJugador, int puntuacion) {
            jugador = jugadores.get(indiceJugador);
            if (puntuacion > jugador.getPuntaje()) {
                jugador.setPuntaje(puntuacion);
            }
        }

        private void agregarNuevoJugadorSiCorresponde(String nombre, int puntuacion) {
            if (jugadores.size() < ConstantesValidacion.MAXIMO_JUGADORES_RANKING) {
                jugadores.add(new Usuario(nombre, puntuacion));
            } else {
                reemplazarJugadorSiEsNecesario(nombre, puntuacion);
            }
        }

        private void reemplazarJugadorSiEsNecesario(String nombre, int puntuacion) {
            jugadorMenor = jugadores.get(jugadores.size() - 1);
            if (puntuacion > jugadorMenor.getPuntaje()) {
                jugadores.set(jugadores.size() - 1, new Usuario(nombre, puntuacion));
            }
        }


        private void ordenarYLimitarJugadores() {
            jugadores.sort(Comparator.comparingInt(Usuario::getPuntaje).reversed());
            if (jugadores.size() > ConstantesValidacion.MAXIMO_JUGADORES_RANKING) {
                jugadores = new ArrayList<>(jugadores.subList(ConstantesValidacion.MINIMO_JUGADORES_RANKING, ConstantesValidacion.MAXIMO_JUGADORES_RANKING));
            }
        }


        private int encontrarJugadorPorNombre(String nombre) {
            int indiceJugador = ConstantesValidacion.FUERA_DE_RANGO;

            for (int i = 0; i < jugadores.size(); i++) {
                if (jugadores.get(i).getUsuario().equalsIgnoreCase(nombre)) {
                    indiceJugador = i;
                }
            }

            return indiceJugador;
        }

        private ArrayList<Usuario> cargarDesdeArchivo() {
            ArrayList<Usuario> lista = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    String[] datos = linea.split(",");
                    if (datos.length == 2) {
                        lista.add(new Usuario(datos[0].trim(), Integer.parseInt(datos[1].trim())));
                    }
                }
            } catch (Exception e) {
            
        }
        return lista;
    }

    private void guardarEnArchivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (Usuario u : jugadores) {
                bw.write(u.getUsuario() + "," + u.getPuntaje() + "\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
   
