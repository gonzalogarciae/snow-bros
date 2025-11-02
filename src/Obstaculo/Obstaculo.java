package Obstaculo;

import Fabricas.Sprites;
import Logica.Entidad;
import Logica.HitBox;
import Visitor.Visitor;

public abstract class Obstaculo extends Entidad implements Visitor{

    public Obstaculo(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        //hitbox = new HitBox(posicionX, posicionY, 100, 36); 
    }

}