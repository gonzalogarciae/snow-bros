package Obstaculo;

import Fabricas.Sprites;

public class Obstaculo extends Entidad implements Visitor{

    public Obstaculo(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }
}