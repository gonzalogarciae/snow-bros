package Obstaculo;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;

public class Escalera extends Obstaculo {

    public Escalera(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX +40, posicionY, 4, 60);
    }

    @Override
    public void visit(Jugador j) {
        if(j.isEstaCayendo())
        j.subiendoEscalera=true;
        j.bajarPorEscalera=true;
        j.setEnEscalera(getPosicionY() - hitbox.getAlto(), getPosicionY() + j.getHitBox().getAlto());
        
    }

    @Override
    public void visit(RanaDeFuego r) {
        // r.setEnEscalera(getPosicionY() - hitbox.getAlto(), getPosicionY() +
        // r.getHitBox().getAlto());
    }

    @Override
    public void visit(TrollAmarillo t) {

    }

    @Override
    public void visit(DemonioRojo d) {
        int baseEscalera = getPosicionY() - hitbox.getAlto();
        int topEscalera = getPosicionY() + d.getHitBox().getAlto();
        d.setEnEscalera(baseEscalera, topEscalera);
    }

    @Override
    public void visit(Fantasma f) {

    }

    @Override
    public void visit(Calabaza c) {

    }

    @Override
    public void visit(Moghera m) {

    }

    @Override
    public void visit(Kamakichi k) {

    }

    @Override
    public void visit(ProyectilDeNieve b) {

    }

}
