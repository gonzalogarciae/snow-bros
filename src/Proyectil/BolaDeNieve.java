package Proyectil;

import Enemigo.*;
import Fabricas.Sprites;
import Visitor.Visitor;

public class BolaDeNieve extends Proyectil{

    public BolaDeNieve(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

    public void visit(RanaDeFuego r){

    }

    public void visit(TrollAmarillo t){

    }

    public void visit(DemonioRojo d){

    }

    public void visit(Calabaza c){

    }

    public void visit(Moghera m){

    }

    public void visit(Kamakichi k){

    }
}