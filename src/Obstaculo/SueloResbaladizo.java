package Obstaculo;

import Fabricas.Sprites;
import Logica.Jugador;

public class SueloResbaladizo extends Obstaculo{
    //le da 5 de velocidad a jugador

    public SueloResbaladizo(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

    public void visit(Jugador j){
        //hacer
    }
}