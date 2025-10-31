package Enemigo;

import Fabricas.Sprites;
import Visitor.Visitable;

public abstract class CongelableVisitable extends Congelable implements Visitable {

    public CongelableVisitable(Sprites sprites, int posicionX, int posicionY, int puntajeEmpujado, int puntajeCongelado,
        int disparosRecibidos) {
        super(sprites, posicionX, posicionY, puntajeEmpujado, puntajeCongelado, disparosRecibidos);
    }
    
    public void congelar(){
        disparosRecibidos++;
        detenerPor(2000);
        if (disparosRecibidos > 3) {
            System.out.println("[BOLA GRANDE] Congelando a: " + getClass().getSimpleName());
            this.detenido = true;
            this.misSprites.setEstadoActual(0);
            disparosRecibidos = 0;
            notificarObservers();
        }
    }
}
