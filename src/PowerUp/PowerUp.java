package PowerUp;

import Fabricas.FabricaEntidades;
import Fabricas.Sprites;
import Logica.*;
import Visitor.Visitor;
import java.util.Random;


public abstract class PowerUp extends Entidad implements Visitor{

    protected int puntaje;
    protected static final int TIEMPO_EFECTO = 5;
    protected static final int TIEMPO_A_RECOJER = 7;
    protected Nivel nivel;
    protected static Random random = new Random();

    protected PowerUp(Sprites sprites, int posicionX, int posicionY) {
		super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX, posicionY, 34, 49); 
	}

    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public int getPuntaje(){
        return puntaje;
    }

    public Nivel getNivel() {
       return nivel;
    }

    public void actualizar(){
    
    }

    
}
