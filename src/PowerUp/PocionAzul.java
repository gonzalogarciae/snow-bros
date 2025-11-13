package PowerUp;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;
import Sonido.GestorSonidos;

public class PocionAzul extends PowerUp {

    public PocionAzul(Sprites sprites, int posicionX, int posicionY) {
		super(sprites, posicionX, posicionY);
		this.puntaje = 300;
	}

    @Override
	public void visit(Jugador jugador){
		jugador.corriendo(5,4);
		jugador.setEstaCorriendo(true);
		jugador.setPuntaje(puntaje);
		GestorSonidos.getInstancia().reproducir("powerUp");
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
