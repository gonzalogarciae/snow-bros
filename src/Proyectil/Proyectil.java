package Proyectil;

import Fabricas.Sprites;

public class Proyectil extends Entidad implements Visitor{

    public Proyectil(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

}