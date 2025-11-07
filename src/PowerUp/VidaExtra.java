package PowerUp;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;
import Sonido.GestorSonidos;

public class VidaExtra extends PowerUp {

	protected int puntaje = 0;

    public VidaExtra(Sprites sprites, int posicionX, int posicionY) {
		super(sprites, posicionX, posicionY);
		hitbox = new HitBox(posicionX, posicionY, 63, 53);
	}

    @Override
	public void visit(Jugador jugador){
		jugador.setVidas(1);
		GestorSonidos.getInstancia().reproducir("vidaExtra");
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