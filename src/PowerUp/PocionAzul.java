package PowerUp;

import Fabricas.Sprites;
import Logica.Jugador;
import Sonido.GestorSonidos;

public class PocionAzul extends PowerUp {

	protected int puntaje = 300;

    public PocionAzul(Sprites sprites, int posicionX, int posicionY) {
		super(sprites, posicionX, posicionY);
	}

    @Override
	public void visit(Jugador jugador){
		jugador.setVelocidad(5, 7);
		jugador.setEstaCorriendo(true);
		jugador.setPuntaje(puntaje);
		GestorSonidos.getInstancia().reproducir("powerUp");
	}
}
