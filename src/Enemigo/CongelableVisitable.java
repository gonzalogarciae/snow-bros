package Enemigo;

import Fabricas.Sprites;
import Visitor.Visitable;
import Visitor.Visitor;

public class CongelableVisitable extends Congelable implements Visitable {

    public CongelableVisitable(Sprites sprites, int posicionX, int posicionY, int puntajeEmpujado, int puntajeCongelado,
        int disparosRecibidos) {
        super(sprites, posicionX, posicionY, puntajeEmpujado, puntajeCongelado, disparosRecibidos);
    }

    public void accept(Visitor c) {
    }
    
}
