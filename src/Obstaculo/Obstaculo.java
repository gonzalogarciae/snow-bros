package Obstaculo;

import Fabricas.Sprites;
import Logica.Entidad;
import Logica.HitBox;
import Logica.Nivel;
import Visitor.Visitor;

public abstract class Obstaculo extends Entidad implements Visitor{
    protected int distanciaPared;
    protected Nivel nivel;
    public Obstaculo(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        distanciaPared=-1;
        //hitbox = new HitBox(posicionX, posicionY, 100, 36); 
    }
     public int getXSuperficieParedIzquierda() {
        return getPosicionX() - getHitBox().getAncho() / 2 + distanciaPared;
    }

    public int getXSuperficieParedDerecha() {
        return getPosicionX() + getHitBox().getAncho() / 2 + distanciaPared;
    }
   public void setNivel(Nivel nivel) {
    this.nivel = nivel;
   }

}