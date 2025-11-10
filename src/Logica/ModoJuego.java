package Logica;

public interface ModoJuego {

    public void inicializar(Jugador jugador);
    public void actualizar(int deltaMs);
    public boolean verificarCondicionVictoria(Jugador jugador);
    public boolean verificarCondicionDerrota(Jugador jugador);

    public String getNombre();
    public String obtenerNivelActual();
    public void siguienteNivel();
    public int getTiempoRestante();
    public int getNumeroNivel();

}
