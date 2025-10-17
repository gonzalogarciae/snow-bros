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
        //
    }

    public boolean muerto(){
        return vidas == 0;
    }

    public void setPuntaje(int puntaje){
        this.puntaje += puntaje;
    }

    public void setVidas(int v){
        this.vidas += vidas;
    }

    public void setDanio(int danio, int tiempo){
        //ver implementacion y nombre de DAÑO
        this.danioActual *= danio;
    }

    public void accept(Visitor v){

    }

    @Override
    public Sprites getSprites() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getSprites'");
    }

    @Override
    public int getVidas() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getVidas'");
    }

    @Override
    public int getPuntaje() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPuntaje'");
    }

    @Override
    public int getVelocidad() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getVelocidad'");
    }
}
