package PowerUp;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;

public class Fruta extends PowerUp {
	
	protected int puntaje = 500;

    public Fruta(Sprites sprites, int posicionX, int posicionY) {
		super(sprites, posicionX, posicionY);
	}

	public void visit(Jugador jugador){
		jugador.setPuntaje(puntaje);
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

	@Override
	public void visit(ProyectilDeNieve b) {
	
	}
}