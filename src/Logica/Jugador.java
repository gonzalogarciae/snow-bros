package Logica;
import EstadoDireccion.EstadoDireccion;
import Fabricas.Sprites;
import Grafica.ConstantesTeclado;
import Sonido.GestorSonidos;
import Visitor.Visitable;
import Visitor.Visitor;

public class Jugador extends Entidad implements EntidadJugador,Visitable{

    protected int nivel;
    protected int tiempoRestante;
    protected int vidas;
    protected int puntaje;
    protected int velocidad;
    protected int danioActual;
    protected int danioPorDefecto;
    protected boolean estaCorriendo = false;
    public EstadoDireccion  estadoDireccion;
    protected ConstantesTeclado direccion;
    protected boolean enSuelo = true; 
    protected boolean estaCayendo = true; 
    protected int velocidadY = 0;
    protected int velocidadX=0;
    private static final int GRAVEDAD = -1;
    private static final int FUERZA_SALTO = 15;
    public int alto;
    protected boolean ultimaDireccionDerecha = true;
    protected boolean enSuperficieChequeo = true;
    protected boolean enParedChequeo=false;
    protected Integer posicionBloqueadaX = null;
    protected boolean detenido = false;
    protected int tiempoDetenido = 0; 



    public Jugador(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        estadoDireccion = new EstadoDireccion(this);
        vidas = 3;
        puntaje = 0;
        velocidad = 3;
        danioActual = 1;
        danioPorDefecto = 1;
        nivel = 1;              
        tiempoRestante = 300;

        //IMPORTANTE vamos a inicializarlo como si estuviera cayendo
        enSuelo = false;
        estaCayendo = true;

        hitbox = new HitBox(posicionX, posicionY, 50, 100);
        alto = posicionY - 100/2;
    }

    public void setDireccion(int direccion){
        if (this.estadoDireccion.getDireccion() != direccion) {
            posicionBloqueadaX = null;
            enParedChequeo = false;
        }
       estadoDireccion.cambiarDireccion(direccion);
       System.out.println("estado actual es " + getClaveRepresentandoEstado() + " con direccion: " + estadoDireccion.getDireccion());
       notificarObservers();
    }

    protected int getClaveRepresentandoEstado() {
       int ret = 0;  
       int direccionHorizontal = estadoDireccion.getDireccion();
       if(direccionHorizontal == 0){
            if(ultimaDireccionDerecha)
                ret = 1;
            else
                ret = -1;
        }
       
       if(direccionHorizontal == 1)
          ret = 2;

       if(direccionHorizontal == -1)
          ret = -2;

       if(ret == 2)
          ultimaDireccionDerecha = true;
       else {
            if(ret == -2)
                ultimaDireccionDerecha = false;
       }

       if(estaCorriendo){
            ret = ultimaDireccionDerecha? 4 : -4;
       }

       if(!enSuelo)
          ret = ultimaDireccionDerecha? 3 : -3;

       return ret;  
    }

    public void setEstaCorriendo(boolean corriendo){
        this.estaCorriendo = corriendo;
    }
    
    public void setVelocidad(int velocidad, int tiempo){
        this.velocidad = velocidad;
    }

    public void setPuntaje(int puntaje){
        this.puntaje += puntaje;
    }

    /*public void setVidas(int vidas){
        this.vidas += vidas;
    }*/

    public void setVidas(int cantidad){
        this.vidas -= cantidad;
        if(this.vidas < 0) 
            this.vidas = 0;
    }

    public void setDanio(int danio, int tiempo){
        this.danioActual += danio;
    }

    @Override
    public Sprites getSprites() {
        return misSprites;
    }

    public void setSprites(int n){
    }

    @Override
    public int getVidas() {
        return vidas;
    }

    @Override
    public int getPuntaje() {
        return puntaje;
    }

    @Override
    public int getVelocidad() {
        return velocidad;
    }

    public int getTiempoRestante() {
    return tiempoRestante;
}


    public int getNivel() {
        return nivel;
    }

    public void decrementarTiempo() {
        if (tiempoRestante > 0) {
            tiempoRestante--;
        }
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public void JugadorPared(){

    }
    public boolean enSuperficieChequeo(){
        return enParedChequeo;
    }
    public void saltar() {
        if (enSuelo) {
            velocidadY = FUERZA_SALTO;
            enSuelo = false;
            GestorSonidos.getInstancia().reproducir("salto");
            System.out.println("[SALTO] VelocidadY: " + velocidadY + " | Y: " + getPosicionY());
        } else {
            System.out.println("[SALTO] No puede saltar - enSuelo: " + enSuelo);
        }
    }
    public void chocarCabeza(){
        enSuelo=false;
        estaCayendo=true;
        System.out.println("jugador deberia estar chocando con el techo");
    }
    public void aterrizoEnSuperficie(){
        enSuelo = true;
        estaCayendo = false;
        System.out.println("jugador deberia estar sobre el piso de una plataforma");
    }

    public int getPosicionjugadorPiesY(){
        return getPosicionY() - hitbox.getAlto() / 2;
    }
    
    public int getPosicionjugadorParedX(){
        return getPosicionY() - hitbox.getAncho() / 2;
    }
  
    public void actualizarFisica() {
        // 1. Aplicar gravedad
        if(enSuelo) return;
            velocidadY += GRAVEDAD;

        if(velocidadY < 0) 
            estaCayendo=true;
        else 
           estaCayendo=false;

        // 2. Aplicar movimiento vertical
        int nuevaY = getPosicionY() + velocidadY;
        setPosicionY(nuevaY);

        System.out.println("[DEBUG] VelocidadY actual: " + velocidadY + " | PosY: " + getPosicionY());
        // Solo actualizar estaCayendo
    }

    
    public void mover(){
        if(!detenido){
            estadoDireccion.mover();
            if (posicionBloqueadaX != null && enParedChequeo) {
                setPosicionX(posicionBloqueadaX);
            } else {
                posicionBloqueadaX = null; 
            }
        } else {
            System.out.println("[DEBUG] Jugador detenido, no se mueve horizontalmente");
        }

        actualizarFisica();

        this.misSprites.setEstadoActual(getClaveRepresentandoEstado());
        hitbox.actualizar(getPosicionX(), getPosicionY());
        notificarObservers(); 
}


    public void bloqueadoPorParedIzquierda() {
        enParedChequeo = true;
        posicionBloqueadaX = getPosicionX();
        //estadoDireccion.cambiarDireccion(0);
        velocidadX = 0;
        System.out.println("[JUGADOR] Bloqueado por pared izquierda");
    }

     public void detenerPor(int duracionMs){
        detenido = true;
        tiempoDetenido = duracionMs;
    }

    // Actualizar detención cada frame
    public void actualizarDetencion(int deltaMs){
        if(detenido){
            tiempoDetenido -= deltaMs;
            if(tiempoDetenido <= 0){
                detenido = false;
                tiempoDetenido = 0;
            }
        }
    }

    public void bloqueadoPorParedDerecha() {
        enParedChequeo = true;
        posicionBloqueadaX = getPosicionX();
        //estadoDireccion.cambiarDireccion(0);
        velocidadX = 0;
        System.out.println("[JUGADOR] Bloqueado por pared derecha");
    }

    public void accept(Visitor v){
       v.visit(this);
    }

    public boolean muerto(){
        return vidas == 0;
    }

    public boolean isEnSuelo() {
        return enSuelo;
    }

    public void setEnSuelo(boolean enSuelo) {
        this.enSuelo = enSuelo;
    }

    public boolean isEstaCayendo() {
        return estaCayendo;
    }

    public void setEstaCayendo(boolean estaCayendo) {
        this.estaCayendo = estaCayendo;
    }

    public boolean isEnSuperficieChequeo() {
        return enSuperficieChequeo;
    }

    public void setEnSuperficieChequeo(boolean enSuperficieChequeo) {
        this.enSuperficieChequeo = enSuperficieChequeo;
    }

    public boolean isEnParedChequeo() {
        return enParedChequeo;
    }

    public void setEnParedChequeo(boolean enParedChequeo) {
        this.enParedChequeo = enParedChequeo;
    }
    public int getVelocidadY() {
        return velocidadY;
    }

    public void setVelocidadY(int velocidadY) {
        this.velocidadY = velocidadY;
    }

    public int getAlto() {
        return hitbox.getAlto();
    }

    public int getAncho(){
        return hitbox.getAncho();
    }
    
}

