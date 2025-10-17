package PowerUp;

import Fabricas.Sprites;
import Logica.Jugador;

public class PocionAzul extends PowerUp {

    public PocionAzul(Sprites sprites, int posicionX, int posicionY) {
		super(sprites, posicionX, posicionY, 300);
	}

    @Override
	public void visit(Jugador jugador){
		//hacer
	}
}