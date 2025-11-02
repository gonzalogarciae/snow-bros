package Logica;
import EstadoDireccion.EstadoDireccion;
import Fabricas.Sprites;
import Grafica.ConstantesTeclado;
import Sonido.GestorSonidos;
import Visitor.Visitable;
import Visitor.Visitor;

public class Jugador extends Entidad implements EntidadJugador,Visitable{
   //
    protected int nivel;
    protected int tiempoRestante;
    protected int vidas;
    protected int puntaje;
    protected int velocidad;
    protected boolean estaCorriendo = false;
    public EstadoDireccion  estadoDireccion;
    protected boolean enSuelo = true; 
    protected boolean estaCayendo = true; 
    protected int velocidadY = 0;
    protected int velocidadX=0;
    protected int alto;
    protected boolean ultimaDireccionDerecha = true;
    protected boolean enSuperficieChequeo = true;
    protected boolean enParedChequeo=false;
    protected Integer posicionBloqueadaX = null;
    protected boolean detenido = false;
    protected int tiempoDetenido = 0;
    protected int danio = 1;
     protected boolean invencible = false;
    protected int tiempoInvencibilidad = 0;
    private static final int DURACION_INVENCIBILIDAD_MS = 2000;
    protected boolean vivo=true;
    public Jugador(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        estadoDireccion = new EstadoDireccion(this);
        vidas = 3;
        puntaje = 0;
        velocidad = 3;
        nivel = 1;              
        tiempoRestante = 300;
        //IMPORTANTE vamos a inicializarlo como si estuviera cayendo
        enSuelo = false;
        estaCayendo = true;
        hitbox = new HitBox(posicionX, posicionY, 66, 84);
        alto = posicionY - 100/2;
    }

    //Setters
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
        if(direccionHorizontal == ConstantesTeclado.NEUTRAL){
            if(ultimaDireccionDerecha)
                ret = ConstantesJugador.JUGADOR_PARADO_DERECHA;
            else
                ret = ConstantesJugador.JUGADOR_PARADO_IZQUIERDA;
        }
       
        if(direccionHorizontal == ConstantesTeclado.DERECHA)
            ret = ConstantesJugador.JUGADOR_CAMINAR_DERECHA;

        if(direccionHorizontal == ConstantesTeclado.IZQUIERDA)
            ret = ConstantesJugador.JUGADOR_CAMINAR_IZQUIERDA;

        if(ret == ConstantesJugador.JUGADOR_CAMINAR_DERECHA)
            ultimaDireccionDerecha = true;
        else {
            if(ret == ConstantesJugador.JUGADOR_CAMINAR_IZQUIERDA )
                ultimaDireccionDerecha = false;
        }

        if(estaCorriendo){
            ret = ultimaDireccionDerecha? ConstantesJugador.JUGADOR_CORRER_DERECHA : ConstantesJugador.JUGADOR_CORRER_IZQUIERDA;
        }

        if(!enSuelo)
            ret = ultimaDireccionDerecha? ConstantesJugador.JUGADOR_SALTAR_DERECHA : ConstantesJugador.JUGADOR_SALTAR_IZQUIERDA;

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

    public void setVidas(int cambio){
        if (!vivo && cambio < 0) {
        return; // No seguir restando vidas si ya está muerto
    }
    
    this.vidas += cambio;
    System.out.println("[DEBUG] setVidas llamado con: " + cambio + ", vidas actuales: " + vidas);
    
    notificarObservers();


    }

    public void setSprites(int n){
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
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
    
    //Getters
    public Sprites getSprites() {
        return misSprites;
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

    public int getTiempoRestante() {
        return tiempoRestante;
    }

    public int getNivel() {
        return nivel;
    }

    public Juego getJuegoActual(){
        return miJuego;
    }

    public int getDanio() {
        return danio;
    }

    public int getPosicionjugadorPiesY(){
        return getPosicionY() - hitbox.getAlto() / 2;
    }
    
    public int getPosicionjugadorParedX(){
        return getPosicionY() - hitbox.getAncho() / 2;
    }

    public int getVelocidadY() {
        return velocidadY;
    }

    public boolean enSuperficieChequeo(){
        return enParedChequeo;
    }

    public void saltar() {
        if (enSuelo) {
            velocidadY = ConstantesJugador.FUERZA_SALTO;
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
  
    public void actualizarFisica() {
        // 1. Aplicar gravedad
        if(enSuelo) return;
            velocidadY += ConstantesJugador.GRAVEDAD;

        if(velocidadY < 0) 
            estaCayendo=true;
        else 
           estaCayendo=false;

        // 2. Aplicar movimiento vertical
        int nuevaY = getPosicionY() + velocidadY;
        setPosicionY(nuevaY);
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
         actualizarDetencion(16); // Asumiendo ~60 FPS
    actualizarInvencibilidad(16);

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

    public boolean isEnSuelo() {
        return enSuelo;
    }

    public boolean isEstaCayendo() {
        return estaCayendo;
    }

    public boolean isEnSuperficieChequeo() {
        return enSuperficieChequeo;
    }

    public boolean isEnParedChequeo() {
        return enParedChequeo;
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
        return; // Ya ejecutado
    }
    
    vivo = false;
    velocidadY = 0;
    velocidadX = 0;
    
    System.out.println("[JUGADOR] ☠️ HA MUERTO - GAME OVER ☠️");
    
    // Notificar que murió
    notificarObservers();
    }
 
public void recibirDanio(int cantidad) {
   
    if (!vivo) {
        return; // Ya está muerto
    }
    
    if (invencible) {
        System.out.println("[JUGADOR] Es invencible, no recibe daño");
        return; // Es invencible
    }
    
    // Restar vidas
    vidas -= cantidad;
    System.out.println("[JUGADOR] Recibió " + cantidad + " de daño. Vidas restantes: " + vidas);
    
    if (vidas <= 0) {
        // MUERE - Game Over
        pierdePartida();
    } else {
        // AÚN TIENE VIDAS - Respawn
        respawn();
    }
  }
  public void respawn() {
    System.out.println("[JUGADOR] Respawneando...");
    
    // Posición inicial (ajusta según tu nivel)
    setPosicionX(264);
    setPosicionY(200); 
    
    // Reiniciar física
    velocidadY = 0;
    velocidadX = 0;
    enSuelo = false;
    estaCayendo = true;
    
    // Activar invencibilidad temporal
    activarInvencibilidad();
    
    // Actualizar hitbox
    hitbox.actualizar(getPosicionX(), getPosicionY());
    
    System.out.println("[JUGADOR] Respawneado en (" + getPosicionX() + ", " + getPosicionY() + ")");
}

public void activarInvencibilidad() {
    invencible = true;
    tiempoInvencibilidad = DURACION_INVENCIBILIDAD_MS;
    System.out.println("[JUGADOR] Invencibilidad activada por " + DURACION_INVENCIBILIDAD_MS + "ms");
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

public boolean isInvencible() {
    return invencible;
}



}

