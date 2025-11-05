package Logica;

public class Clasica implements ModoJuego {

    private int nivel = 0;
    private String ruta = "src/Parser/CLASICA/";
    
    @Override
    public void inicializar(Jugador jugador) {
        jugador.setVidas(3);
        jugador.setPuntaje(0);
        System.out.println("[MODO CLÁSICO] Inicializado - 3 vidas");
    }
    
    @Override
    public void actualizar(int deltaMs) {
        // No hace nada en clásico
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

    @Override
    public String obtenerSiguienteNivel() {
        return ruta + "FLOOR_" + ++nivel + ".txt";
    }
}
