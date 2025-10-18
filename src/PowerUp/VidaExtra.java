package PowerUp;

import Fabricas.Sprites;
import Logica.Jugador;

public class VidaExtra extends PowerUp {

	protected int puntaje = 0;

    public VidaExtra(Sprites sprites, int posicionX, int posicionY, int puntaje) {
		super(sprites, posicionX, posicionY, 0);
	}

    @Override
	public void visit(Jugador jugador){
		jugador.setVidas(1);
	}
}