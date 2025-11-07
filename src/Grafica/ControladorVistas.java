package Grafica;

public interface ControladorVistas {
	public void accionarPantallaPrincipal();
	public void accionarInicioJuego();
	public void accionarPantallaPuntajes();
	public void accionarPantallaModoJuego();
	public void accionarPantallaCargarPartida();
	public void accionarPantallaGameOver();
	public void accionarPantallaGanaste();
	public void accionarPantallaRegistrarUsuario();
	public void setModoJuego(int modo);
	public void setEstiloDeJuego(int estilo);
	public void setNombreUsuario(String nombre);

}