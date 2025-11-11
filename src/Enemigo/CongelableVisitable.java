package Enemigo;

import Fabricas.Sprites;
import Grafica.ConstantesTeclado;
import Grafica.ConstantesVistas;
import Logica.Juego;
import Logica.Jugador;
import Logica.Nivel;
import PowerUp.Fruta;
import PowerUp.PocionAzul;
import PowerUp.PocionRoja;
import PowerUp.PocionVerde;
import PowerUp.PowerUp;
import Visitor.Visitable;

public abstract class CongelableVisitable extends Enemigo implements Visitable {

    protected Nivel nivel;
    protected int velocidadEmpuje = 6;
    protected boolean eliminado = false;
    protected int limiteIzquierdo = 0;
    protected int limiteDerecho = ConstantesVistas.PANEL_ANCHO - 100;
    protected boolean activa = true;
    protected boolean fueEmpujado = false;
    protected Fruta fruta;

    public boolean enEscalera = false;
    public boolean bajandoEscalera = false;
    public boolean subiendoEscalera = false;

    public CongelableVisitable(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
    }

    public boolean getCongelado() {
        return congelado;
    }

    public boolean setCongelado(boolean c) {
        return congelado = c;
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

    public void transformarEnFruta() {
        if (nivel == null)
            return;

        Fruta fruta = new Fruta(this.misSprites, this.posicionX, this.getPosicionY());
        nivel.agregarPowerUp(fruta);

        this.misSprites.setEstadoActual(16);

        nivel.eliminarEnemigo(this);
        nivel.eliminarCongelableVisitable(this);
        notificarObservers();

        System.out.println("[DEMONIO] Transformado en fruta en X=" + this.posicionX + " Y=" + this.getPosicionY());
        System.out.println("[DEBUG] Fruta agregada al nivel en X=" + posicionX + ", Y=" + getPosicionY());
        System.out.println("[DEBUG] Total powerUps en nivel: " + nivel.getPowerUps().size());
    }
    
    protected void eliminarYTransformarEnFruta() {
        transformarEnFruta();
        nivel.eliminarEnemigo(this);
        nivel.eliminarCongelableVisitable(this);
    }
     public void generarPowerUpAleatorio() {
        if (nivel == null) {
            return;
        }

        double probabilidad = random.nextDouble();
        PowerUp powerUp = null;

        if (probabilidad < 0.30) {
            // 30% de probabilidad - NO generar nada
        } else if (probabilidad < 0.75) {
            // 20% de probabilidad - Poción Verde
             this.misSprites.setEstadoActual(17);
            powerUp = new PocionVerde(this.misSprites, this.posicionX, this.getPosicionY());
        } else if (probabilidad < 0.90) {
            // 15% de probabilidad - Poción Azul
             this.misSprites.setEstadoActual(18);
            powerUp = new PocionAzul(this.misSprites, this.posicionX, this.getPosicionY());
        } else {
            // 10% de probabilidad - Poción Roja
             this.misSprites.setEstadoActual(19);
            powerUp = new PocionRoja(this.misSprites, this.posicionX, this.getPosicionY());
        }
        if (powerUp != null) {
            nivel.agregarPowerUp(powerUp);
           
        }
    }

    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public void verificarDisparo(Juego juego) {

    }

    public void empujarBolaDeNieve(Jugador jugador) {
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
            jugador.estaEmpujando = true;
            notificarObservers();
            desactivarBolaDeNieveSobreLimites();

        }
    }

    protected void desactivarBolaDeNieveSobreLimites() {
        if (posicionX < limiteIzquierdo || posicionX > limiteDerecho) {
            activa = false;
            transformarEnFruta();
            System.out.println("[BOLA] Salió de pantalla en X=" + posicionX + ", TRANSFORMADO EN FRUTA");
        }
    }
}
