package Enemigo;

import Fabricas.Sprites;
import Visitor.Visitor;

public class Jefe extends Enemigo implements Visitor{
    
    public Jefe(Sprites sprites, int posicionX, int posicionY, int puntajeEmpujado, int puntajeCongelado, int disparosRecibidos){
        super(sprites, posicionX, posicionY, 5000, 1000, 0);
    }

    public void lanzarHabilidad(){
        //hacer
    }
}