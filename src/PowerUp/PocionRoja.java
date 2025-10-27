package PowerUp;

import Fabricas.Sprites;
import Logica.Jugador;
import Sonido.GestorSonidos;

public class PocionRoja extends PowerUp {

	protected int puntaje = 300;

    public PocionRoja(Sprites sprites, int posicionX, int posicionY) {
		super(sprites, posicionX, posicionY);
	}

    @Override
	public void visit(Jugador jugador){
		jugador.setDanio(2,10);
		//ver tiempo
		jugador.setPuntaje(puntaje);
		GestorSonidos.getInstancia().reproducir("powerUp");
	}
}