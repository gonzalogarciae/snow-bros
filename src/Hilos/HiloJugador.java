package Hilos;

import Logica.Juego;

public class HiloJugador extends Thread{
    
    protected Juego juego;

    public HiloJugador(Juego juego){
        this.juego = juego;
    }

    public void run(){
        while(true){
            //if(!juego.JugadorEstaColisionando())
juego.JugadorEstaColisionando();
               juego.moverJugador();
            try {
                sleep(16);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }

}
