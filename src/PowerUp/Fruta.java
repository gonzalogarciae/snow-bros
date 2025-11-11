package PowerUp;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.Jugador;
import Logica.Nivel;
import Proyectil.ProyectilDeNieve;
import Sonido.GestorSonidos;

public class Fruta extends PowerUp {
	protected boolean esFruta=true;
	protected int puntaje = 500;
	private int ticksEnPantalla = 0;

    public Fruta(Sprites sprites, int posicionX, int posicionY) {
		super(sprites, posicionX, posicionY);
	}

    public void setFruta(){
		esFruta = true;
	}

	public void setNivel(Nivel nivel) {
    	this.nivel = nivel;
   	}

	@Override
	public void actualizar() {
		ticksEnPantalla++;
		if (ticksEnPantalla > TIEMPO_A_RECOJER * 60) {
			nivel.eliminarPowerUp(this);
			System.out.println("[FRUTA] Desapareció por tiempo");
		}
	}
   
	public void visit(Jugador jugador){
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