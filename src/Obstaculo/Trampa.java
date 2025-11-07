package Obstaculo;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;

public class Trampa extends Obstaculo{

    public Trampa(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX, posicionY, 66, 59); 
    }
    
   public void visit(Jugador jugador){
        if (!jugador.esInvencible()) {
                jugador.setVidas(-1);
                jugador.respawn();
            }
   }
   
    public void visit(ProyectilDeNieve b){
        //hacer
    }

    @Override
    public void visit(RanaDeFuego r) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(TrollAmarillo t) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(DemonioRojo d) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Fantasma f) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Calabaza c) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Moghera m) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Kamakichi k) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
}