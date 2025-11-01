package Enemigo;

import Fabricas.Sprites;

public abstract class Jefe extends Congelable {
    protected int puntajeEmpujado = 5000;
    protected int puntajeCongelado = 1000;

    public Jefe(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

    public int getPuntajeCongelado(){
        return puntajeCongelado;
    }

    public int getPuntajeEmpujado(){
        return puntajeEmpujado;
    }

}