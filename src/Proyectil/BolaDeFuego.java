package Proyectil;

import Fabricas.Sprites;
import Visitor.Visitor;

public class BolaDeFuego extends Proyectil{

    public BolaDeFuego(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

    public void accept(Visitor c){
        //hacer
    }
}