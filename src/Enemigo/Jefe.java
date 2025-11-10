package Enemigo;

import Fabricas.Sprites;

public abstract class Jefe extends CongelableVisitable {

    protected int contadorDisparo;
    protected int frecuenciaDisparo;


    public Jefe(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        this.puntajeEmpujado = 5000;
        this.puntajeCongelado = 1000;
        contadorDisparo = 0;
        frecuenciaDisparo = 150;
    }

    protected void contarDisparosLanzados(){
        if (!detenido) {
            contadorDisparo++;
            if (contadorDisparo % 60 == 0) {
                System.out.println("[RANA] Contador: " + contadorDisparo + " / " + frecuenciaDisparo);
            }
        }
    }

    public void congelar(int danio){
        sumarDisparosRecibidos(danio);
        detenerPor(4000);
        if(disparosRecibidos >= 7){
            nivel.getJugador().setPuntaje(puntajeCongelado);
        }
    }

    public void sumarDisparosRecibidos(int n){
        if(disparosRecibidos<8){
            disparosRecibidos += n;
        }
    }


}