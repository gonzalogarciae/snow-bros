package Enemigo;

import Fabricas.Sprites;

public abstract class Jefe extends CongelableVisitable {
    protected int puntajeEmpujado = 5000;
    protected int puntajeCongelado = 1000;

    public Jefe(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

    public void sumarDisparosRecibidos(int n){
        if(disparosRecibidos<8){
            disparosRecibidos += n;
        }
    }

    public void congelar(int danio){
        sumarDisparosRecibidos(danio);
        detenerPor(4000);
        System.out.println("Disparos recibidos al Kamakichi: " + disparosRecibidos);
    }

    public int getPuntajeCongelado(){
        return puntajeCongelado;
    }

    public int getPuntajeEmpujado(){
        return puntajeEmpujado;
    }

}