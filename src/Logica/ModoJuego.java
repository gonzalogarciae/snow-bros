package Logica;

public interface ModoJuego {


    void inicializar(Jugador jugador);
    void actualizar(int deltaMs);
    boolean verificarCondicionVictoria(Jugador jugador);
    boolean verificarCondicionDerrota(Jugador jugador);

    String getNombre();
    String obtenerNivelActual();
    String obtenerSiguienteNivel();

}
