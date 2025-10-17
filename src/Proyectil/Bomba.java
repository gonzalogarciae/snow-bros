package Proyectil;

import Fabricas.Sprites;

public class Bomba extends Proyectil{

    public Bomba(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

    public void accept(Visitor c){
        //hacer
    }
}