package PowerUp;

import Fabricas.Sprites;

public class PowerUp extends Entidad implements Visitor{

    protected int puntaje;
    protected static final int TIEMPO_EFECTO = 5;
    protected static final int TIEMPO_A_RECOJER = 7;

    protected PowerUp(Sprites sprites, int posicionX, int posicionY, int puntaje) {
		super(sprites, posicionX, posicionY);
		this.puntaje = puntaje;
	}

    public int getPuntaje(){
        return puntaje;
    }
    
}