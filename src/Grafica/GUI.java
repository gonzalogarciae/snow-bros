package Grafica;

import Logica.ControladorJuego;
import Logica.EntidadJugador;
import Logica.EntidadLogica;
import Sonido.GestorSonidos;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;


public class GUI implements ControladorVistas, ControladorGrafica{

	protected JFrame ventana;
	protected PanelPantallaPrincipal panelPantallaPrincipal;
	protected PanelPantallaJuego panelPantallaJuego;
	protected PanelPantallaPuntaje panelPantallaPuntaje;
	protected PanelPantallaModo panelPantallaModo;
	protected PanelPantallaCargarPartida panelPantallaCargarPartida;
	protected PanelPantallaPuntaje panelPantallaPuntajes;
	protected PanelPantallaRegistrarUsuario panelPantallaRegistrarUsuario;
	protected PanelPantallaGameOver panelPantallaGameOver;
	protected PanelPantallaGanaste panelPantallaGanaste;
	protected ControladorJuego controladorJuego;
	protected ControladorGrafica controladorGrafica;
	protected String nombreUsuario;
	protected int modoDeJuego;
	protected int estiloDeJuego;
	
	public GUI() {
		panelPantallaPuntaje = new PanelPantallaPuntaje(this);
		panelPantallaPrincipal = new PanelPantallaPrincipal(this);
		panelPantallaJuego = new PanelPantallaJuego(this);
		panelPantallaCargarPartida = new PanelPantallaCargarPartida(this);
		panelPantallaModo = new PanelPantallaModo(this);
		panelPantallaRegistrarUsuario = new PanelPantallaRegistrarUsuario(this);
		panelPantallaGameOver = new PanelPantallaGameOver(this);
		panelPantallaGanaste=new PanelPantallaGanaste(this);
		configurarVentana();
		registrarOyenteVentana();
		mostrarPantallaInicial();
	}

	public void setModoJuego(int modo) {
        this.modoDeJuego = modo;
    }

	public void setEstiloDeJuego(int estilo) {
    	this.estiloDeJuego = estilo;
		controladorJuego.cambiarEstiloJuego(estilo); 
    	System.out.println("[GUI] Estilo cambiado a: " + estilo);
	}

	public void setNombreUsuario(String nombre){
		nombreUsuario = nombre;
	}

	public int getModoDeJuego() {
        return this.modoDeJuego;
    }

	public int getEstiloDeJuego() {
		return this.estiloDeJuego;
	}

	public PanelPantallaJuego getPantallaJuego(){
		return panelPantallaJuego;
	}
	
	protected void configurarVentana() {
		ventana = new JFrame("Snow Bros");
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setResizable(false);
		ventana.setSize(ConstantesVistas.VENTANA_ANCHO, ConstantesVistas.VENTANA_ALTO);
		ventana.setLocationRelativeTo(null);
		ventana.setVisible(true);
		ventana.setFocusable(true);
	}
	
	protected void registrarOyenteVentana() {
		ventana.addKeyListener(new KeyAdapter() {

			@Override
			public void keyPressed(KeyEvent e) {
				switch (e.getKeyCode()) {
					case KeyEvent.VK_A:
						controladorJuego.cambiarDireccionJugador(ConstantesTeclado.IZQUIERDA);
						break;
					case KeyEvent.VK_D:
						controladorJuego.cambiarDireccionJugador(ConstantesTeclado.DERECHA);
						break;
					case KeyEvent.VK_W:
						controladorJuego.jugadorArriba();
						break;
					case KeyEvent.VK_S:
						controladorJuego.jugadorAbajo();
						break;
					case KeyEvent.VK_SPACE:
						controladorJuego.lanzarProyectilDeNieve();
						break;
				}
			}

			@Override
			public void keyReleased(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_D) {
					controladorJuego.cambiarDireccionJugador(ConstantesTeclado.NEUTRAL); 
				}
				if (e.getKeyCode() == KeyEvent.VK_W || e.getKeyCode() == KeyEvent.VK_S){
				}
			}
		});
	}
	
	public void accionarInicioJuego() { 
		controladorJuego.cambiarModoJuego(this.modoDeJuego);
		controladorJuego.setDatosJugador(nombreUsuario, panelPantallaPuntaje.getPuntajes());
		panelPantallaJuego.setEstiloJuego(this.estiloDeJuego);
		mostrarPantallaJuego();
		controladorJuego.iniciar();
	}

	public void accionarPantallaPrincipal(){
		mostrarPantallaInicial();
	}
	
	public void accionarPantallaPuntajes() {
		mostrarPantallaPuntajes();
	}
	
	public void accionarPantallaModoJuego() {
		mostrarPantallaModo();
	}
	
	public void accionarPantallaCargarPartida() {
		mostrarPantallaCargarPartida();
	}

	public void accionarPantallaGameOver() {
		mostrarPantallaGameOver();
	}

	public void accionarPantallaGanaste() {
		mostrarPantallaGanaste();
	}

	public void accionarPantallaRegistrarUsuario(){
		mostrarPantallaRegistrarUsuario();
	}

	public void registrarControladorJuego(ControladorJuego controladorJuego){
		this.controladorJuego = controladorJuego;
	}
	
	public Observer registrarEntidad(EntidadLogica entidadLogica) {
		Observer observerEntidad = panelPantallaJuego.incorporarEntidad(entidadLogica);
		refrescar();
		return observerEntidad;
	}
	
	public Observer registrarJugador(EntidadJugador entidadJugador) {
		Observer observerJugador = panelPantallaJuego.incorporarEntidadJugador(entidadJugador);
		refrescar();
		return observerJugador;
	}
	
	public Observer registrarSilueta(EntidadLogica silueta) {
		Observer observerSilueta = panelPantallaJuego.incorporarSilueta(silueta);
		refrescar();
		return observerSilueta;
	}

	public void mostrarPantallaInicial() {
		ventana.setContentPane(panelPantallaPrincipal);
		GestorSonidos.getInstancia().loop("panelPantalla");
		refrescar();
	}

	public void mostrarPantallaModo(){
		ventana.setContentPane(panelPantallaModo);
		refrescar();
	}

	public void mostrarPantallaCargarPartida(){
		ventana.setContentPane(panelPantallaCargarPartida);
		refrescar();
	}
	
	public void mostrarPantallaJuego() {
		ventana.setContentPane(panelPantallaJuego);
		GestorSonidos.getInstancia().detener("panelPantalla");
		refrescar();
	}

	public void mostrarPantallaPuntajes() {
		panelPantallaPuntaje.actualizar();
		ventana.setContentPane(panelPantallaPuntaje);
		refrescar();
	}

	public void mostrarPantallaGameOver() {
		ventana.setContentPane(panelPantallaGameOver);
		refrescar();
	}
	
	public void mostrarPantallaGanaste() {
		ventana.setContentPane(panelPantallaGanaste);
		refrescar();
	}

	public void mostrarPantallaRegistrarUsuario(){
		ventana.setContentPane(panelPantallaRegistrarUsuario);
		refrescar();
	}
	
	protected void refrescar() {
		ventana.revalidate();
		ventana.repaint();
	}
	
	public void actualizarTiempoEnPantalla(int tiempoRestante) {
		panelPantallaJuego.actualizarTiempo(tiempoRestante);
	}

	@Override
	public void actualizarNivelEnPantalla(int nivel) {
		panelPantallaJuego.actualizarNivel(nivel);
	}
}
