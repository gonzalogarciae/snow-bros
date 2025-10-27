package Enemigo;

import Fabricas.Sprites;

public abstract class Jefe extends Congelable {
    
    public Jefe(Sprites sprites, int posicionX, int posicionY, int puntajeEmpujado, int puntajeCongelado, int disparosRecibidos){
        super(sprites, posicionX, posicionY, 5000, 1000, 0);
    }

}