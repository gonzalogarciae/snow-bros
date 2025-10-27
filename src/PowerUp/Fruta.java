package PowerUp;

import Fabricas.Sprites;
import Logica.Jugador;

public class Fruta extends PowerUp {
	
	protected int puntaje = 500;

    public Fruta(Sprites sprites, int posicionX, int posicionY) {
		super(sprites, posicionX, posicionY);
	}

	public void visit(Jugador jugador){
		jugador.setPuntaje(puntaje);
	}
}