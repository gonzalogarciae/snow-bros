package PowerUp;

import Fabricas.Sprites;
import Logica.Jugador;

public class PocionRoja extends PowerUp {

	protected int puntaje = 300;

    public PocionRoja(Sprites sprites, int posicionX, int posicionY, int puntaje) {
		super(sprites, posicionX, posicionY, 300);
	}

    @Override
	public void visit(Jugador jugador){
		jugador.setDanio(1,10);
		//ver tiempo
		jugador.setPuntaje(puntaje);
	}
}