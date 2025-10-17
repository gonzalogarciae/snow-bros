package Proyectil;

import Fabrica.Sprites;

public class BolaDeNieve extends Proyectil{

    public BolaDeNieve(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

    public void accept(Visitor c){
        //hacer
    }
}