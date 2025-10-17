package Logica;

import Fabricas.Sprites;

public class Jugador extends Entidad implements Visitable{

    protected int vidas;
    protected int puntaje;
    protected int velocidad;
    protected boolean enElAire;
    protected int danioActual;
    protected int danioPorDefecto;

    public Jugador(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

    public void moverIzquierda(){
        //hacer
    }

    public void moverDerecha(){
        //hacer
    }

    public void setVelocidad(int velocidad, int tiempo){
        //
    }

    public boolean estaSaltando(){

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
        this.danioActual *= dano;
    }

    public void accept(Visitor v){

    }
}
