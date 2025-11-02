package Hilos;

import Logica.Juego;

public class HiloJugador extends Thread{
    
    protected Juego juego;
    private int contadorFrames = 0;
    protected volatile boolean running = true;

    public HiloJugador(Juego juego){
        this.juego = juego;
    }
     public void detener() {
        running = false;
    }

    public void run(){
        while(true){
            juego.getNivel().getJugador().actualizarDetencion(16);
            juego.moverJugador();
            contadorFrames++;
            if (contadorFrames >= 60) {
                juego.actualizarTiempo();
                contadorFrames = 0; 
            }
            try {
                sleep(16);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }   
    }    
}
    
