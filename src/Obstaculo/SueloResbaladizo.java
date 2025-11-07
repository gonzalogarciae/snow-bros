package Obstaculo;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;

//suelo resbaladizo solo actua como sprite la verdadera deteccion de la colision se hace en plataformaEstatica

public class SueloResbaladizo extends Obstaculo {

    protected int distanciaAlPiso;

    public SueloResbaladizo(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
        // distanciaAlPiso=-31;
        hitbox = new HitBox(posicionX, posicionY, 50, 20);
    }

    public int getDistanciaAlPiso() {
        return distanciaAlPiso;
    }

    public int getPosicionY() {
        return posicionY + distanciaAlPiso;
    }

    public void visit(Jugador j) {
    }

    @Override
    public void visit(RanaDeFuego r) {
    }

    @Override
    public void visit(TrollAmarillo t) {
    }

    @Override
    public void visit(DemonioRojo d) {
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
