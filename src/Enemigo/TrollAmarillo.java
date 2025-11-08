package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;
import Visitor.Visitor;

public class TrollAmarillo extends CongelableVisitable {

    protected int distanciaAlPiso;
    protected int puntajeEmpujado = 300;
    protected int puntajeCongelado = 500;
    

    public TrollAmarillo(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        distanciaAlPiso=20;
        velocidad = 2;
        enSuelo = false;
        estaCayendo = true;
        hitbox = new HitBox(posicionX, posicionY, 98, 71); 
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
            empujarBolaDeNieve(jugador);
        }
    }

    public void accept(Visitor c){
        c.visit(this);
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

    public void visit(Fantasma f){
        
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

    public int getYBase() {
        return posicionY + distanciaAlPiso;
    }



}