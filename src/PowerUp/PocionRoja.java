package PowerUp;

import Fabricas.Sprites;
import Logica.Jugador;

public class PocionRoja extends PowerUp {

    public PocionRoja(Sprites sprites, int posicionX, int posicionY) {
		super(sprites, posicionX, posicionY, 300);
	}

    @Override
	public void visit(Jugador jugador){
		//hacer
	}
}