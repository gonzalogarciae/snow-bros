package Logica;

import EstadoDireccion.EstadoDireccion;
import Fabricas.Sprites;
import Grafica.ConstantesTeclado;
import Sonido.GestorSonidos;
import Visitor.Visitable;
import Visitor.Visitor;

public class Jugador extends Entidad implements EntidadJugador, Visitable {

    protected int nivel;
    protected int tiempoRestante;
    protected int vidas;
    protected int puntaje;
    int velocidadDefault = 3;
    protected int velocidad;
    protected boolean estaCorriendo = false;
    public EstadoDireccion estadoDireccion;
    protected boolean enSuelo;
    protected boolean estaCayendo;
    protected int velocidadY = 0;
    protected int velocidadX = 0;
    protected boolean ultimaDireccionDerecha = true;
    protected boolean enSuperficieChequeo = true;
    protected boolean enParedChequeo = false;
    protected Integer posicionBloqueadaX = null;
    protected boolean detenido = false;
    protected int tiempoDetenido = 0;

    protected float timerGeneral = 0;
    protected int danio = 1;
    protected boolean invencible = false;
    protected int tiempoInvencibilidad = 0;
    protected boolean vivo = true;
    protected int tiempoEfectoVelocidad = 0;
    public boolean subiendoEscalera = false;
    public boolean enEscalera = false;
    public boolean bajarPorEscalera = false;
    public boolean estaEmpujando = false;

    private int pasoEscalera = 6; 
    private int topeEscaleraY = 0;
    private int baseEscaleraY = 0;
    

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

    public void setDireccion(int direccion) {
        if (this.estadoDireccion.getDireccion() != direccion) {
            posicionBloqueadaX = null;
            enParedChequeo = false;
        }
        estadoDireccion.cambiarDireccion(direccion);
        notificarObservers();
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

    public boolean esInvencible() {
        return invencible;
    }

    public void corriendo(int velocidad, int tiempo) {
        setVelocidad(velocidad, tiempo);

        timerGeneral = tiempo;
    }

    public void setEstaCorriendo(boolean corriendo) {
        this.estaCorriendo = corriendo;
    }

    public void setVelocidad(int velocidad, int tiempo) {
        this.velocidad = velocidad;
        timerGeneral = tiempo;
    }

    public void decrementarTimerGeneral(int deltaMs) {
        if (timerGeneral > 0)
            timerGeneral -= deltaMs / 1000f;
        else if (timerGeneral + 0.05f > 0) {
            resetEstados();
            timerGeneral = -0.1f;
        }

        System.out.println("timerGeneral: " + timerGeneral + " deltaMs: " + deltaMs);
        actualizarInvencibilidad(deltaMs);
    }

    public void actualizarTimerGeneral(int nuevoTiempoGeneral) {
        resetEstados();
        timerGeneral = nuevoTiempoGeneral;
    }

    protected void resetEstados() {
        System.out.println("estado del jugador reseteado");
        detenido = false;
        estaCorriendo = false;
        invencible = false;
        velocidad = velocidadDefault;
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

    public void setEnSuelo(boolean enSuelo) {
        this.enSuelo = enSuelo;
    }

    public void setEstaCayendo(boolean estaCayendo) {
        this.estaCayendo = estaCayendo;
    }

    public void setEnSuperficieChequeo(boolean enSuperficieChequeo) {
        this.enSuperficieChequeo = enSuperficieChequeo;
    }

    public void setEnParedChequeo(boolean enParedChequeo) {
        this.enParedChequeo = enParedChequeo;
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

    public int getPosicionjugadorPiesY() {
        return getPosicionY() - hitbox.getAlto() / 2;
    }

    public int getPosicionjugadorParedX() {
        return getPosicionY() - hitbox.getAncho() / 2;
    }

    public int getVelocidadY() {
        return velocidadY;
    }

    public boolean enSuperficieChequeo() {
        return enParedChequeo;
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

    public void setEnEscalera(int minimo, int maximo) {
        enEscalera = true;
        topeEscaleraY = maximo;
        baseEscaleraY = minimo;
    }

    public boolean isEscalera() {
        return enEscalera;
    }

    public void subirEscalera() {
        subiendoEscalera = true;
        bajarPorEscalera = true;

        int nuevaY = getPosicionY() + pasoEscalera;

        if (nuevaY >= topeEscaleraY) {

            System.out.println("llego al tope");
            nuevaY = topeEscaleraY;
        }

        setPosicionY(nuevaY);
        System.out.println("posicion seteada " + nuevaY);
    }

    public void bajarEscalera() {
        if (!bajarPorEscalera)
            return;
        System.out.println("bajando escalera");
        subiendoEscalera = true;

        int nuevaY = getPosicionY() - pasoEscalera;

        if (nuevaY <= baseEscaleraY) {

            System.out.println("llego al minimo");
            nuevaY = topeEscaleraY;
        }

        setPosicionY(nuevaY);
        System.out.println("posicion seteada " + nuevaY);
    }

    public void saltar() {
        if (enSuelo) {
            velocidadY = ConstantesJugador.FUERZA_SALTO;
            enSuelo = false;
            GestorSonidos.getInstancia().reproducir("salto");
        }
    }

    public void chocarCabeza() {
        enSuelo = false;
        estaCayendo = true;
    }

    public void aterrizoEnSuperficie() {
        enSuelo = true;
        estaCayendo = false;
    }

    public void actualizarFisica() {

        if (enSuelo)
            return;
        if (subiendoEscalera)
            return;

        System.out.println("se esta actualizando la fisica");
        velocidadY += ConstantesJugador.GRAVEDAD;

        if (velocidadY < 0)
            estaCayendo = true;
        else
            estaCayendo = false;

        int nuevaY = getPosicionY() + velocidadY;
        setPosicionY(nuevaY);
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

    public void bloqueadoPorParedIzquierda() {
        enParedChequeo = true;
        posicionBloqueadaX = getPosicionX();
        velocidadX = 0;
    }

    public void bloqueadoPorParedDerecha() {
        enParedChequeo = true;
        posicionBloqueadaX = getPosicionX();
        velocidadX = 0;
    }

    public void accept(Visitor v) {
        v.visit(this);
    }

    public boolean isEnSuelo() {
        return enSuelo;
    }

    public boolean isEstaCayendo() {
        return estaCayendo;
    }

    public boolean isEnSuperficieChequeo() {
        return enSuperficieChequeo;
    }

    public void decrementarTiempo() {
        if (tiempoRestante > 0) {
            tiempoRestante--;
        }
    }

    public boolean estaVivo() {
        return vivo;
    }

    public void pierdePartida() {
        if (!vivo) {
            return;
        }
        vivo = false;
        velocidadY = 0;
        velocidadX = 0;
        this.misSprites.setEstadoActual(ConstantesJugador.JUGADOR_MUERTO);

        System.out.println("[JUGADOR] ☠️ HA MUERTO - GAME OVER ☠️");
        notificarObservers();
    }

   public void respawn() {
        System.out.println("[JUGADOR] Respawneando...");
        if (nivel == 1){
            System.out.println("[JUGADOR] Respawneando...EN NIVEL 0");
            setPosicionX(264);
            setPosicionY(200);
        } else{ 
                setPosicionX(264);
                setPosicionY(1000);
                System.out.println("SE GENERO EN NIVEL 2=======");
            }
            
        velocidadY = 0;
        velocidadX = 0;
        enSuelo = false;
        estaCayendo = true;
        activarInvencibilidad();
        hitbox.actualizar(getPosicionX(), getPosicionY());
        System.out.println("[JUGADOR] Respawneado en (" + getPosicionX() + ", " + getPosicionY() + ")");
    }


    public void activarInvencibilidad() {
        invencible = true;
        tiempoInvencibilidad = ConstantesJugador.DURACION_INVENCIBILIDAD_MS;
        System.out.println(
                "[JUGADOR] Invencibilidad activada por " + ConstantesJugador.DURACION_INVENCIBILIDAD_MS + "ms");
    }

    public boolean isInvencible() {
        return invencible;
    }

    public void actualizarInvencibilidad(int deltaMs) {
        if (invencible) {
            tiempoInvencibilidad -= deltaMs;
            if (tiempoInvencibilidad <= 0) {
                invencible = false;
                tiempoInvencibilidad = 0;
                System.out.println("[JUGADOR] Invencibilidad desactivada");
            }
        }
    }

    public void reiniciarGameplay() {
        vivo = true;
        vidas = 3;
        //puntaje = 0;
        invencible = false;
        tiempoInvencibilidad = 0;
        timerGeneral = 0;
        estaCorriendo = false;
    }

    public void reiniciarFisica() {
        velocidadY = 0;
        velocidadX = 0;
        enSuelo = false;
        estaCayendo = true;
        posicionBloqueadaX = null;
        enParedChequeo = false;
    }

    public void reiniciarEstado() {
        reiniciarGameplay();
        reiniciarFisica();
        misSprites.setEstadoActual(ConstantesJugador.JUGADOR_PARADO_DERECHA);
        hitbox.actualizar(getPosicionX(), getPosicionY());
    }

    public void setVidasAbsolutas(int nuevasVidas) {
        this.vidas = nuevasVidas;
        if (vidas <= 0) {
            pierdePartida();
        }
        notificarObservers();
    }

}
