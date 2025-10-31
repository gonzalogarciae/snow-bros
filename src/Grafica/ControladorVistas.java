package Grafica;

public interface ControladorVistas {
	public void accionarPantallaPrincipal();
	public void accionarInicioJuego();
	public void accionarPantallaPuntajes();
	public void accionarPantallaModoJuego();
	public void accionarPantallaCargarPartida();
	public void accionarPantallaGameOver();
	public void setNivel(int nivel);
	public void setModoJuego(int modo);
	public void setEstiloDeJuego(int estilo);

}