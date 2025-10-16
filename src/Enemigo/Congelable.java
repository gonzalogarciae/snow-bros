package Enemigo;

public class Congelable extends Enemigo {

    protected int disparosRecibidos = 5;

    public Congelable(Sprites sprites, int posicionX, int posicionY, int puntajeEmpujado, int puntajeCongelado){){
        super(sprites, posicionX, posicionY, puntajeEmpujado, puntajeCongelado);
    }
    public void accept(Colisionable c){
        //hacer
    }
}