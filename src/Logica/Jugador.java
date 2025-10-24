package Logica;

import EstadoDireccion.EstadoDireccion;
import Fabricas.Sprites;
import Grafica.ConstantesTeclado;
import Sonido.GestorSonidos;
import Visitor.Visitable;
import Visitor.Visitor;

public class Jugador extends Entidad implements EntidadJugador,Visitable{

    protected int vidas;
    protected int puntaje;
    protected int velocidad;
    public boolean enElAire = false; 
    public boolean cayendo = false;
    protected int danioActual;
    protected int danioPorDefecto;
    protected EstadoDireccion  estadoDireccion;
    protected ConstantesTeclado direccion;
    protected boolean enSuelo = true; 
    protected boolean estaCayendo=true; 
    protected int velocidadY = 0;
    private static final int GRAVEDAD = -1;
    private static final int FUERZA_SALTO = +15;
    private static final int Y_SUELO = 310; 
    protected int posicionYAnterior = 0;
    boolean ultimaDireccionDerecha = true;


    public Jugador(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        estadoDireccion = new EstadoDireccion(this);
        vidas = 3;
        puntaje = 0;
        velocidad = 3; //ver
        danioActual = 1; //ver
        danioPorDefecto = 1;
        enSuelo=true;
        ultimaDireccionDerecha = true;

        //dimensiones del hitbox de prueba
        hitbox = new HitBox(posicionX, posicionY, 50, 100);
        posicionYAnterior = getPosicionY();
        
    }

    public void setDireccion(int direccion){
		estadoDireccion.cambiarDireccion(direccion);
      System.out.println("clave de estado: " + getClaveRepresentandoEstado());
		this.misSprites.setEstadoActual(getClaveRepresentandoEstado());
		notificarObservers();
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

    public void setSprites(int clave){
        this.misSprites.setEstadoActual(clave);
    }

protected int getClaveRepresentandoEstado() {
    int ret = 0;  // Initialize ret variable

    int direccionHorizontal = estadoDireccion.getDireccion();

    if(direccionHorizontal == 0)
    {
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
    else if(ret == -2)
       ultimaDireccionDerecha = false;

    if(velocidadY != 0)
       ret = ultimaDireccionDerecha? 3 : -3;

    return ret;  // Return the final value of ret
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
        //System.out.println("[DEBUG] saltar() llamado - EnSuelo: " + enSuelo + " | Y actual: " + getPosicionY());
    
        if (enSuelo) {
            velocidadY = FUERZA_SALTO;
            enSuelo = false;
            GestorSonidos.getInstancia().reproducir("salto");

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

        // 3. Verificar colisión con el suelo
        if (getPosicionY() <= Y_SUELO) {
            setPosicionY(Y_SUELO);
            velocidadY = 0;
            enSuelo = true;
        } else {
            enSuelo = false; 
        }
        /*  velocidadY += GRAVEDAD;
        setPosicionY(getPosicionY() + velocidadY);
        //
         if (getPosicionY() < 400) {
        setPosicionY(400);
        velocidadY = 0;
        enSuelo = true;
    }*/
    }
    

    public void mover(){
        int posAnteriorY = getPosicionY();
        // Movimiento horizontal
        estadoDireccion.mover();
        // Física vertical
        actualizarFisica();
        hitbox.actualizar(getPosicionX(), getPosicionY());
        notificarObservers();
       /*   posicionYAnterior = getPosicionY();
        estadoDireccion.mover();  // Movimiento horizontal
        actualizarFisica();       // Aplica gravedad
        notificarObservers();*/
        
	}

   void moverLogs()
   {
/*        System.out.println("[DEBUG] Jugador - Y: " + getPosicionY() + */
                       /*" | VelocidadY: " + velocidadY + */
                       /*" | EnSuelo: " + enSuelo + */
                       /*" | Cambio Y: " + (getPosicionY() - posAnteriorY));*/
        
        /*System.out.println("ME ESTOY MOVIENDO");*/

   }

    @Override
    public void accept(Visitor v){
       v.visit(this);
    }

    public boolean muerto(){
        return vidas == 0;
    }
    /*  public void aterrizarEnPlataforma(int yPlataforma) {
        setPosicionY(yPlataforma - getAlto());
        velocidadY = 0;
        enSuelo = true;
        hitbox.actualizar(getPosicionX(), getPosicionY());
    }*/

    public int getPosicionYAnterior() {
        return posicionYAnterior; 
    }

    public void setEnSuelo(boolean enSuelo) {
        this.enSuelo = enSuelo;
    }
}
