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