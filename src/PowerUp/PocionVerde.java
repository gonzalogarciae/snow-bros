package PowerUp;

import Enemigo.Enemigo;
import Fabricas.Sprites;
import Logica.Jugador;
import Sonido.GestorSonidos;
import java.util.LinkedList;

public class PocionVerde extends PowerUp {

	protected int puntaje = 300;

    public PocionVerde(Sprites sprites, int posicionX, int posicionY) {
		super(sprites, posicionX, posicionY);
	}

    @Override
	public void visit(Jugador jugador){
		jugador.setPuntaje(puntaje);
		GestorSonidos.getInstancia().reproducir("powerUp");
		//detenerEnemigos(getNivel().getEnemigos());
	}

	public void detenerEnemigos(LinkedList<Enemigo> enemigos){
		for(Enemigo enemigo: enemigos){
			enemigo.detenerPor(2000);
		}
	}
}