package Obstaculo;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.Jugador;
import Logica.Nivel;
import Proyectil.ProyectilDeNieve;

public class ParedDestructible extends Obstaculo{
    
    protected int puntaje = 150;
    protected int disparosRecibidos = 0;
    protected Enemigo enemigo;
    protected Nivel nivel;

    public ParedDestructible(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        hitbox = new Logica.HitBox(posicionX, posicionY, 70, 76);
    }

    public void setDisparosRecibidos(int disparos){
        this.disparosRecibidos += disparos;
    }

    public int getDisparosRecibidos(){
        return disparosRecibidos;
    }

    public int getPuntaje(){
        return puntaje;
    }

    @Override
    public void visit(Jugador j){
         int jugadorPosX = j.getPosicionX();
            int mitadAnchoJugador = j.getHitBox().getAncho() / 2;
            int margen = 5;

            int paredIzquierda = getXSuperficieParedIzquierda();
            int paredDerecha = getXSuperficieParedDerecha();

            //Pared izquierda
            if (j.estadoDireccion.getDireccion() > 0) {
                int bordeDerechoJugador = jugadorPosX + mitadAnchoJugador;
                if (bordeDerechoJugador >= paredIzquierda - margen && jugadorPosX < paredIzquierda) {
                    if (j.isEstaCayendo() && j.getVelocidadY() < 0) {
                        j.setVelocidadY(0);
                    }
                    j.setPosicionX(paredIzquierda - mitadAnchoJugador - 1);
                    j.getHitBox().actualizar(j.getPosicionX(), j.getPosicionY());
                    j.bloqueadoPorParedIzquierda();
                    return;
                }
            }

            //Pared Derecha
            if (j.estadoDireccion.getDireccion() < 0) {
                int bordeIzquierdoJugador = jugadorPosX - mitadAnchoJugador;

                if (bordeIzquierdoJugador < paredDerecha && jugadorPosX > paredDerecha) {
                    j.setPosicionX(paredDerecha + mitadAnchoJugador + 1);
                    j.getHitBox().actualizar(j.getPosicionX(), j.getPosicionY());
                    j.bloqueadoPorParedDerecha();
                }
            }
    }

    public void visit(ProyectilDeNieve b){
       
    }

    @Override
    public void visit(RanaDeFuego r) {
         if(r.getCongelado()){
          nivel.eliminarEnemigo(r);
          nivel.eliminarObstaculo(this);
          System.out.println("colicion de bola con pared");
        } 


       
    }

    @Override
    public void visit(TrollAmarillo t) {
         if(t.getCongelado()){
          nivel.eliminarEnemigo(t);
          nivel.eliminarObstaculo(this);
          System.out.println("colicion de bola con pared");
        } 
        
    }

    @Override
    public void visit(DemonioRojo d) {
        if(d.getCongelado()){
            nivel.eliminarEnemigo(d);
            nivel.eliminarObstaculo(this);
        } 
    }

    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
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