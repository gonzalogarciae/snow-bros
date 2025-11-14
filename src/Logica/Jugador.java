package Logica;

import EstadoDireccion.EstadoDireccion;
import Fabricas.Sprites;
import Grafica.ConstantesTeclado;
import Sonido.GestorSonidos;
import Visitor.*;

public class Jugador extends ManejadorJugador implements EntidadJugador, Visitable {

    protected int nivel;
    protected int puntaje;
    protected int velocidadDefault = 3;
    public EstadoDireccion estadoDireccion;
    protected boolean ultimaDireccionDerecha = true;
    protected boolean enSuperficieChequeo = true;
    protected int danio = 1;
    protected int tiempoEfectoVelocidad = 0;
    protected int pasoEscalera = 6; 
    protected int topeEscaleraY = 0;
    protected int baseEscaleraY = 0;
    
    public Jugador(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
        estadoDireccion = new EstadoDireccion(this);
        vidas = 3;
        puntaje = 0;
        velocidad = velocidadDefault;
        nivel = 1;
        tiempoRestante = 300;
        enSuelo = false;
        estaCayendo = true;
        hitbox = new HitBox(posicionX, posicionY, 66, 84);
    }

     public int getVidas() {
        return vidas;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public int getNivel() {
        return nivel;
    }

    public int getDireccionDerecha() {
        return ultimaDireccionDerecha ? 1 : 0;
    }

    public int getDanio() {
        return danio;
    }

    public int getVelocidadY() {
        return velocidadY;
    }

    protected int getClaveRepresentandoEstado() {
        int ret = 0;
        int direccionHorizontal = estadoDireccion.getDireccion();

        if (vidas == 0) {
            return ConstantesJugador.JUGADOR_MUERTO;
        }

        if (direccionHorizontal == ConstantesTeclado.NEUTRAL) {
            if (ultimaDireccionDerecha)
                ret = ConstantesJugador.JUGADOR_PARADO_DERECHA;
            else
                ret = ConstantesJugador.JUGADOR_PARADO_IZQUIERDA;
        }

        if (direccionHorizontal == ConstantesTeclado.DERECHA)
            ret = ConstantesJugador.JUGADOR_CAMINAR_DERECHA;

        if (direccionHorizontal == ConstantesTeclado.IZQUIERDA)
            ret = ConstantesJugador.JUGADOR_CAMINAR_IZQUIERDA;

        if (ret == ConstantesJugador.JUGADOR_CAMINAR_DERECHA)
            ultimaDireccionDerecha = true;
        else {
            if (ret == ConstantesJugador.JUGADOR_CAMINAR_IZQUIERDA)
                ultimaDireccionDerecha = false;
        }

        if (estaCorriendo) {
            ret = ultimaDireccionDerecha ? ConstantesJugador.JUGADOR_CORRER_DERECHA
                    : ConstantesJugador.JUGADOR_CORRER_IZQUIERDA;
        }

        if (!enSuelo)
            ret = ultimaDireccionDerecha ? ConstantesJugador.JUGADOR_SALTAR_DERECHA
                    : ConstantesJugador.JUGADOR_SALTAR_IZQUIERDA;
        
        if(estaEmpujando)
            ret = ultimaDireccionDerecha ? ConstantesJugador.JUGADOR_EMPUJAR_DERECHA
                    : ConstantesJugador.JUGADOR_EMPUJAR_IZQUIERDA;

        if (invencible) {
            if (!enSuelo)
                ret = ultimaDireccionDerecha
                        ? ConstantesJugador.JUGADOR_SALTAR_DERECHA_INVENCIBLE
                        : ConstantesJugador.JUGADOR_SALTAR_IZQUIERDA_INVENCIBLE;
            else if (estaCorriendo)
                ret = ultimaDireccionDerecha
                        ? ConstantesJugador.JUGADOR_CORRER_DERECHA_INVENCIBLE
                        : ConstantesJugador.JUGADOR_CORRER_IZQUIERDA_INVENCIBLE;
            else if (estaEmpujando)
                ret = ultimaDireccionDerecha
                        ? ConstantesJugador.JUGADOR_EMPUJAR_DERECHA_INVENCIBLE
                        : ConstantesJugador.JUGADOR_EMPUJAR_IZQUIERDA_INVENCIBLE;
            else if (direccionHorizontal == ConstantesTeclado.NEUTRAL)
                ret = ultimaDireccionDerecha 
                        ? ConstantesJugador.JUGADOR_PARADO_DERECHA_INVENCIBLE 
                        : ConstantesJugador.JUGADOR_PARADO_IZQUIERDA_INVENCIBLE;
            else
                ret = ultimaDireccionDerecha
                        ? ConstantesJugador.JUGADOR_CAMINAR_DERECHA_INVENCIBLE
                        : ConstantesJugador.JUGADOR_CAMINAR_IZQUIERDA_INVENCIBLE;
        }
        return ret;
    }

    public void setDireccion(int direccion) {
        if (this.estadoDireccion.getDireccion() != direccion) {
            posicionBloqueadaX = null;
            enParedChequeo = false;
        }
        estadoDireccion.cambiarDireccion(direccion);
        notificarObservers();
    }

    public void setVelocidad(int velocidad, int tiempo) {
        this.velocidad = velocidad;
        timerGeneral = tiempo;
    }

    public void setVelocidadResbaladiza(int velocidad, int tiempo) {
        setVelocidad(velocidad, tiempo);
        timerGeneral = tiempo;
    }

    public void setPuntaje(int puntaje) {
        this.puntaje += puntaje;
    }

    public void setVidas(int cantidad) {
        vidas += cantidad;
        if (vidas <= 0) {
            pierdePartida();
        }
        notificarObservers();
    }

    public void setEnSuperficieChequeo(boolean enSuperficieChequeo) {
        this.enSuperficieChequeo = enSuperficieChequeo;
    }

    public void setVelocidadY(int velocidadY) {
        this.velocidadY = velocidadY;
    }

    public void setDanio(int danio) {
        this.danio = danio;
    }

    public void setNivel(int proxNivel){
        this.nivel = proxNivel;
    }

    public void setEnEscalera(int minimo, int maximo) {
        enEscalera = true;
        topeEscaleraY = maximo;
        baseEscaleraY = minimo;
    }

     public void setVidasAbsolutas(int nuevasVidas) {
        this.vidas = nuevasVidas;
        if (vidas <= 0) {
            pierdePartida();
        }
        notificarObservers();
    }

    public void corriendo(int velocidad, int tiempo) {
        setVelocidad(velocidad, tiempo);
        timerGeneral = tiempo;
    }

    public void abajo() {
        if (enEscalera)
            bajarEscalera();
    }

    public void arriba() {
        if (!enEscalera)
            saltar();
        else
            subirEscalera();
    }

    public void subirEscalera() {
        subiendoEscalera = true;
        int nuevaY = getPosicionY() + pasoEscalera;
        if (nuevaY >= topeEscaleraY) {
            nuevaY = topeEscaleraY;
        }
        setPosicionY(nuevaY);
    }

    public void bajarEscalera() {
        if (!bajarPorEscalera)
            return;
        bajarPorEscalera = true;
        int nuevaY = getPosicionY() - pasoEscalera;
        if (nuevaY <= baseEscaleraY) {
            nuevaY =  baseEscaleraY;
        }
        setPosicionY(nuevaY);
    }

    public void saltar() {
        if (enSuelo) {
            velocidadY = ConstantesJugador.FUERZA_SALTO;
            enSuelo = false;
            GestorSonidos.getInstancia().reproducir("salto");
        }
    }

    public void aterrizoEnSuperficie() {
        enSuelo = true;
        estaCayendo = false;
    }

    public void mover() {
        estadoDireccion.mover();
        if (posicionBloqueadaX != null && enParedChequeo) {
            setPosicionX(posicionBloqueadaX);
        } else {
            posicionBloqueadaX = null;
        }

        actualizarFisica();
        actualizarInvencibilidad(16);
        this.misSprites.setEstadoActual(getClaveRepresentandoEstado());
        hitbox.actualizar(getPosicionX(), getPosicionY());
        notificarObservers();
    }

    public void accept(Visitor v) {
        v.visit(this);
    }

    public void pierdePartida() {
        if (vidas <=0 ) {
            return;
        }
        velocidadY = 0;
        velocidadX = 0;
        this.misSprites.setEstadoActual(ConstantesJugador.JUGADOR_MUERTO);
        notificarObservers();
    }

   public void respawn() {
        if (nivel == 1){
            setPosicionX(264);
            setPosicionY(200);
        } else{ 
                setPosicionX(264);
                setPosicionY(1000);
            }
            
        velocidadY = 0;
        velocidadX = 0;
        enSuelo = false;
        estaCayendo = true;
        activarInvencibilidad();
        hitbox.actualizar(getPosicionX(), getPosicionY());
    }

}
