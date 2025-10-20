package Logica;

import EstadoDireccion.EstadoDireccion;
import Fabricas.Sprites;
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

    public Jugador(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        estadoDireccion = new EstadoDireccion(this);
        vidas = 3;
        puntaje = 0;
        velocidad = 40; //ver
        danioActual = 1; //ver
        danioPorDefecto = 1;
    }

    public void setDireccion(int direccion){
		estadoDireccion.cambiarDireccion(direccion);
		this.misSprites.setEstadoActual(getClaveRepresentandoEstado());
		notificarObservers();
	}

    protected int getClaveRepresentandoEstado(){
		// To DO: Este metodo solo considera como estado la direccion a la que apunta el auto
		// La clave debera considerar cuestiones extras, como por ejmplo, si contiene misiles,
		// lo que posiblemente redundara en otros sprites representando al jugador.
		return estadoDireccion.getDireccionEnGrados();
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

    public void mover(){
		estadoDireccion.mover();
		notificarObservers();
	}

     @Override
    public void accept(Visitor v){

    }

    public boolean muerto(){
        return vidas == 0;
    }

}
