package Hilos;

import Logica.Juego;

public class HiloGeneral extends Thread {

    protected final Juego juego;
    protected long lastTime;
    protected boolean running = false;

    public HiloGeneral(Juego juego) {
        this.juego = juego;
    }

    public void detener() {
        running = false;
        interrupt(); 
    }

    @Override
    public void run() {
        running = true;
        lastTime = System.nanoTime();

        final int targetFPS = 60; // FPS objetivo
        final long optimalTime = 1_000_000_000 / targetFPS; // tiempo óptimo por frame en nanosegundos

        // Variables para contar FPS
        long timer = System.currentTimeMillis();
        int frames = 0;

        while (running) {
            long start = System.nanoTime();

            // Calcular delta en milisegundos
            long now = System.nanoTime();
            int deltaMs = (int) ((now - lastTime) / 1_000_000);
            lastTime = now;

            // actualizo la logica del juego
            juego.actualizar(deltaMs);

            // cuento los frames
            frames++;

            // por segundo muestra FPS
            if (System.currentTimeMillis() - timer >= 1000) {
                System.out.println("FPS: " + frames);
                frames = 0;
                timer += 1000;
            }

            // Tiempo de frame y dormir hilo para capear FPS
            long frameTime = System.nanoTime() - start;
            long sleepTime = (optimalTime - frameTime) / 1_000_000;

            if (sleepTime > 0) {
                try {
                    Thread.sleep(sleepTime);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }
}
