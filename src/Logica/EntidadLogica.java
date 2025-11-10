package Logica;

import Fabricas.Sprites;

public interface EntidadLogica {
   public Sprites getSprites();
   public int getPosicionX();
   public int getPosicionY();
   public HitBox getHitBox();
   public boolean debeDibujarse() ;

}

