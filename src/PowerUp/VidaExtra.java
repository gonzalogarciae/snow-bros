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
		//if (jugador.getVidas() < 3){
			jugador.setVidas(1);
		//}
		GestorSonidos.getInstancia().reproducir("vidaExtra");
	}

	@Override
	public void visit(RanaDeFuego r) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'visit'");
	}

	@Override
	public void visit(TrollAmarillo t) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'visit'");
	}

	@Override
	public void visit(DemonioRojo d) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'visit'");
	}

	@Override
	public void visit(Fantasma f) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'visit'");
	}

	@Override
	public void visit(Calabaza c) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'visit'");
	}

	@Override
	public void visit(Moghera m) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'visit'");
	}

	@Override
	public void visit(Kamakichi k) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'visit'");
	}

	@Override
	public void visit(ProyectilDeNieve b) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'visit'");
	}
}