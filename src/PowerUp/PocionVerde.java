package PowerUp;

import Fabricas.Sprites;
import Logica.Jugador;

public class PocionVerde extends PowerUp {

    public PocionVerde(Sprites sprites, int posicionX, int posicionY) {
		super(sprites, posicionX, posicionY, 300);
	}

    @Override
	public void visit(Jugador jugador){
		//hacer
	}

	public void detenerEnemigos(){
		//hacer
	}
}