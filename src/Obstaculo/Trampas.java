package Obstaculo;

import Fabricas.Sprites;

public class Trampas extends Obstaculo{

    public Trampas(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

    public void visit(Jugador j){
        //hacer
    }

    public void visit(BolaDeNieve b){
        //hacer
    }
}