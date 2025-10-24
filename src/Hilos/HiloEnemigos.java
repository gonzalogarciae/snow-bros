package Hilos;

import Logica.Juego;

public class HiloEnemigos extends Thread{
    protected Juego juego;

    public HiloEnemigos(Juego juego){
        this.juego = juego;
    }

    public void run(){
        while(true){
            juego.moverEnemigos();
            try {
                sleep(12);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }   
    }    
}
