package Enemigo;

import Fabricas.Sprites;
import Visitor.Visitable;

public abstract class CongelableVisitable extends Congelable implements Visitable {

    public CongelableVisitable(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
    }
    
    public void congelar(int danio){
        sumarDisparosRecibidos(danio);
        detenerPor(4000);
        this.misSprites.setEstadoActual(10 + disparosRecibidos);
        this.detenido = true;
        notificarObservers();
    }
}
