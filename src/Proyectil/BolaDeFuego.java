package Proyectil;

import Fabricas.Sprites;

public class BolaDeFuego extends Proyectil{

    public BolaDeFuego(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

    public void accept(Visitor c){
        //hacer
    }
}