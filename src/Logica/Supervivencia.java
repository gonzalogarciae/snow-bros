package Logica;

public class Supervivencia implements ModoJuego {
    
    protected static final int PUNTAJE_OBJETIVO = 4500;
    protected int nivel = 0;
    protected String ruta = "src/Parser/SUPERVIVENCIA/";
    protected int tiempoRestanteMs;
    protected static final int TIEMPO_INICIAL_MS = 300_000;
    

    @Override
    public String getNombre() {
        return "Supervivencia";
    }

    @Override
    public int getNumeroNivel() {
        return nivel + 1; 
    }

    public int getTiempoRestante(){
        return tiempoRestanteMs / 1000;
    }

    @Override
    public String obtenerNivelActual() {
        return ruta + "FLOOR_" + nivel + ".txt";
    }

    @Override
    public void siguienteNivel() {
        ++nivel;
    }

    @Override
    public void inicializar(Jugador jugador) {
        jugador.setVidas(1); 
        jugador.setPuntaje(0);
        this.tiempoRestanteMs = TIEMPO_INICIAL_MS;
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
        return jugador.getVidas() <= 0; 
    }

}
