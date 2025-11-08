package Grafica;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import Sonido.GestorSonidos;


public class PanelPantallaModo extends PanelVista{
    protected PanelPantallaModo panelmodo;
    protected JButton botonModoClasica;
    protected JButton botonModoContrareloj;
    protected JButton botonModoSupervivencia;
    protected JButton botonVolver;
    protected int modoDeJuego;
    protected JLabel imagenFondo;

    public PanelPantallaModo(ControladorVistas controladorVistas){
        super(controladorVistas);
	    setLayout(null);
        agregarImagenFondo();
        agregarBotonVolver();
        agregarBotonModoClasica();
        agregarBotonModoContrareloj();
        agregarBotonModoSupervivencia();

    }

    public void agregarImagenFondo(){
        imagenFondo = new JLabel();
        ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/Imagenes/Pantallas/pantalla_modo.png"));
        Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO, Image.SCALE_SMOOTH);
        ImageIcon iconoImagenEscalado = new ImageIcon(imagenEscalada);
        imagenFondo.setIcon(iconoImagenEscalado);
        imagenFondo.setBounds(0, 0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
        add(imagenFondo);
    }

    protected void agregarBotonVolver(){
        botonVolver = new JButton();
        decorarBotonVolver();
        agregarOyenteBotonVolver();
        add(botonVolver);
        GestorSonidos.getInstancia().reproducir("Boton");
    }

    protected void agregarBotonModoClasica(){
        botonModoClasica = new JButton();
        decorarBotonModoClasica();
        agregarOyenteBotonModoClasica();
        add(botonModoClasica);
        GestorSonidos.getInstancia().reproducir("Boton");
    }

    protected void agregarBotonModoContrareloj(){
        botonModoContrareloj = new JButton();
        decorarBotonModoContrareloj();
        agregarOyenteBotonModoContrareloj();
        add(botonModoContrareloj);
        GestorSonidos.getInstancia().reproducir("Boton");
    }

    protected void agregarBotonModoSupervivencia(){
        botonModoSupervivencia = new JButton();
        decorarBotonModoSupervivencia();
        agregarOyenteBotonModoSupervivencia();
        add(botonModoSupervivencia);
       
    }

    protected void decorarBotonVolver(){
        transparentarBoton(botonVolver);
        botonVolver.setBounds(270, 570, 260, 90);
    }

    protected void decorarBotonModoClasica(){
        transparentarBoton(botonModoClasica);
        botonModoClasica.setBounds(225, 40, 350, 100);
    }

    protected void decorarBotonModoContrareloj(){
        transparentarBoton(botonModoContrareloj);
        botonModoContrareloj.setBounds(160, 220, 480, 100);
    }

    protected void decorarBotonModoSupervivencia(){
        transparentarBoton(botonModoSupervivencia);
        botonModoSupervivencia.setBounds(135, 410, 530, 100);
    }

    protected void agregarOyenteBotonVolver(){
         botonVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVistas.accionarPantallaPrincipal();
			}
            
		});
    }

    protected void agregarOyenteBotonModoClasica() {
        botonModoClasica.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                modoDeJuego = 1;
				controladorVistas.setModoJuego(modoDeJuego);
				controladorVistas.accionarPantallaRegistrarUsuario();;
                GestorSonidos.getInstancia().reproducir("Boton");
			}
            
        });
    }

    protected void agregarOyenteBotonModoContrareloj() {
        botonModoContrareloj.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                modoDeJuego = 2;
				controladorVistas.setModoJuego(modoDeJuego);
				controladorVistas.accionarPantallaRegistrarUsuario();;
                GestorSonidos.getInstancia().reproducir("Boton");
			}
            
		});
    }

    protected void agregarOyenteBotonModoSupervivencia() {
        botonModoSupervivencia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                modoDeJuego = 3;
				controladorVistas.setModoJuego(modoDeJuego);
				controladorVistas.accionarPantallaRegistrarUsuario();;
                GestorSonidos.getInstancia().reproducir("Boton");
			}
            
		});
    }

    protected void transparentarBoton(JButton boton) {
        boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
	}

}
