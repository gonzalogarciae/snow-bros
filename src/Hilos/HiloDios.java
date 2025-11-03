package Hilos;

import Logica.Juego;

public class HiloDios extends Thread {

    private final Juego juego;
    private long lastTime;

    protected volatile boolean running = true;

    public HiloDios(Juego juego) {
        this.juego = juego;
    }

    public void detener()
    {
       running  = false;
    }

    @Override
    public void run() {
        lastTime = System.nanoTime();

        while (running) {
            long now = System.nanoTime();
            int deltaMs = (int) ((now - lastTime) / 1_000_000);
            lastTime = now;

            juego.moverJugador();
            juego.moverEnemigos();

            //actualiza estados timers internos de todas las entidades
            juego.actualizarTiempo(deltaMs);

            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
