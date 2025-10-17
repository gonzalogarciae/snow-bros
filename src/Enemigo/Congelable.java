package Enemigo;

import Fabricas.Sprites;

public class Congelable extends Enemigo implements Visitable{

    protected int disparosRecibidos = 5;

    public Congelable(Sprites sprites, int posicionX, int posicionY, int puntajeEmpujado, int puntajeCongelado){){
        super(sprites, posicionX, posicionY, puntajeEmpujado, puntajeCongelado);
    }
    public void accept(Colisionable c){
        //hacer
    }
}