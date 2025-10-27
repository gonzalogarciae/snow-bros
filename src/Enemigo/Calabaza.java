package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.BolaDeNieve;
import Visitor.Visitor;

public class Calabaza extends Congelable {

    public Calabaza(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY, 200, 400, 0);
        hitbox = new HitBox(posicionX, posicionY, 50, 100); 
    }

    public void lanzarHabilidad(){
        //hacer
    }

    public void accept(Visitor c){
        //hacer
    }

    public void visit(Jugador j){
        //hacer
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
