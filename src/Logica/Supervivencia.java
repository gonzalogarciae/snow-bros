package Logica;

public class Supervivencia implements ModoJuego {
    
    private static final int PUNTAJE_OBJETIVO = 4500;

    private int nivel = 0;
    private String ruta = "src/Parser/SUPERVIVENCIA/";
    
    @Override
    public void inicializar(Jugador jugador) {
        jugador.setVidas(1); // ¡UNA SOLA VIDA!
        jugador.setPuntaje(0);
        System.out.println("[MODO SUPERVIVENCIA] Inicializado - 1 vida, objetivo: " + PUNTAJE_OBJETIVO);
    }
    
    @Override
    public void actualizar(int deltaMs) {
        // Podría aumentar dificultad progresivamente
    }
    
    @Override
    public boolean verificarCondicionVictoria(Jugador jugador) {
        return jugador.getPuntaje() >= PUNTAJE_OBJETIVO;
    }
    
    @Override
    public boolean verificarCondicionDerrota(Jugador jugador) {
        return !jugador.estaVivo(); // Sin segundas oportunidades
    }
    
    @Override
    public String getNombre() {
        return "Supervivencia";
    }

    @Override
    public String obtenerNivelActual() {
        return ruta + "FLOOR_" + nivel + ".txt";
    }

    @Override
    public String obtenerSiguienteNivel() {
        return ruta + "FLOOR_" + ++nivel + ".txt";
    }

}
