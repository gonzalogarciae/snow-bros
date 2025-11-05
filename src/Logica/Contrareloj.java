package Logica;

public class Contrareloj implements ModoJuego {
    
    private static final int TIEMPO_INICIAL = 180; // 3 minutos en segundos
    private int tiempoRestante; // EL TIEMPO PERTENECE AL MODO, NO AL JUGADOR


    private int nivel = 0;
    private String ruta = "src/Parser/CONTRARELOJ/";
    
    @Override
    public void inicializar(Jugador jugador) {
        jugador.setVidas(3);
        jugador.setPuntaje(0);
        this.tiempoRestante = TIEMPO_INICIAL;
        System.out.println("[MODO CONTRARELOJ] Inicializado - " + TIEMPO_INICIAL + " segundos, 3 vidas");
    }
    
    @Override
    public void actualizar(int deltaMs) {
        // Decrementar tiempo cada segundo
        if (tiempoRestante > 0) {
            tiempoRestante--;
            System.out.println("[CONTRARELOJ] Tiempo restante: " + tiempoRestante + "s");
        }
    }
    
    @Override
    public boolean verificarCondicionVictoria(Jugador jugador) {
        return false; // Implementar cuando tengas meta
    }
    
    @Override
    public boolean verificarCondicionDerrota(Jugador jugador) {
        return (jugador.getVidas() <= 0 && !jugador.estaVivo()) 
               || tiempoRestante <= 0;
    }
    
    public int getTiempoRestante() {
        return tiempoRestante;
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
