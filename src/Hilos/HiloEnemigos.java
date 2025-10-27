package Hilos;

import Enemigo.Enemigo;
import Logica.Juego;

public class HiloEnemigos extends Thread{
    protected Juego juego;

    public HiloEnemigos(Juego juego){
        this.juego = juego;
    }

    public void run(){
        while(true){
            for (Enemigo enemigo: juego.getNivel().getEnemigos()){
                enemigo.actualizarDetencion(16);
            }
            juego.moverEnemigos();
            try {
                sleep(12);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }   
    }    
}
