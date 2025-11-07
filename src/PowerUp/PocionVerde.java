package PowerUp;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.Jugador;
import Logica.Nivel;
import Proyectil.ProyectilDeNieve;
import Sonido.GestorSonidos;
import java.util.LinkedList;

public class PocionVerde extends PowerUp {

    protected int puntaje = 300;
	protected Nivel nivel;

    public PocionVerde(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
    }

    @Override
    public void visit(Jugador jugador) {
        jugador.setPuntaje(puntaje);
        GestorSonidos.getInstancia().reproducir("powerUp");
        detenerEnemigos(getNivel().getEnemigos());
    }

    public void detenerEnemigos(LinkedList<Enemigo> enemigos) {
        for (Enemigo enemigo : enemigos) {
            enemigo.detenerPor(2000); // Ahora esto funcionará correctamente
        }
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