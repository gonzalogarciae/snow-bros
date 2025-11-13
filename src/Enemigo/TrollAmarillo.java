package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;
import Visitor.Visitor;

public class TrollAmarillo extends CongelableVisitable {

    protected int distanciaAlPiso;  

    public TrollAmarillo(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        distanciaAlPiso=20;
        velocidad = 2;
        enSuelo = false;
        estaCayendo = true;
        this.puntajeEmpujado = 300;
        this.puntajeCongelado = 500;
        hitbox = new HitBox(posicionX, posicionY, 98, 71); 
    }

    public int getDistanciaAlPiso(){
        return distanciaAlPiso;
    }

    @Override
    public int getPosicionY(){
        return posicionY + distanciaAlPiso;
    }

    @Override
    public void mover() {
        if (detenido) return;

        setEnSuelo(false);         
        actualizarFisica();        

        contadorCambioDireccion++;
        if (contadorCambioDireccion >= intervaloAleatorio) {
            if (random.nextDouble() < 0.3) {
                cambiarDireccion();
            }
            contadorCambioDireccion = 0;
            intervaloAleatorio = random.nextInt(200) + 100;
        }

        moverHorizontalmente();
        moverVerticalmente();

        if (direccionEnX != direccionAnterior) {
            direccionAnterior = direccionEnX;
        }

        misSprites.setEstadoActual(direccionEnX);
        hitbox.actualizar(getPosicionX(), getPosicionY());
        notificarObservers();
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
            if(!fueEmpujado){
                nivel.getJugador().setPuntaje(puntajeEmpujado);
                fueEmpujado = true;
            }
            empujarBolaDeNieve(jugador);
        }
    }

    @Override
    public void accept(Visitor c){
        c.visit(this);
    }

    @Override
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

    @Override
    public void visit(TrollAmarillo t){
        if(congelado){
            t.eliminarYTransformarEnFruta();
            this.eliminarYTransformarEnFruta();
        } else{
            if (this == t) return; 

            if (this.posicionX <= t.posicionX && puedeColisionarConEnemigo()) {
                cambiarDireccion();
                t.cambiarDireccion();
                posicionX -= 3;
                t.posicionX += 3;
                tiempoUltimaColisionEnemigo = System.currentTimeMillis();
            }
        }
        
    }

    @Override
    public void visit(DemonioRojo d){
        if(congelado){
            d.eliminarYTransformarEnFruta();
            this.eliminarYTransformarEnFruta();
        } else {
            if (puedeColisionarConEnemigo()) {
                cambiarDireccion();
                d.cambiarDireccion();
                posicionX += 5;
                tiempoUltimaColisionEnemigo = System.currentTimeMillis();
            }
        }
    }

    @Override
    public void visit(Fantasma f){
        
    }

    @Override
    public void visit(Calabaza c){
        
    }

    @Override
    public void visit(ProyectilDeNieve b){
        
    }

    @Override
    public void visit(Moghera m) {
        
    }

    @Override
    public void visit(Kamakichi k) {
        
    }

}