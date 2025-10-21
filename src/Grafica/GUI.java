package Grafica;

import javax.swing.JFrame;

import Logica.ControladorJuego;
import Logica.EntidadJugador;
import Logica.EntidadLogica;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;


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
    ventana.addKeyListener(new KeyAdapter() {

        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_A:
                    System.out.println("Moviendo izquierda");
                    controladorJuego.cambiarDireccionJugador(ConstantesTeclado.IZQUIERDA);
                    break;
                case KeyEvent.VK_D:
                    System.out.println("Moviendo derecha");
                    controladorJuego.cambiarDireccionJugador(ConstantesTeclado.DERECHA);
                    break;
                case KeyEvent.VK_W:
                    //controladorJuego.cambiarDireccionJugador(ConstantesTeclado.ARRIBA);
					
					controladorJuego.saltarJugador();
                    break;
                case KeyEvent.VK_SPACE:
                    controladorJuego.lanzarBolaDeNieve();
                    break;
            }
        }

        @Override
        public void keyReleased(KeyEvent e) {
            // When A or D is released, go back to neutral
            if (e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_D) {
                controladorJuego.cambiarDireccionJugador(ConstantesTeclado.NEUTRAL); // define NEUTRAL = 90
            }
        }
  //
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
