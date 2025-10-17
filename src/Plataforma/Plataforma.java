package Plataforma;

import Fabricas.Sprites;
import Logica.Entidad;

public class Plataforma extends Entidad implements Visitor{

    protected int puntaje;

    public Plataforma(Sprites sprites, int posicionX, int posicionY, int puntaje){
        super(sprites, posicionX, posicionY);
        this.puntaje = puntaje;
    }

    public int getPuntaje(){
        return puntaje;
    }
}