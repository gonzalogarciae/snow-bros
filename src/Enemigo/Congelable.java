package Enemigo;

import Fabricas.Sprites;

public abstract class Congelable extends Enemigo {

    public Congelable(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

    public boolean getCongelado(){
        return congelado;
    }

    public boolean setCongelado(boolean c){
        return congelado = c;
    }
}