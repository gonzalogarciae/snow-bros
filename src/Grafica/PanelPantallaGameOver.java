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

public class PanelPantallaGameOver extends PanelVista {

    private static final long serialVersionUID = 1L;
    protected JLabel imagenFondo;
    protected JButton botonVolver;
    protected JButton botonPuntaje;
    protected int puntaje = 0;
    protected JLabel labelPuntajeTexto;
    protected JLabel labelPuntaje;
    protected int puntajeJugador;

    public PanelPantallaGameOver(ControladorVistas controladorVistas) {
        super(controladorVistas);
        setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
        setLayout(null);
        setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));
        setLayout(null);

        if (puntaje <= 0) {
            this.puntajeJugador = 0;
        } else {
            this.puntajeJugador = puntaje;
        }

        agregarImagenFondo();
        agregarBotonPuntaje();
        agregarBotonVolver();
    }

    private void agregarImagenFondo() {
        imagenFondo = new JLabel();
        ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/Imagenes/Pantallas/pantalla_game_over.png"));
        Image imagenEscalada = iconoImagen.getImage().getScaledInstance(
        ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO, Image.SCALE_SMOOTH);

        Icon iconoImagenEscalado = new ImageIcon(imagenEscalada);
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

    private void agregarBotonPuntaje() {
        botonPuntaje = new JButton("Ver Ranking");
        decorarBotonPuntaje();
        agregarOyenteBotonVerPuntajes();
        add(botonPuntaje);
    }

    private void decorarBotonPuntaje() {
        transparentarBoton(botonPuntaje);
        botonPuntaje.setBounds(450, 540, 200, 60);
    }

    private void agregarOyenteBotonVerPuntajes() {
        botonPuntaje.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                controladorVistas.accionarPantallaPuntajes();
                GestorSonidos.getInstancia().reproducir("Boton");
            }
        });
    }

    private void decorarBotonVolver() {
        transparentarBoton(botonVolver);
        botonVolver.setBounds(150, 540, 200, 60);
    }

    private void agregarOyenteBotonVolver() {
        botonVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                controladorVistas.accionarPantallaPrincipal();
                GestorSonidos.getInstancia().reproducir("Boton");
            }
        });
    }

    private void transparentarBoton(JButton boton) {
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
    }
}
