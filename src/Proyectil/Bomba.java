package Proyectil;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Visitor.Visitor;

public class Bomba extends Proyectil{

    public Bomba(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX, posicionY, 64, 50); 
    }

    @Override
    public void accept(Visitor c){

    }

    @Override
    public void visit(Jugador j) {
        if (!eliminado) {
            if(!j.esInvencible()){
                j.setVidas(-3);
                j.respawn();
                marcarParaEliminacion();
            }
        }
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