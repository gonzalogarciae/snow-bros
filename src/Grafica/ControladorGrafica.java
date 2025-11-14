package Grafica;

import Logica.ControladorJuego;
import Logica.EntidadJugador;
import Logica.EntidadLogica;

public interface ControladorGrafica {
    public void registrarControladorJuego(ControladorJuego controladorJuego);
    public void mostrarPantallaInicial();
    public void mostrarPantallaJuego();
	public void mostrarPantallaGameOver();
	public void mostrarPantallaGanaste();
	public void mostrarPantallaCargarPartida();
	public void mostrarPantallaRegistrarUsuario();
	public void actualizarTiempoEnPantalla(int tiempoRestante);
	public void actualizarNivelEnPantalla(int nivel);
	public Observer registrarEntidad(EntidadLogica entidadLogica);
	public Observer registrarJugador(EntidadJugador entidadJugador);
	public Observer registrarSilueta(EntidadLogica silueta);
	public PanelPantallaJuego getPantallaJuego();
}
