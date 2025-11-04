package Hilos;

import Enemigo.Enemigo;
import Logica.Juego;

public class HiloGeneral extends Thread {

    protected final Juego juego;
    protected long lastTime;
    protected boolean running=false;

    public HiloGeneral(Juego juego) {
        this.juego = juego;
    }

    public void detener(){
        running  = false;
    }
   
    @Override
    public void run() {
        lastTime = System.nanoTime();

        while (true) {
            long now = System.nanoTime();
            int deltaMs = (int) ((now - lastTime) / 1_000_000);
            lastTime = now;

            juego.moverJugador();
            juego.moverEnemigos();
            juego.moverPlataformas();
            juego.detectarColisiones();
            juego.actualizarTiempo(deltaMs);

            for (Enemigo enemigo: juego.getNivel().getEnemigos()){
                enemigo.actualizarDetencion(16);
            }
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
