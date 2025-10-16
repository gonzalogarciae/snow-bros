package Grafica;

import Juego.ControladorJuego;
import Juego.EntidadJugador;
import Juego.EntidadLogica;

public interface ControladorGrafica {
    public void registrarControladorJuego(ControladorJuego controladorJuego);
    public void mostrarPantallaInicial();
    public void mostrarPantallaCarrera();
	public void mostrarPantallaFinJuego();
	public Observer registrarEntidad(EntidadLogica entidadLogica);
	public Observer registrarJugador(EntidadJugador entidadJugador);
	public Observer registrarSilueta(EntidadLogica silueta);
}
