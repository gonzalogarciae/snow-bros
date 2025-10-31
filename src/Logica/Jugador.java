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
    protected boolean vivo=true;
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
    
     protected boolean enEscalera = false;
   // protected boolean quiereSubirEscalera = false;
     //  protected boolean quereBajarEscalera = false;
   // private static final int VELOCIDAD_ESCALERA = 4;
   private boolean subiendo;
private boolean bajando;
    protected boolean intentandoSubir = false;
    private boolean intentandoSubirEscalera = false;
   private int millisIntentoSubir = 0;                    // contador para la "intención" de subir
private static final int DURACION_INTENTO_SUBIR_MS = 180; 
protected boolean invencible = false;
    protected int tiempoInvencibilidad = 0;
    private static final int DURACION_INVENCIBILIDAD_MS = 2000;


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

    public void setVidas(int vidas){
        this.vidas += vidas; 
        if(vidas <= 0){
            pierdePartida();
        }

    }

    public void setDanio(int danio, int tiempo){
        this.danioActual = danio;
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
          // Si está en una escalera y presiona W, sube en lugar de saltar
    // if (enEscalera) {
         intentandoSubir = true;
       // quiereSubirEscalera = true;
        System.out.println("[SALTO] En escalera - activando flag de subir");
        //return;
    
        
    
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
  
    public void actualizarFisica() {
       /*    if (enEscalera) {
        System.out.println("[FISICA] En escalera - física desactivada");
        return;
    }*/
        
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
       // enEscalera = false;
    //quiereSubirEscalera = false; // Reset del flag cada frame
    
         // intentandoSubir = false;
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
    actualizarInvencibilidad(16); // Actualizar invencibilidad
    actualizarIntentoSubir(16);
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
    
  public void setIntentandoSubir(boolean intentando) {
    this.intentandoSubir = intentando;
}

public boolean isIntentandoSubir() {
    return intentandoSubir;
}  

public void setEnEscalera(boolean enEscalera) {
    this.enEscalera = enEscalera;
}

public boolean isEnEscalera() {
    return enEscalera;
}
public void setSubiendo(boolean s) { subiendo = s; }
public void setBajando(boolean b) { bajando = b; }

public boolean isSubiendo() { return subiendo; }
public boolean isBajando() { return bajando; }
public void intentarSubirEscalera(boolean presionadaW) {
    intentandoSubirEscalera = presionadaW;
}

public boolean estaMoviendoseEnEscalera() {
    return intentandoSubirEscalera && enEscalera;
}
/* 
public void setQuiereSubirEscalera(boolean subir) {
    this.quiereSubirEscalera = subir;
}

public boolean getQuiereSubirEscalera() {
    return quiereSubirEscalera;
}*/

    public void decrementarTiempo() {
        if (tiempoRestante > 0) {
            tiempoRestante--;
        }
    }
    public boolean estaVivo() {
    return vivo;
}
    public void pierdePartida() {
       if(vidas <= 0){
        vivo = false;
        this.misSprites.setEstadoActual(getClaveRepresentandoEstado());
        // Aquí podrías añadir:
        velocidadY = 0;
        velocidadX = 0;
        // Para que el jugador no siga moviéndose/cayendo después de morir
    
       }
    }
  public void marcarIntentoSubir() {
    this.millisIntentoSubir = DURACION_INTENTO_SUBIR_MS;
}

/** Devuelve true mientras el timer esté activo. */
public boolean estaIntentandoSubir() {
    return this.millisIntentoSubir > 0;
}

/** Decrementa el timer; llamar cada frame con deltaMs aprox. */
public void actualizarIntentoSubir(int deltaMs) {
    if (millisIntentoSubir > 0) {
        millisIntentoSubir -= deltaMs;
        if (millisIntentoSubir <= 0) {
            millisIntentoSubir = 0;
        }
    }
}
public void recibirDanio(int cantidad) {
    if (!invencible) {
        setVidas(-cantidad); // Ahora usa la cantidad especificada
        activarInvencibilidad();
        detenerPor(300);
        System.out.println("[JUGADOR] Recibió " + cantidad + " de daño. Vidas restantes: " + vidas);
    }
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