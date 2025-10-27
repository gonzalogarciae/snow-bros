package Proyectil;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.Jugador;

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

    @Override
    public void visit(Jugador j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Fantasma f) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(BolaDeNieve b) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
}