package Logica;

import EstadoDireccion.EstadoDireccion;
import Fabricas.Sprites;
import Grafica.ConstantesTeclado;
import Visitor.Visitable;
import Visitor.Visitor;

public class Jugador extends Entidad implements EntidadJugador,Visitable{

    protected int vidas;
    protected int puntaje;
    protected int velocidad;
    protected boolean enElAire;
    protected int danioActual;
    protected int danioPorDefecto;
    protected EstadoDireccion  estadoDireccion;
    protected ConstantesTeclado direccion;
    private boolean enSuelo = true; // o false, según tu lógica inicial
   
private int velocidadY = 0;
private static final int GRAVEDAD = -1;
private static final int FUERZA_SALTO = +15;
 private static final int Y_SUELO = 310; // Ajusta este valor al "piso" de tu nivel

    public Jugador(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        estadoDireccion = new EstadoDireccion(this);
        vidas = 3;
        puntaje = 0;
        velocidad = 40; //ver
        danioActual = 1; //ver
        danioPorDefecto = 1;
        enSuelo=true;
       // this.hitbox = new Hitbox(posicionX, posicionY, ancho, alto);
        
    }

    public void setDireccion(int direccion){
		estadoDireccion.cambiarDireccion(direccion);
		this.misSprites.setEstadoActual(getClaveRepresentandoEstado());
		notificarObservers();
	}

    protected int getClaveRepresentandoEstado(){
      //return estadoDireccion.getDireccionEnGrados();
       return getClaveEstadoSimplificada();
   }

   protected int getClaveEstadoSimplificada()
   {
      return estadoDireccion.getDireccion();
   }

    public void setVelocidad(int velocidad, int tiempo){
        this.velocidad += velocidad;
    }

    public void setPuntaje(int puntaje){
        this.puntaje += puntaje;
    }

    public void setVidas(int vidas){
        this.vidas += vidas;
    }

    public void setDanio(int danio, int tiempo){
        this.danioActual += danio;
    }

    @Override
    public Sprites getSprites() {
        return misSprites;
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
    public void saltar() {
    System.out.println("[DEBUG] saltar() llamado - EnSuelo: " + enSuelo + " | Y actual: " + getPosicionY());
    
    if (enSuelo) {
        velocidadY = FUERZA_SALTO;
        enSuelo = false;
        System.out.println("[DEBUG] ¡Saltando! VelocidadY: " + velocidadY);
    } else {
        System.out.println("[DEBUG] No puede saltar, está en el aire");
    }
}
  public void actualizarFisica() {
    // 1. Aplicar gravedad
    velocidadY += GRAVEDAD;

    // 2. Aplicar movimiento vertical
    int nuevaY = getPosicionY() + velocidadY;
    setPosicionY(nuevaY);

    // 3. Verificar colisión con el suelo (versión simple)
    if (getPosicionY() <= Y_SUELO) {
        setPosicionY(Y_SUELO);
        velocidadY = 0;
        enSuelo = true;
    } else {
        enSuelo = false; // está en el aire
    }
}

    public void mover(){

     
       int posAnteriorY = getPosicionY();
        
        // Movimiento horizontal
        estadoDireccion.mover();
        
        // Física vertical
        actualizarFisica();
        System.out.println("[DEBUG] Jugador - Y: " + getPosicionY() + 
                       " | VelocidadY: " + velocidadY + 
                       " | EnSuelo: " + enSuelo + 
                       " | Cambio Y: " + (getPosicionY() - posAnteriorY));
        
       // System.out.println("[DEBUG] Y:" + getPosicionY() + " VelY:" + velocidadY + " Suelo:" + enSuelo);
        
        notificarObservers();
     
	}

     @Override
    public void accept(Visitor v){

    }

    public boolean muerto(){
        return vidas == 0;
    }

}
