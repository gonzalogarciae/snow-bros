package Enemigo;

import Fabricas.Sprites;

public abstract class Congelable extends Enemigo {

    protected int disparosRecibidos = 0;

    public Congelable(Sprites sprites, int posicionX, int posicionY, int puntajeEmpujado, int puntajeCongelado, int disparosRecibidos){
        super(sprites, posicionX, posicionY, puntajeEmpujado, puntajeCongelado, disparosRecibidos);
    }

}