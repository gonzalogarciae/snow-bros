package Obstaculo;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;

public class Escalera extends Obstaculo {

    public Escalera(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX + 20, posicionY, 2, 120);
    }

    @Override
    public void visit(Jugador j) {
        // maximo y minimo
        j.setEnEscalera(getPosicionY() - hitbox.getAlto(), getPosicionY() + j.getHitBox().getAlto());

    }

    @Override
    public void visit(RanaDeFuego r) {

    }

    @Override
    public void visit(TrollAmarillo t) {
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(DemonioRojo d) {
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Fantasma f) {
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Calabaza c) {
        //// TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Moghera m) {
        // TODO Auto-generated method stub
    }

    @Override
    public void visit(Kamakichi k) {
        // TODO Auto-generated method stub

    }

    @Override
    public void visit(ProyectilDeNieve b) {
        // TODO Auto-generated method stub
    }

}
