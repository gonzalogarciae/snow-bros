package Logica;

import Fabricas.Sprites;

public abstract class ManejadorJugador extends Entidad {
   
    protected boolean estaEmpujando = false;
    protected int tiempoInvencibilidad = 0;
    protected boolean invencible = false;
    protected float timerGeneral = 0;
    protected boolean detenido = false;
    protected boolean estaCorriendo = false;
    protected int velocidad;
    protected boolean subiendoEscalera = false;
    protected boolean enEscalera = false;
    protected boolean bajarPorEscalera = false;
    protected int vidas;
    protected int velocidadY = 0;
    protected int velocidadX = 0;
    protected boolean enSuelo = false;
    protected boolean estaCayendo = true;
    protected boolean enParedChequeo = false;
    protected Integer posicionBloqueadaX = null;
    protected int tiempoRestante;


    public ManejadorJugador(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
    }

    public boolean getEstaEmpujando(){
        return estaEmpujando;
    }

    public boolean getEnEscalera(){
        return enEscalera;
    }

    public boolean getSubiendoEscalera(){
        return subiendoEscalera;
    }

    public void setEstaEmpujando(boolean estaEmpujando){
        this.estaEmpujando = estaEmpujando;
    }

    public void setEnEscalera(boolean estaEnEscalera){
        this.enEscalera = estaEnEscalera;
    }

    public void setSubiendoEscalera(boolean subiendo){
        this.subiendoEscalera = subiendo;
    }

    public void setBajarPorEscalera(boolean bajando){
        this.bajarPorEscalera = bajando;
    }

    public void setEstaCorriendo(boolean corriendo) {
        this.estaCorriendo = corriendo;
    }

    public void setEnSuelo(boolean enSuelo) {
        this.enSuelo = enSuelo;
    }

    public boolean esInvencible() {
        return invencible;
    }

    public boolean enSuperficieChequeo() {
        return enParedChequeo;
    }

    public boolean isEstaCayendo() {
        return estaCayendo;
    }

    public void activarInvencibilidad() {
        invencible = true;
        tiempoInvencibilidad = ConstantesJugador.DURACION_INVENCIBILIDAD_MS;
    }

    public void decrementarTimerGeneral(int deltaMs) {
        if (timerGeneral > 0)
            timerGeneral -= deltaMs / 1000f;
        else if (timerGeneral + 0.05f > 0) {
            resetEstados();
            timerGeneral = -0.1f;
        }
        actualizarInvencibilidad(deltaMs);
    }

    protected void resetEstados() {
        detenido = false;
        estaCorriendo = false;
        invencible = false;
        velocidad = 3;
    }

    public void actualizarFisica() {
        if (enSuelo)
            return;
        if (subiendoEscalera)
            return;

        velocidadY += ConstantesJugador.GRAVEDAD;

        if (velocidadY < 0)
            estaCayendo = true;
        else
            estaCayendo = false;

        int nuevaY = getPosicionY() + velocidadY;
        setPosicionY(nuevaY);
    }

    public void actualizarInvencibilidad(int deltaMs) {
        if (invencible) {
            tiempoInvencibilidad -= deltaMs;
            if (tiempoInvencibilidad <= 0) {
                invencible = false;
                tiempoInvencibilidad = 0;
            }
        }
    }

    public void reiniciarEstado() {
        reiniciarGameplay();
        reiniciarFisica();
        misSprites.setEstadoActual(ConstantesJugador.JUGADOR_PARADO_DERECHA);
        hitbox.actualizar(getPosicionX(), getPosicionY());
    }

    public void reiniciarGameplay() {
        vidas = 3;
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
        
    public void decrementarTiempo() {
       if (tiempoRestante > 0) {
            tiempoRestante--;
        }
    }
    
}
