package Grafica;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

import Sonido.GestorSonidos;

import java.awt.Dimension;

public class PanelPantallaCargarPartida extends PanelVista {
	
	private static final long serialVersionUID = -3884090044789061650L;
	private JLabel imagenFondo;
	private JButton botonJugar;
	private JButton botonVolver;

	public PanelPantallaCargarPartida(ControladorVistas controladorVistas) {
		super(controladorVistas);
		setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));
		setLayout(null);
		agregarImagenFondo();
		agregarBotonJugar();
		agregarBotonVolver();
	}
	
	protected void agregarImagenFondo() {
		imagenFondo = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/Imagenes/Pantallas/pantalla_cargar_partida.png"));
		Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO, Image.SCALE_SMOOTH);
		Icon iconoImagenEscalado = new ImageIcon(imagenEscalada);
		imagenFondo.setIcon(iconoImagenEscalado);
		imagenFondo.setBounds(0,0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		add(imagenFondo);
	
	}
	
	protected void agregarBotonJugar() {
		botonJugar = new JButton();
		decorarBotonJugar();
		registrarOyenteBotonJugar();
		add(botonJugar);
	}
	
	protected void agregarBotonVolver() {
		botonVolver = new JButton();
		decorarBotonVolver();
		registrarOyenteBotonVolver();
		add(botonVolver);
	}
	
	protected void decorarBotonJugar() {
		transparentarBoton(botonJugar);
		botonJugar.setBounds(260, 350, 280, 110);
	}
	
	protected void decorarBotonVolver() {
		transparentarBoton(botonVolver);
		botonVolver.setBounds(260, 560, 280, 90);
	}
	
	protected void registrarOyenteBotonJugar() {
		botonJugar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVistas.accionarInicioJuego();
				GestorSonidos.getInstancia().reproducir("Boton");
			}
		});
	}
	
	protected void registrarOyenteBotonVolver() {
		botonVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVistas.accionarPantallaModoJuego();
				GestorSonidos.getInstancia().reproducir("Boton");
			}
		});
	}
	
	protected void transparentarBoton(JButton boton) {
		boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
	}
	
}
