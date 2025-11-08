package Grafica;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

import Sonido.GestorSonidos;

public class PanelPantallaPrincipal extends PanelVista {
	
	private static final long serialVersionUID = -3884090044789061650L;
	private JLabel imagenFondo;
	private JButton botonOriginal;
	private JButton botonAlternativo;
	private JButton botonPuntajes;

	public PanelPantallaPrincipal(ControladorVistas controladorVistas) {
		super(controladorVistas);
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregarImagenFondo();
		agregarBotonModoOriginal();
		agregarBotonModoAlternativo();
		agregarBotonPuntajes();

	}
	
	protected void agregarImagenFondo() {
		imagenFondo = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/Imagenes/Pantallas/pantalla_inicial.png"));
		Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO, Image.SCALE_SMOOTH);
		Icon iconoImagenEscalado = new ImageIcon(imagenEscalada);
		imagenFondo.setIcon(iconoImagenEscalado);
		imagenFondo.setBounds(0,0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		add(imagenFondo);
	}
	
	protected void agregarBotonModoOriginal() {
		botonOriginal = new JButton();
		decorarBotonModoOriginal();
		registrarOyenteBotonModoOriginal();
		add(botonOriginal);
	}
	
	protected void agregarBotonModoAlternativo() {
		botonAlternativo = new JButton();
		decorarBotonModoAlternativo();
		registrarOyenteBotonModoAlternativo();
		add(botonAlternativo);
	}
	
	private void agregarBotonPuntajes() {
        botonPuntajes = new JButton();
        decorarBotonPuntajes();
        registrarOyenteBotonPuntajes();
        add(botonPuntajes);
    }

	protected void decorarBotonModoOriginal() {
		transparentarBoton(botonOriginal);
		botonOriginal.setBounds(230, 240, 340, 90);
	}
	
	protected void decorarBotonModoAlternativo() {
		 transparentarBoton(botonAlternativo);
         botonAlternativo.setBounds(195, 380, 420, 95);

	}

	 private void decorarBotonPuntajes() {
        transparentarBoton(botonPuntajes);
        botonPuntajes.setBounds(230, 520, 350, 105);
    }

	
	protected void registrarOyenteBotonModoOriginal() {
		botonOriginal.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVistas.setEstiloDeJuego(1);
                controladorVistas.accionarPantallaModoJuego();
				GestorSonidos.getInstancia().reproducir("Boton");

			}
		});
	}

	private void registrarOyenteBotonPuntajes() {
        botonPuntajes.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                controladorVistas.accionarPantallaPuntajes();
				 GestorSonidos.getInstancia().reproducir("Boton");
            }
        });
    }

	protected void registrarOyenteBotonModoAlternativo() {
		botonAlternativo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVistas.setEstiloDeJuego(2);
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