package Obstaculo;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.BolaDeNieve;

public class SueloResbaladizo extends Obstaculo{

    protected int distanciaAlPiso;

    public SueloResbaladizo(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        // distanciaAlPiso=-31;
          hitbox = new HitBox(posicionX, posicionY, 25, 5); 
    }

    public int getDistanciaAlPiso(){
        return distanciaAlPiso;
    }

    public int getPosicionY(){
        return posicionY+distanciaAlPiso;
    }

    public void visit(Jugador j){
        j.setVelocidad(1, 2);
		j.setEstaCorriendo(true);  
    }

    @Override
    public void visit(RanaDeFuego r) {}

    @Override
    public void visit(TrollAmarillo t) {}

    @Override
    public void visit(DemonioRojo d) {}

    @Override
    public void visit(Fantasma f) {}

    @Override
    public void visit(Calabaza c) {}

    @Override
    public void visit(Moghera m) {}

    @Override
    public void visit(Kamakichi k) {}

    @Override
    public void visit(BolaDeNieve b) {}

    @Override
    public void visit(Obstaculo obstaculo) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}