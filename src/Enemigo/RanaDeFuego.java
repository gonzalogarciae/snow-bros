package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.BolaDeNieve;
import Visitor.Visitor;

public class RanaDeFuego extends CongelableVisitable {
    protected int distanciaAlPiso;
    public RanaDeFuego(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY, 150, 300, 0);
        distanciaAlPiso=20;
        hitbox = new HitBox(posicionX, posicionY, 71, 66); 
    }
    public int getDistanciaAlPiso(){
        return distanciaAlPiso;
    }
    public int getPosicionY(){
        return posicionY+distanciaAlPiso;
    }
    public void visit(Jugador jugador){
        jugador.setVidas(-1);
        jugador.detenerPor(2000);
    }
     
    public void lanzarHabilidad(){
        //hacer
    }

    public void accept(Visitor c){
        c.visit(this);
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

    public void congelar(){
        disparosRecibidos++;
        detenerPor(2000);
        if (disparosRecibidos > 3) {
            System.out.println("[BOLA GRANDE] Congelando a: " + getClass().getSimpleName());
            this.detenido = true;
            this.misSprites.setEstadoActual(0);
            disparosRecibidos = 0;
            notificarObservers();
        }
    }
}