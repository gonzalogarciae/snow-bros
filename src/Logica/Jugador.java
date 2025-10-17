package Logica;

import Fabricas.Sprites;

public class Jugador extends Entidad implements Visitable{

    protected int vidas;
    protected int puntaje;
    protected int velocidad;
    protected boolean enElAire;
    protected int danoActual;
    protected int danoPorDefecto;

    public Jugador(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

    public void moverIzquierda(){
        //hacer
    }

    public void moverDerecha(){
        //hacer
    }

    public void actualizarVelocidad(int velocidad, int tiempo){
        //
    }

    public void actualizarPosicionX(int posicionX){
        this.posicionX = posicionX;
    }

    public void actualizarPosicionY(int posicionY){
        this.posicionY = posicionY;
    }

    public boolean estaSaltando(){

        //
    }

    public boolean muerto(){
        return vidas == 0;
    }

    public void actualizarPuntaje(int puntaje){
        this.puntaje += puntaje;
    }

    public void actualizarVidas(int v){
        this.vidas += vidas;
    }

    public void actualizarDano(int dano, int tiempo){
        //ver implementacion y nombre de DAÑO
        this.danoActual *= dano;
    }

    public void accept(Visitor v){

    }
}
