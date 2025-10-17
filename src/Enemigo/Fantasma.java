package Enemigo;

import Fabricas.Sprites;
import Logica.Jugador;

public class Fantasma extends Enemigo {

    public Fantasma(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY, 0, 0, 0);
    }

    public void visit(Jugador j){
        //hacer
    }

    public void visit(RanaDeFuego r){
        //hacer
    }

    public void visit(TrollAmarillo t){
        //hacer
    }

    public void visit(DemonioRojo d){
        //hacer
    }

    public void visit(Fantasma f){
        //hacer
    }

    public void visit(Calabaza c){
        //hacer
    }
}