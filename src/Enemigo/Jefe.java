package Enemigo;

import Fabricas.Sprites;

public class Jefe extends Enemigo implements Visitor{
    
    public Jefe(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY, 5000, 1000);
    }

    public void lanzarHabilidad(){
        //hacer
    }
}