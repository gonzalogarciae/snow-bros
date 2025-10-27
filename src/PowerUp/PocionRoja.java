package PowerUp;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.Jugador;
import Proyectil.BolaDeNieve;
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
	public void visit(BolaDeNieve b) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'visit'");
	}
}