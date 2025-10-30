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

    public void visit(Jugador jugador) {
        jugador.setVidas(-1);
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

    public void visit(BolaDeNieve b){
        //hacer
    }

    public void visit(Moghera m) {
        // TODO 
    }

    public void visit(Kamakichi k) {
        // TODO 
    }

    public void lanzarHabilidad(){
        //hacer
    }

    public void accept(Visitor c){
        //hacer
    }

    public void congelar(){
        detenerPor(2000);
        if (disparosRecibidos > 3) {
            System.out.println("[BOLA GRANDE] Congelando a: " + getClass().getSimpleName());
            misSprites.setEstadoActual(0);
        }
    }
}
