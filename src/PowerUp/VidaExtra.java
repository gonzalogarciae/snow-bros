package PowerUp;

import Fabricas.Sprites;
import Logica.Jugador;

public class VidaExtra extends PowerUp {

    public VidaExtra(Sprites sprites, int posicionX, int posicionY) {
		super(sprites, posicionX, posicionY, 0);
	}

    @Override
	public void visit(Jugador jugador){
		//hacer
	}
}