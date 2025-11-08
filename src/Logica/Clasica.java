package Logica;

public class Clasica implements ModoJuego {

    private int nivel = 0;
    private String ruta = "src/Parser/CLASICA/";
    private static final int TIEMPO_INICIAL_MS = 300_000;
    private int tiempoRestanteMs;
    
    @Override
    public void inicializar(Jugador jugador) {
        jugador.setVidas(3);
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
        return false; // Implementar cuando tengas meta
    }
    
    @Override
    public boolean verificarCondicionDerrota(Jugador jugador) {
        return jugador.getVidas() <= 0 && !jugador.estaVivo();
    }
    
    @Override
    public String getNombre() {
        return "Clásico";
    }

    @Override
    public String obtenerNivelActual() {
        return ruta + "FLOOR_" + nivel + ".txt";
    }

    //@Override
    //public String obtenerSiguienteNivel() {
        //return ruta + "FLOOR_" + ++nivel + ".txt";
    //}


    @Override
    public void siguienteNivel() {
        ++nivel;
    }

    public int getTiempoRestante() {
       return tiempoRestanteMs / 1000;
    }
}
