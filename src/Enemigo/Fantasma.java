package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.BolaDeNieve;
import Visitor.Visitor;

public class Fantasma extends Enemigo {
    protected int distanciaAlPiso;
    public Fantasma(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY, 0, 0, 0);
        distanciaAlPiso=15;
        hitbox = new HitBox(posicionX, posicionY, 50, 100); 
    }
    public int getDistanciaAlPiso(){
        return distanciaAlPiso;
    }
    public int getPosicionY(){
        return posicionY+distanciaAlPiso;
    }
    public void visit(Jugador jugador){
        jugador.setVidas(-3);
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

    public void accept(Visitor c){
        c.visit(this);
    }

    public void congelar(){
        detenerPor(2000);
        if (disparosRecibidos > 3) {
            System.out.println("[BOLA GRANDE] Congelando a: " + getClass().getSimpleName());
            misSprites.setEstadoActual(0);
        }
    }
}