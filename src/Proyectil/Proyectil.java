package Proyectil;

import Fabricas.Sprites;
import Logica.Entidad;
import Visitor.Visitor;

public class Proyectil extends Entidad implements Visitor{

    public Proyectil(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }

    public void accept(Visitor c){
        
    }
}