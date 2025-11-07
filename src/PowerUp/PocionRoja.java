package PowerUp;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;
import Sonido.GestorSonidos;

public class PocionRoja extends PowerUp {

	protected int puntaje = 300;

    public PocionRoja(Sprites sprites, int posicionX, int posicionY) {
		super(sprites, posicionX, posicionY);
	}

    @Override
	public void visit(Jugador jugador){
		jugador.setDanio(2);
		jugador.setPuntaje(puntaje);
		GestorSonidos.getInstancia().reproducir("powerUp");
	}

	@Override
	public void visit(ProyectilDeNieve b) {
		
	}

	@Override
	public void visit(RanaDeFuego r) {
		
	}

	@Override
	public void visit(TrollAmarillo t) {
		
	}

	@Override
	public void visit(DemonioRojo d) {
		
	}

	@Override
	public void visit(Fantasma f) {
		
	}

	@Override
	public void visit(Calabaza c) {
		
	}

	@Override
	public void visit(Moghera m) {
		
	}

	@Override
	public void visit(Kamakichi k) {
		
	}

}