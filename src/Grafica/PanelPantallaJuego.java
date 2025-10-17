package Grafica;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.Point;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import Logica.EntidadJugador;
import Logica.EntidadLogica;



public class PanelPantallaJuego extends PanelVista {

	private static final long serialVersionUID = -1366756178696496543L;
	private JPanel panelJuego;
	private JPanel panelInformacion;
	private JLabel imagenFondoPanelJuego;
	private JLabel imagenFondoPanelInformacion;
	private JScrollPane panelScrollJuego;
	private JLabel labelPuntaje;

	public PanelPantallaJuego(ControladorVistas controladorVistas) {
		super(controladorVistas);
		setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));
		setLayout(new BorderLayout());
		setDoubleBuffered(true);
		agregarPanelInformacion();
		agregarPanelJuegoConFondoYScroll();
	}
	
	public Observer incorporarEntidad(EntidadLogica entidadLogica) {
		ObserverGrafico observerGrafico = new ObserverGrafico(entidadLogica);
		imagenFondoPanelJuego.add(observerGrafico);	
		return observerGrafico;
	}
	
	public Observer incorporarEntidadJugador(EntidadJugador entidadJugador) {
		ObserverJugador observerJugador = new ObserverJugador(this, entidadJugador);
		imagenFondoPanelJuego.add(observerJugador);
		actualizarInfoJugador(entidadJugador);
		return observerJugador;
	}
	
	public Observer incorporarSilueta(EntidadLogica entidadLogica) {
		ObserverGrafico observerGrafico = new ObserverGrafico(entidadLogica);
		imagenFondoPanelJuego.setIcon(new ImageIcon(getClass().getClassLoader().getResource(entidadLogica.getSprites().getRutaImagenActual())));
		imagenFondoPanelJuego.setBounds(0,0, imagenFondoPanelJuego.getIcon().getIconWidth(), imagenFondoPanelJuego.getIcon().getIconHeight());
		panelJuego.setPreferredSize(new Dimension(imagenFondoPanelJuego.getIcon().getIconWidth(), imagenFondoPanelJuego.getIcon().getIconHeight()));
		return observerGrafico;
	}
		
	protected void actualizarInfoJugador(EntidadJugador jugador) {
		actualizarLabelsInformacion(jugador);
		actualizarScrollHaciaJugador(jugador);
	}
	
	protected void actualizarLabelsInformacion(EntidadJugador jugador) {
		labelPuntaje.setText( textoConCantidadDigitos(jugador.getPuntaje(), 5) );
		//faltaria nivel actual, tiempo disponible y vidas restantes como info disponible 
		
	}
	
	protected String textoConCantidadDigitos(int numero, int digitos) {
		String textoAutocompletado = "";
		if (enRango(numero, 0, 9)) {
			textoAutocompletado = "0000" + numero;
		}else {
			if (enRango(numero, 10, 99)) {
				textoAutocompletado = "000" + numero;
			}else {
				if (enRango(numero, 100, 999)) {
					textoAutocompletado = "00" + numero;
				}else {
					if(enRango(numero, 1000, 9999)) {
						textoAutocompletado = "0" + numero;
					}else {
						textoAutocompletado += numero;
					}
				}
			}
		}
		return textoAutocompletado;
	}
	
	protected boolean enRango(int numero, int piso, int techo) {
		boolean retorno;
		retorno = numero >= piso;
		retorno = retorno && (numero <= techo);
		return retorno;
	}
	
	// Operacion para observer de jugador
	
	protected void actualizarScrollHaciaJugador(EntidadJugador jugador) {
		int posYJugador = AdaptadorPosicionPixel.transformarY(jugador.getPosicionY());
		int margenDebajoJugador = ConstantesVistas.MARGEN_DEBAJO_JUGADOR;
		int viewportNuevoY =  (posYJugador + margenDebajoJugador) - ConstantesVistas.PANEL_ALTO;
		panelScrollJuego.getViewport().setViewPosition(new Point(0,viewportNuevoY));		
	}
	
	// Operaciones propias para construccion de PanelPantallaJuego
	
	protected void agregarPanelJuegoConFondoYScroll() {
		imagenFondoPanelJuego = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/Imagenes/fondoJuego.png"));
		Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVistas.PANEL_JUEGO_ANCHO, ConstantesVistas.PANEL_ALTO, Image.SCALE_SMOOTH);
		Icon iconoImagenEscalado = new ImageIcon(imagenEscalada);
		imagenFondoPanelJuego.setIcon(iconoImagenEscalado);
		imagenFondoPanelJuego.setLayout(null);
		imagenFondoPanelJuego.setBounds(0,0, ConstantesVistas.PANEL_JUEGO_ANCHO, ConstantesVistas.PANEL_ALTO);
		add(imagenFondoPanelJuego);
		
		panelJuego = new JPanel(null);
		panelJuego.setPreferredSize(new Dimension(ConstantesVistas.PANEL_JUEGO_ANCHO, ConstantesVistas.PANEL_ALTO));
		panelJuego.add(imagenFondoPanelJuego);
		
		panelScrollJuego = new JScrollPane(panelJuego);
		panelScrollJuego.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		panelScrollJuego.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
		panelScrollJuego.setWheelScrollingEnabled(false);
		panelScrollJuego.setBounds(0, 0, ConstantesVistas.PANEL_JUEGO_ANCHO, ConstantesVistas.PANEL_ALTO);
			
		add(panelScrollJuego, BorderLayout.CENTER);
	}


		
	protected void agregarPanelInformacion() {
		panelInformacion = new JPanel();
		panelInformacion.setLayout(null);
		panelInformacion.setPreferredSize(new Dimension(ConstantesVistas.PANEL_INFORMACION_ANCHO, ConstantesVistas.PANEL_ALTO));
		agregarImagenFondoPanelInformacion();
		agregarLabelsEditablesInformacion();
		add(panelInformacion, BorderLayout.EAST);
	}
	
	protected void agregarImagenFondoPanelInformacion() {
		
	}
	
	protected void agregarLabelsEditablesInformacion() {
		
	}	
	
	protected void decorarLabelsInformacion() {
		
	}
}