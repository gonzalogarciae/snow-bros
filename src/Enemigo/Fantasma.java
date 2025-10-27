package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.BolaDeNieve;

public class Fantasma extends Enemigo {

    public Fantasma(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY, 0, 0, 0);
        hitbox = new HitBox(posicionX, posicionY, 50, 100); 
    }

    public void visit(Jugador jugador){
        jugador.decrementarVidas(3);
        jugador.detenerPor(2000);
    }

    public void visit(RanaDeFuego r){
        //hacer
    }

    public void visit(TrollAmarillo t){
        //hacer
    }

    public void visit(DemonioRojo d){
        //hacer
    }

    public void visit(Fantasma f){
        //hacer
    }

    public void visit(Calabaza c){
        //hacer
    }

    public void visit(Moghera m) {
        // TODO 
    }

    public void visit(Kamakichi k) {
        // TODO 
    }

    public void visit(BolaDeNieve b) {
        // TODO 
    }
}