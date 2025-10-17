package Obstaculo;

import Fabricas.Sprites;

public class SueloRebaladizo extends Obstaculo{
    //le da 5 de velocidad a jugador

    public SueloRebaladizo(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

    public void visit(Jugador j){
        //hacer
    }
}