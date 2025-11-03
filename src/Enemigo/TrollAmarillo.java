package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.BolaDeNieve;
import Visitor.Visitor;

public class TrollAmarillo extends CongelableVisitable {

    protected int distanciaAlPiso;
    protected int puntajeEmpujado = 300;
    protected int puntajeCongelado = 500;

    public TrollAmarillo(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        distanciaAlPiso=20;
        hitbox = new HitBox(posicionX, posicionY, 98, 71); 
    }

    public int getDistanciaAlPiso(){
        return distanciaAlPiso;
    }

    public int getPosicionY(){
        return posicionY+distanciaAlPiso;
    }

    public int getPuntajeCongelado(){
        return puntajeCongelado;
    }

    public int getPuntajeEmpujado(){
        return puntajeEmpujado;
    }

    public void visit(Jugador jugador){
        if(!detenido){
            if(!jugador.esInvencible()){
                jugador.setVidas(-1);
                jugador.respawn();
        }
        }
    }

    public void accept(Visitor c){
        c.visit(this);
    }

    public void visit(RanaDeFuego r){
        cambiarDireccion();
        r.cambiarDireccion();
    }

    public void visit(TrollAmarillo t){
        cambiarDireccion();
        t.cambiarDireccion();
    }

    public void visit(DemonioRojo d){
        cambiarDireccion();
        d.cambiarDireccion();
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
}