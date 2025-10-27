package PowerUp;

import Fabricas.Sprites;
import Logica.Jugador;

public class VidaExtra extends PowerUp {

	protected int puntaje = 0;

    public VidaExtra(Sprites sprites, int posicionX, int posicionY) {
		super(sprites, posicionX, posicionY);
	}

    @Override
	public void visit(Jugador jugador){
		jugador.setVidas(1);
	}
}