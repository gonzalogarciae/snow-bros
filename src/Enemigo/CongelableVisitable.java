package Enemigo;

import Fabricas.Sprites;
import Grafica.ConstantesTeclado;
import Grafica.ConstantesVistas;
import Logica.Juego;
import Logica.Jugador;
import Logica.Nivel;
import PowerUp.*;
import Visitor.Visitable;

public abstract class CongelableVisitable extends Enemigo implements Visitable {

    protected int velocidadEmpuje = 6;
    protected int limiteIzquierdo = 0;
    protected int limiteDerecho = ConstantesVistas.PANEL_ANCHO - 100;
    protected boolean eliminado = false;
    protected boolean activa = true;
    protected boolean fueEmpujado = false;
    protected boolean enEscalera = false;
    protected boolean bajandoEscalera = false;
    protected Fruta fruta;

    public CongelableVisitable(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
    }

    public boolean getCongelado() {
        return congelado;
    }

    public boolean getEnEscalera(){
        return enEscalera;
    }

    public boolean setCongelado(boolean c) {
        return congelado = c;
    }

    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public void setBajandoEscalera(boolean bajandoEscalera) {
        this.bajandoEscalera = bajandoEscalera;
    }

    public void setEnEscalera(boolean enEscalera){
        this.enEscalera = enEscalera;
    }

    public void sumarDisparosRecibidos(int n) {
        if (disparosRecibidos < 4) {
            disparosRecibidos += n;
        }
    }

    public void marcarParaEliminacion() {
        this.eliminado = true;
    }

    public boolean debeEliminarse() {
        return eliminado;
    }

    public void congelar(int danio) {
        sumarDisparosRecibidos(danio);
        detenerPor(6000);
        this.misSprites.setEstadoActual(10 + disparosRecibidos);
        if (disparosRecibidos >= 4) {
            nivel.getJugador().setPuntaje(puntajeCongelado);
            detenido = true;
        }
        notificarObservers();
    }
    
    protected void eliminarYTransformarEnFruta() {
        transformarEnFruta();
        nivel.eliminarEnemigo(this);
        nivel.eliminarCongelableVisitable(this);
    }

    private void transformarEnFruta() {
        if (nivel == null)
            return;

        fruta = new Fruta(this.misSprites, this.posicionX, this.getPosicionY());
        nivel.agregarPowerUp(fruta);

        this.misSprites.setEstadoActual(16);
        nivel.eliminarEnemigo(this);
        nivel.eliminarCongelableVisitable(this);
        notificarObservers();
    }

    protected void generarPowerUpAleatorio() {
        if (nivel == null) {
            return;
        }

        double probabilidad = random.nextDouble();
        PowerUp powerUp = null;

        if (probabilidad < 0.30) {
           
        } else if (probabilidad < 0.75) { 
            this.misSprites.setEstadoActual(17);
            powerUp = new PocionVerde(this.misSprites, this.posicionX, this.getPosicionY());
        } else if (probabilidad < 0.90) {
            this.misSprites.setEstadoActual(18);
            powerUp = new PocionAzul(this.misSprites, this.posicionX, this.getPosicionY());
        } else {
            this.misSprites.setEstadoActual(19);
            powerUp = new PocionRoja(this.misSprites, this.posicionX, this.getPosicionY());
        }
        if (powerUp != null) {
            nivel.agregarPowerUp(powerUp);
        }
    }

    @Override
    public void verificarDisparo(Juego juego) {

    }

    protected void empujarBolaDeNieve(Jugador jugador) {
        int direccionJugador = jugador.getDireccionDerecha() == 1 ? ConstantesTeclado.DERECHA
                : ConstantesTeclado.IZQUIERDA;
        int distancia = this.posicionX - jugador.getPosicionX();

        boolean puedeEmpujarDerecha = direccionJugador == ConstantesTeclado.DERECHA && distancia < 40 && distancia > 0;
        boolean puedeEmpujarIzquierda = direccionJugador == ConstantesTeclado.IZQUIERDA && distancia > -40
                && distancia < 0;

        if (puedeEmpujarDerecha || puedeEmpujarIzquierda) {
            this.direccionEnX = direccionJugador;

            setPosicionX(getPosicionX() + direccionEnX * velocidadEmpuje);
            hitbox.actualizar(getPosicionX(), getPosicionY());
            this.misSprites.setEstadoActual(15);
            jugador.setEstaEmpujando(true);
            notificarObservers();
            desactivarBolaDeNieveSobreLimites();

        }
    }

    protected void desactivarBolaDeNieveSobreLimites() {
        if (posicionX < limiteIzquierdo || posicionX > limiteDerecho) {
            activa = false;
            transformarEnFruta();
        }
    }
}
