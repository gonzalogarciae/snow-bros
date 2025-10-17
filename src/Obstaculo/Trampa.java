package Obstaculo;

import Fabricas.Sprites;
import Logica.Jugador;
import Proyectil.BolaDeNieve;

public class Trampa extends Obstaculo{

    public Trampa(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

    public void visit(Jugador j){
        //hacer
    }

    public void visit(BolaDeNieve b){
        //hacer
    }
}