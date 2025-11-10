package Grafica;

import Logica.EntidadJugador;
import Logica.EntidadLogica;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.Point;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;


public class PanelPantallaJuego extends PanelVista {

	private static final long serialVersionUID = -1366756178696496543L;
	private JPanel panelJuego;
	private JPanel panelInformacion;
	private JLabel imagenFondoPanelJuego;
	private JLabel imagenFondoPanelInformacion;
	private JScrollPane panelScrollJuego;
	private JLabel labelPuntaje;
	private JLabel labelNivel;
	private JLabel labelVidas;
	private JLabel labelTiempo;
	private int estiloJuego;

	public PanelPantallaJuego(ControladorVistas controladorVistas) {
		super(controladorVistas);
		this.estiloJuego = 0;
		setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));
		setLayout(new BorderLayout());
		setDoubleBuffered(true);
		agregarPanelInformacion();
		agregarPanelJuegoConFondoYScroll();

		javax.swing.SwingUtilities.invokeLater(() -> {
        int maxY = panelJuego.getPreferredSize().height - panelScrollJuego.getViewport().getHeight();
        panelScrollJuego.getViewport().setViewPosition(new java.awt.Point(0, Math.max(0, maxY)));
    	});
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
    	if (entidadLogica == null) {
        	System.err.println("[ERROR] Se intentó incorporar null en incorporarSilueta!");
        	Thread.dumpStack();
        	return null;
    	}

    	if (entidadLogica.getSprites() == null) {
        	System.err.println("[WARN] La entidad " + entidadLogica.getClass().getSimpleName() +
                           " en posición (" + entidadLogica.getPosicionX() + ", " + entidadLogica.getPosicionY() +
                           ") no tiene sprites. ObserverGrafico no será creado.");
        	return null;
    	}

    	ObserverGrafico observerGrafico = new ObserverGrafico(entidadLogica);

    	// Set icon for the background panel (optional)
    	imagenFondoPanelJuego.setIcon(new ImageIcon(
        	getClass().getClassLoader().getResource(entidadLogica.getSprites().getRutaImagenActual())
    	));
    	imagenFondoPanelJuego.setBounds(0, 0,
        imagenFondoPanelJuego.getIcon().getIconWidth(),
        imagenFondoPanelJuego.getIcon().getIconHeight()
    	);
    	panelJuego.setPreferredSize(new Dimension(
        imagenFondoPanelJuego.getIcon().getIconWidth(),
        imagenFondoPanelJuego.getIcon().getIconHeight()
   		));

    	System.out.println("[DEBUG] ObserverGrafico creado para: " + entidadLogica.getClass().getSimpleName() +
                       " en (" + entidadLogica.getPosicionX() + ", " + entidadLogica.getPosicionY() + ")");

    	return observerGrafico;
	}
		
	protected void actualizarInfoJugador(EntidadJugador jugador) {
		actualizarLabelsInformacion(jugador);
	}
	
	protected void actualizarLabelsInformacion(EntidadJugador jugador) {
		labelPuntaje.setText(textoConCantidadDigitos(jugador.getPuntaje(), 5));
		labelVidas.setText(textoConCantidadDigitos(jugador.getVidas(), 3));	
	}

	public void actualizarNivel(int nivel) {
		labelNivel.setText(textoConCantidadDigitos(nivel, 5));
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
	
	public void actualizarScrollHaciaJugador(EntidadJugador jugador) {
		int posYJugador = AdaptadorPosicionPixel.transformarY(jugador.getPosicionY());
		int margenDebajoJugador = ConstantesVistas.MARGEN_DEBAJO_JUGADOR;
		int viewportNuevoY = (posYJugador + margenDebajoJugador) - ConstantesVistas.PANEL_ALTO;

		Point posicionActual = panelScrollJuego.getViewport().getViewPosition();
		int yActual = posicionActual.y;

		int pasos = 30; 
		int delay = 15; 
		int diferencia = viewportNuevoY - yActual;
		int paso = diferencia / pasos;

		javax.swing.Timer timer = new javax.swing.Timer(delay, null);
		final int[] contador = {0};

		timer.addActionListener(e -> {
			if (contador[0] < pasos) {
				int nuevoY = yActual + paso * contador[0];
				panelScrollJuego.getViewport().setViewPosition(new Point(0, nuevoY));
				contador[0]++;
			} else {
				panelScrollJuego.getViewport().setViewPosition(new Point(0, viewportNuevoY));
				((javax.swing.Timer) e.getSource()).stop();
			}
		});

		timer.start();
	}
		
	// Operaciones propias para construccion de PanelPantallaJuego
	
		public void setEstiloJuego(int estilo) {
		this.estiloJuego = estilo;
		actualizarFondoJuego();
	}

	private void actualizarFondoJuego() {
		String rutaFondo;
		if (estiloJuego == 2) {
			rutaFondo = "/Imagenes/Pantallas/fondoJuego2.png";
		} else {
			rutaFondo = "/Imagenes/Pantallas/fondoJuego1.png";
		}

		ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource(rutaFondo));
		Image imagenEscalada = iconoImagen.getImage().getScaledInstance(
			ConstantesVistas.PANEL_ANCHO, 
			ConstantesVistas.LONGITUD_JUEGO, 
			Image.SCALE_SMOOTH
		);
		ImageIcon iconoImagenEscalado = new ImageIcon(imagenEscalada);
		imagenFondoPanelJuego.setIcon(iconoImagenEscalado);
		
		
		panelJuego.revalidate();
		panelJuego.repaint();
	}

	protected void agregarPanelJuegoConFondoYScroll() {
		imagenFondoPanelJuego = new JLabel();
		String rutaFondo = (estiloJuego == 2) ? 
			"/Imagenes/Pantallas/fondoJuego2.png" : 
			"/Imagenes/Pantallas/fondoJuego1.png";
			
		ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource(rutaFondo));
		Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.LONGITUD_JUEGO, Image.SCALE_SMOOTH);
		ImageIcon iconoImagenEscalado = new ImageIcon(imagenEscalada);
		imagenFondoPanelJuego.setIcon(iconoImagenEscalado);
		imagenFondoPanelJuego.setLayout(null);
		imagenFondoPanelJuego.setBounds(0, 0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.LONGITUD_JUEGO);

		panelJuego = new JPanel(null);
		panelJuego.setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.LONGITUD_JUEGO));
		panelJuego.add(imagenFondoPanelJuego);

		panelScrollJuego = new JScrollPane(panelJuego);
		panelScrollJuego.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		panelScrollJuego.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
		panelScrollJuego.setWheelScrollingEnabled(false);
		panelScrollJuego.setBounds(0, 0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_JUEGO_ALTO);

		add(panelScrollJuego, BorderLayout.CENTER);
	}

	protected void agregarPanelInformacion() {
		panelInformacion = new JPanel();
		panelInformacion.setLayout(null);
		panelInformacion.setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_INFORMACION_ALTO));
		agregarImagenFondoPanelInformacion();
		agregarLabelsEditablesInformacion();
		add(panelInformacion, BorderLayout.NORTH);
	}
	
	protected void agregarImagenFondoPanelInformacion() {
		imagenFondoPanelInformacion = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/Imagenes/Pantallas/pantallaInformacion.png"));
		Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_INFORMACION_ALTO, Image.SCALE_SMOOTH);
		Icon iconoImagenEscalado = new ImageIcon(imagenEscalada);
		imagenFondoPanelInformacion.setIcon(iconoImagenEscalado);
		imagenFondoPanelInformacion.setBounds(0,0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_INFORMACION_ALTO);
		panelInformacion.add(imagenFondoPanelInformacion);
	}
	
	protected void agregarLabelsEditablesInformacion() {

    	labelNivel = new JLabel("00001");
		labelNivel.setBounds(110, 15, 80, 30);
		labelNivel.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 20));
		labelNivel.setForeground(java.awt.Color.WHITE);
		imagenFondoPanelInformacion.add(labelNivel);

		labelPuntaje = new JLabel("00000");
		labelPuntaje.setBounds(330, 15, 100, 30);
		labelPuntaje.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 20));
		labelPuntaje.setForeground(java.awt.Color.WHITE);
		imagenFondoPanelInformacion.add(labelPuntaje);

		labelVidas = new JLabel("3");
		labelVidas.setBounds(520, 15, 60, 30);
		labelVidas.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 20));
		labelVidas.setForeground(java.awt.Color.WHITE);
		imagenFondoPanelInformacion.add(labelVidas);
		
		labelTiempo = new JLabel("300");
		labelTiempo.setBounds(725, 15, 80, 30);
		labelTiempo.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 20));
		labelTiempo.setForeground(java.awt.Color.WHITE);
		imagenFondoPanelInformacion.add(labelTiempo);

	}
	
	protected void decorarLabelsInformacion() {
		
	}

	public void actualizarTiempo(int tiempoRestante) {
    labelTiempo.setText(String.valueOf(tiempoRestante)); // muestra "300", "299", etc.
}
}
