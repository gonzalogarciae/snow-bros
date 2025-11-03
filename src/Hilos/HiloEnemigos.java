package Hilos;

import Enemigo.Enemigo;
import Proyectil.Proyectil;
import Logica.Juego;
import java.util.Iterator; 

public class HiloEnemigos extends Thread{
    protected Juego juego;
    protected volatile boolean running = true;

    public HiloEnemigos(Juego juego){
        this.juego = juego;
    }

    public void detener() {
        running = false;
    }
    
    public void run(){
        while(true){
/*            for (Enemigo enemigo: juego.getNivel().getEnemigos()){*/
                /*enemigo.actualizarDetencion(16);*/
            /*}*/

            /*for (Proyectil proyectil : juego.getNivel().getProyectiles()) {*/
            /*proyectil.prepararNuevoFrame();*/
            /*}*/
            
            /*Iterator<Proyectil> iterador = juego.getNivel().getProyectiles().iterator();*/
            /*while (iterador.hasNext()) {*/
                /*Proyectil proyectil = iterador.next();*/
                /*if (proyectil.debeEliminarse()) {*/
                    /*iterador.remove(); */
                /*}*/
            /*}*/
            /*juego.moverEnemigos();*/
            /*try {*/
                /*sleep(12);*/
            /*} catch (InterruptedException e) {*/
                /*e.printStackTrace();*/
            /*}*/
        }   
    }
}
