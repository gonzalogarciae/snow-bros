package Grafica;

import javax.swing.JFrame;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import Juego.ControladorJuego;
import Juego.EntidadJugador;
import Juego.EntidadLogica;

public class GUI implements ControladorVistas, ControladorGrafica{
	protected JFrame ventana;
	protected PanelPantallaPrincipal panelPantallaPrincipal;
	protected PanelPantallaJuego panelPantallaJuego;
	protected PanelPantallaPuntaje panelPantallaPuntaje;
	protected ControladorJuego controladorJuego;
	
	public GUI() {
		panelPantallaPuntaje = new PanelPantallaPuntaje(this);
		panelPantallaPrincipal = new PanelPantallaPrincipal(this);
		panelPantallaJuego = new PanelPantallaJuego(this);
		configurarVentana();
		registrarOyenteVentana();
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
		ventana.addKeyListener(new KeyAdapter(){
			public void keyPressed(KeyEvent e){
				if (e.getKeyCode() == KeyEvent.VK_A){
					controladorJuego.cambiarDireccionJugador(ConstantesTeclado.IZQUIERDA);
				}
				if (e.getKeyCode() == KeyEvent.VK_D){
					controladorJuego.cambiarDireccionJugador(ConstantesTeclado.DERECHA);
				}
                if (e.getKeyCode() == KeyEvent.VK_W){
                    controladorJuego.cambiarDireccionJugador(ConstantesTeclado.ARRIBA);
                }
				if (e.getKeyCode() == KeyEvent.VK_SPACE){
					controladorJuego.lanzarBolasDeNieve();
				}
			}
		});
	}
		
	// De interfaz ControladorVistas
	
	public void accionarInicioJuego() {
		controladorJuego.iniciar();
	}
	
	public void accionarPantallaPuntajes() {
		// To Do
	}
	
	public void accionarPantallaModoJuego() {
		// To Do
	}
	
	public void cambiarModoJuego(int modo) {
		// To Do
	}
	
	// De interfaz ControladorGrafica

	public void registrarControladorJuego(ControladorJuego controlador_juego){
		this.controladorJuego = controladorJuego;
	}
	
	public Observer registrarEntidad(EntidadLogica entidadLogica) {
		Observer observerEntidad = panelPantallaJuego.incorporar_entidad(entidadLogica);
		refrescar();
		return observerEntidad;
	}
	
	public Observer registrarJugador(EntidadJugador entidad_jugador) {
		Observer observerJugador = panelPantallaJuego.incorporar_entidad_jugador(entidad_jugador);
		refrescar();
		return observerJugador;
	}
	
	public Observer registrarSilueta(EntidadLogica silueta) {
		Observer observerSilueta = panelPantallaJuego.incorporar_silueta(silueta);
		refrescar();
		return observerSilueta;
	}

	public void mostrarPantallaInicial() {
		ventana.setContentPane(panelPantallaPrincipal);
		refrescar();
	}
	
	public void mostrarPantallaJuego() {
		ventana.setContentPane(panelPantallaJuego);
		refrescar();
	}

	public void mostrarPantallaFinJuego() {
		// To Do
	}
	
	protected void refrescar() {
		ventana.revalidate();
		ventana.repaint();
	}
}