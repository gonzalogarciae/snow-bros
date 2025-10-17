package Enemigo;

import Fabricas.Sprites;
import Visitor.Visitable;
import Visitor.Visitor;

public class Congelable extends Enemigo implements Visitable{

    protected int disparosRecibidos = 5;

    public Congelable(Sprites sprites, int posicionX, int posicionY, int puntajeEmpujado, int puntajeCongelado, int disparosRecibidos){
        super(sprites, posicionX, posicionY, puntajeEmpujado, puntajeCongelado, disparosRecibidos);
    }

    @Override
    public void accept(Visitor c){
        //hacer
    }
}