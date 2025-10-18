package PowerUp;

import Fabricas.Sprites;
import Logica.Jugador;

public class PocionVerde extends PowerUp {

	protected int puntaje = 300;

    public PocionVerde(Sprites sprites, int posicionX, int posicionY, int puntaje) {
		super(sprites, posicionX, posicionY, 300);
	}

    @Override
	public void visit(Jugador jugador){
		jugador.setPuntaje(puntaje);
	}

	public void detenerEnemigos(){
		//hacer
	}
}