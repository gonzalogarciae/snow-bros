package Grafica;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class PanelPantallaGanaste extends PanelVista{
    private static final long serialVersionUID = 1L;
	protected JLabel imagenFondo;
	protected JButton botonVolver;
	protected JButton botonVerPuntaje;
	protected JLabel labelPuntajeTexto;
	protected JLabel labelPuntaje;
	protected int puntajeJugador;

	public PanelPantallaGanaste(ControladorVistas controladorVistas) {
        super(controladorVistas);
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregarImagenFondo();
		agregarBotonVolver();
		agregarBotonVerPuntaje();
	}

	private void agregarImagenFondo() {
		imagenFondo = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/Imagenes/Pantallas/pantalla_ganaste.png"));
		Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO, Image.SCALE_SMOOTH);
		ImageIcon iconoImagenEscalado = new ImageIcon(imagenEscalada);
		imagenFondo.setIcon(iconoImagenEscalado);
		imagenFondo.setBounds(0, 0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		add(imagenFondo);
	}

	private void agregarBotonVolver() {
		botonVolver = new JButton();
		decorarBotonVolver();
		agregarOyenteBotonVolver();
		add(botonVolver);
	}

	private void agregarBotonVerPuntaje() {
		botonVerPuntaje = new JButton();
		decorarBotonVerPuntaje();
		agregarOyenteBotonVerPuntaje();
		add(botonVerPuntaje);
	}

	private void decorarBotonVerPuntaje() {
		transparentarBoton(botonVerPuntaje);
		botonVerPuntaje.setBounds(440, 555, 200, 60);
	}

	private void agregarOyenteBotonVerPuntaje() {
		botonVerPuntaje.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVistas.accionarPantallaPuntajes();
			}
		});
	}

	private void decorarBotonVolver() {
		transparentarBoton(botonVolver);
		botonVolver.setBounds(100, 555, 200, 60);
	}

	private void agregarOyenteBotonVolver() {
		botonVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVistas.accionarPantallaPrincipal();
			}
		});
	}

	private void transparentarBoton(JButton boton) {
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
	}
}

