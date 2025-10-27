package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.BolaDeNieve;
import Visitor.Visitor;

public class RanaDeFuego extends CongelableVisitable {

    public RanaDeFuego(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY, 150, 300, 0);
        hitbox = new HitBox(posicionX, posicionY, 50, 100); 
    }

    public void lanzarHabilidad(){
        //hacer
    }

    public void accept(Visitor c){
        //hacer
    }

    public void visit(Jugador j){
        System.out.println("[COLISION] DemonioRojo golpea al Jugador");
        j.setVidas(1);
        j.detenerPor(2000);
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

    public void visit(BolaDeNieve b){
        //hacer
    }
}