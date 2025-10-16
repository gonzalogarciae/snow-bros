package Grafica;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

public class PanelPantallaPrincipal extends PanelVista {
	
	private static final long serialVersionUID = -3884090044789061650L;
	private JLabel imagenFondo;
	private JButton botonIniciar;
	private JButton botonPuntajes;

	public PanelPantallaPrincipal(ControladorVistas controladorVistas) {
		super(controladorVistas);
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregarImagenFondo();
		agregarBotonIniciar();
		agregarBotonPuntaje();
	}
	
	protected void agregarImagenFondo() {

	}
	
	protected void agregarBotonIniciar() {
		
	}
	
	protected void agregarBotonPuntaje() {
		
	}
	
	protected void decorarBotonIniciar() {
		
	}
	
	protected void decorarBotonPuntajes() {
		
	}
	
	protected void registrarOyenteBotonIniciar() {
		
	}
	
	protected void registrarOyenteBotonPuntajes() {
		
	}
	
	protected void transparentarBoton(JButton boton) {
		
	}
	
}