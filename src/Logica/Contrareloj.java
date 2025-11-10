package Logica;

public class Contrareloj implements ModoJuego {
    
    protected static final int TIEMPO_INICIAL_MS = 70_000; 
    protected int tiempoRestanteMs;
    protected int nivel = 0;
    protected String ruta = "src/Parser/CONTRARELOJ/";
    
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
        return (jugador.getVidas() > 0 && jugador.estaVivo()) && tiempoRestanteMs > 0;
    }
    
    @Override
    public boolean verificarCondicionDerrota(Jugador jugador) {
        return (jugador.getVidas() <= 0 && !jugador.estaVivo()) || tiempoRestanteMs <= 0;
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
    public int getNumeroNivel() {
        return nivel + 1; 
    }


    @Override
    public void siguienteNivel() {
        ++nivel;
        this.tiempoRestanteMs = TIEMPO_INICIAL_MS;
    }
}
