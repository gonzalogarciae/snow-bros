package Proyectil;

import Enemigo.*;
import Fabricas.*;
import Logica.Jugador;
import Visitor.Visitor;

public class BolaDeFuego extends Proyectil{

    public BolaDeFuego(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        velocidad = 5; 
    }

    @Override
    public void mover() {
        if (direccion == -1) {
            moverIzquierda();
        } else {
            moverDerecha();
        }
        
        misSprites.setEstadoActual(direccion);
        hitbox.actualizar(posicionX, posicionY);
        desactivarProyectilSobreLimites();
        notificarObservers();
    }

    @Override
    public void accept(Visitor c){
        
    }

    @Override
    public void visit(Jugador jugador) {
        if (!eliminado) {
            if(!jugador.esInvencible()){
                jugador.setVidas(-3);
                jugador.respawn();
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
        if (!eliminado) {
            marcarParaEliminacion();
            b.marcarParaEliminacion();
        }
    }
}