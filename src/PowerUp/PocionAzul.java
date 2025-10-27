package PowerUp;

import Fabricas.Sprites;
import Logica.Jugador;

public class PocionAzul extends PowerUp {

	protected int puntaje = 300;

    public PocionAzul(Sprites sprites, int posicionX, int posicionY, int puntaje) {
		super(sprites, posicionX, posicionY, 300);
	}

    @Override
	public void visit(Jugador jugador){
		jugador.setVelocidad(5, 7);
		jugador.setSprites(5);
	}
}
