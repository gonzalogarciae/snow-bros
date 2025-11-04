package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;
import Visitor.Visitor;

public class Moghera extends Jefe {

    public Moghera(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX, posicionY, 142, 100);
    }

    public void visit(Jugador jugador) {
        if(!jugador.esInvencible()){
            jugador.setVidas(-1);
            jugador.respawn();
        }
    }

    public void accept(Visitor c) {
        c.visit(this);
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
        // TODO Auto-generated method stub
        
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