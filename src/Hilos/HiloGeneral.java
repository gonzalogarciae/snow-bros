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
        running = true;
        lastTime = System.nanoTime();
       while (running) {
        long start = System.nanoTime();

        long now = System.nanoTime();
        int deltaMs = (int) ((now - lastTime) / 1_000_000);
        lastTime = now;

        juego.moverJugador();
        juego.moverEnemigos();
        juego.moverPlataformas();
        juego.detectarColisiones();
        juego.actualizarTiempo(deltaMs);


        for (Enemigo enemigo : juego.getNivel().getEnemigos()) {
            enemigo.actualizarDetencion(16);
        }

        long end = System.nanoTime();
        System.out.println("Frame time: " + (end - start) / 1_000_000 + " ms");

        try {
            Thread.sleep(16); // ~60 FPS
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
      }
   }

}
