package Logica;

public class Supervivencia implements ModoJuego {
    
    private static final int PUNTAJE_OBJETIVO = 4500;

    private int nivel = 0;
    private String ruta = "src/Parser/SUPERVIVENCIA/";
    private int tiempoRestanteMs;
    private static final int TIEMPO_INICIAL_MS = 300_000;
    
    @Override
    public void inicializar(Jugador jugador) {
        jugador.setVidas(1); 
        jugador.setPuntaje(0);
        this.tiempoRestanteMs = TIEMPO_INICIAL_MS;
        System.out.println("[MODO SUPERVIVENCIA] Inicializado - 1 vida, objetivo: " + PUNTAJE_OBJETIVO);
    }
    
   @Override
    public void actualizar(int deltaMs) {
        if (tiempoRestanteMs > 0) {
            tiempoRestanteMs -= deltaMs;
        }
        if (tiempoRestanteMs < 0) {
            tiempoRestanteMs = 0;
        }
    }
    
    @Override
    public boolean verificarCondicionVictoria(Jugador jugador) {
        return jugador.getPuntaje() >= PUNTAJE_OBJETIVO;
    }
    
    @Override
    public boolean verificarCondicionDerrota(Jugador jugador) {
        return !jugador.estaVivo(); 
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
    public int getNumeroNivel() {
        return nivel + 1; 
    }

    @Override
    public void siguienteNivel() {
        ++nivel;
    }

    public int getTiempoRestante(){
        return tiempoRestanteMs / 1000;
    }

}
