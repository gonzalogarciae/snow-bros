package Grafica;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import Sonido.GestorSonidos;

public class PanelPantallaRegistrarUsuario extends PanelVista {

    protected static final long serialVersionUID = -3884090044789061650L;
    protected JLabel imagenFondo;
    protected JTextField campoNombre;
    protected JButton botonConfirmarNombre;
    protected JButton botonVolver;

    public PanelPantallaRegistrarUsuario(ControladorVistas controladorVistas) {
        super(controladorVistas);
        setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
        setLayout(null);
        agregarCampoNombre();
        agregarBotonConfirmar();
        agregarBotonVolver();
        agregarImagenFondo();
    }

    protected void agregarImagenFondo(){
        imagenFondo = new JLabel();
		ImageIcon icono_imagen = new ImageIcon(this.getClass().getResource("/Imagenes/Pantallas/pantalla_usuario.png"));
		Image imagenEscalada = icono_imagen.getImage().getScaledInstance(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO, Image.SCALE_SMOOTH);
		Icon iconoImagenEscalado = new ImageIcon(imagenEscalada);
		imagenFondo.setIcon(iconoImagenEscalado);
		imagenFondo.setBounds(0,0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		add(imagenFondo);
    }

    protected void agregarCampoNombre() {
        campoNombre = new JTextField(20);
        campoNombre.setHorizontalAlignment(SwingConstants.CENTER);
        campoNombre.setBounds(295, 354, 200, 30);
        add(campoNombre);
    }

    protected void agregarBotonConfirmar() {
        botonConfirmarNombre = new JButton("Confirmar");
        botonConfirmarNombre.setBounds(330, 425, 120, 40);
        decorarBotonConfirmar();
        registrarOyenteBotonConfirmar();
        add(botonConfirmarNombre);
    }

    protected void agregarBotonVolver() {
		botonVolver = new JButton();
		decorarBotonVolver();
		registrarOyenteBotonVolver();
		add(botonVolver);
    }

    protected void decorarBotonVolver() {
        transparentarBoton(botonVolver);
        botonVolver.setBounds(270, 540, 260, 90);
    }

    protected void decorarBotonConfirmar() {
        botonConfirmarNombre.setBackground(new Color(255, 255, 255));
    }

    protected void registrarOyenteBotonConfirmar() {
        botonConfirmarNombre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                confirmarNombre();
                GestorSonidos.getInstancia().reproducir("Boton");
			}
		});
    }

    protected void registrarOyenteBotonVolver(){
        botonVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVistas.accionarPantallaModoJuego();;
                GestorSonidos.getInstancia().reproducir("Boton");
			}
		});
    }

    protected void confirmarNombre() {
        String nombreUsuario = campoNombre.getText().trim();

        if (!nombreUsuario.isEmpty() && nombreUsuario.matches(ConstantesValidacion.VALIDACION_USUARIO)) {
            controladorVistas.setNombreUsuario(nombreUsuario);
            controladorVistas.accionarPantallaCargarPartida();
        } else {
            JOptionPane.showMessageDialog(null, "Por favor, ingrese un nombre válido. Solo se permiten letras y espacios.");
        }
    }

    protected void transparentarBoton(JButton boton) {
        boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
	}
}
