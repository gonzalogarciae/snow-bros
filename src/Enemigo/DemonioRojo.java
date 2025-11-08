package Enemigo;

import Fabricas.Sprites;
import Logica.*;
import Proyectil.ProyectilDeNieve;
import Visitor.Visitor;

public class DemonioRojo extends CongelableVisitable {
    protected int distanciaAlPiso;
    protected int puntajeEmpujado = 150;
    protected int puntajeCongelado = 300;

    public DemonioRojo(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        distanciaAlPiso=12;
        hitbox = new HitBox(posicionX, posicionY, 66, 59); 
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
   
    public void mover(){
        if (detenido) {
            return; 
        }
        if(!detenido){
            contadorCambioDireccion++;
            if (contadorCambioDireccion >= intervaloAleatorio) {
                if (random.nextDouble() < 0.3) { 
                    cambiarDireccion();
                }
                contadorCambioDireccion = 0;
                intervaloAleatorio = random.nextInt(200) + 100;
            }
            moverHorizontalmente();
            
            if (direccionEnX != direccionAnterior) {
                direccionAnterior = direccionEnX;
            }
            
            this.misSprites.setEstadoActual(direccionEnX);
            hitbox.actualizar(getPosicionX(), getPosicionY());
            notificarObservers();
        }
    }
    
    @Override
    public void visit(Jugador jugador) {
        if (!detenido) {
            if (!jugador.esInvencible()) {
                jugador.setVidas(-1);
                jugador.respawn();
            }
        }

        if(congelado){
            empujarBolaDeNieve(jugador);
        }
    }

    public void visit(RanaDeFuego r){
        if(congelado){
            r.eliminarYTransformarEnFruta();
            this.eliminarYTransformarEnFruta();
 
        } else {
            if (puedeColisionarConEnemigo()) {
                cambiarDireccion();
                r.cambiarDireccion();
                posicionX += 5;
                tiempoUltimaColisionEnemigo = System.currentTimeMillis();
            }
        }
    }

    public void visit(TrollAmarillo t){
        if(congelado){
            t.eliminarYTransformarEnFruta();
            this.eliminarYTransformarEnFruta();
        } else {
            if (puedeColisionarConEnemigo()) {
                cambiarDireccion();
                t.cambiarDireccion();
                tiempoUltimaColisionEnemigo = System.currentTimeMillis();
            }
        }   
    }

    public void visit(DemonioRojo d){
        if(congelado){
            d.eliminarYTransformarEnFruta();
            this.eliminarYTransformarEnFruta();
            
        } else {
            if (this == d) 
                return;

            if (this.posicionX <= d.posicionX && puedeColisionarConEnemigo()) {
                cambiarDireccion();
                d.cambiarDireccion();
                posicionX -= 3;
                d.posicionX += 3;
                tiempoUltimaColisionEnemigo = System.currentTimeMillis();
            }
        }
    }

    public void visit(Fantasma f){
        if (puedeColisionarConEnemigo()) {
            cambiarDireccion();
            f.cambiarDireccion();
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
    }

    public void visit(Calabaza c){

    }

    public void visit(ProyectilDeNieve b){

    }

    @Override
    public void visit(Moghera m) {
    }

    @Override
    public void visit(Kamakichi k) {
    }

    @Override
    public void accept(Visitor c){
        c.visit(this);
    }

    
}
