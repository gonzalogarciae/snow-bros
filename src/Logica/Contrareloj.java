package Logica;

public class Contrareloj implements ModoJuego {
    
    private static final int TIEMPO_INICIAL_MS = 180_000; 
    private int tiempoRestanteMs;
    private int nivel = 0;
    private String ruta = "src/Parser/CONTRARELOJ/";
    
    @Override
    public void inicializar(Jugador jugador) {
        jugador.setVidas(3);
        jugador.setPuntaje(0);
        this.tiempoRestanteMs = TIEMPO_INICIAL_MS;
        System.out.println("[MODO CONTRARELOJ] Inicializado - " + TIEMPO_INICIAL_MS + " segundos, 3 vidas");
    }
    
    @Override
    public void actualizar(int deltaMs) {
        if (tiempoRestanteMs > 0) {
            tiempoRestanteMs -= deltaMs;
        }
        if (tiempoRestanteMs < 0) {
            tiempoRestanteMs = 0;
            System.out.println("[DEBUG] tiempoRestanteMs: " + tiempoRestanteMs);
        }
    }
    
    @Override
    public boolean verificarCondicionVictoria(Jugador jugador) {
        return false; 
    }
    
    @Override
    public boolean verificarCondicionDerrota(Jugador jugador) {
        return (jugador.getVidas() <= 0 && !jugador.estaVivo()) 
               || tiempoRestanteMs <= 0;
    }
    
    public int getTiempoRestante() {
        return tiempoRestanteMs/ 1000;
    }
    
    @Override
    public String getNombre() {
        return "Contrareloj";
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
