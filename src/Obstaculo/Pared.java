package Obstaculo;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;

public class Pared extends Obstaculo{

    public Pared(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

    public void visit(Jugador j){
        //hacer
    }

    public void visit(ProyectilDeNieve b){
        //hacer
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
}