package Grafica;

import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

import Logica.Top5Usuarios;
import Logica.Usuario;

public class PanelPantallaPuntaje extends PanelVista{
    protected PanelPantallaPuntaje panelPuntaje;
    protected JButton botonVolver;
    protected JLabel imagenFondo;
    protected JLabel Usuario1, Usuario2, Usuario3, Usuario4, Usuario5;
    protected Top5Usuarios puntajes;

    public PanelPantallaPuntaje(ControladorVistas controladorVistas){
        super(controladorVistas);
        puntajes = new Top5Usuarios();
	    setLayout(null);
        agregarImagenFondo();
        agregarBotonVolver();
        agregarLabelsDatosUsuarios();
    }

    public void agregarImagenFondo(){
        imagenFondo = new JLabel();
        ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/Imagenes/Pantallas/pantalla_puntajes.png"));
        Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO, Image.SCALE_SMOOTH);
        ImageIcon iconoImagenEscalado = new ImageIcon(imagenEscalada);
        imagenFondo.setIcon(iconoImagenEscalado);
        imagenFondo.setBounds(0, 0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
        add(imagenFondo);
    }

    
    public void actualizar(){
        actualizarLabelsUsuarios();
        
        this.revalidate();
        this.repaint();
        System.out.println("=== DEBUG: Actualizando pantalla de puntajes ===");
        ArrayList<Usuario> top5 = puntajes.mostrarTop5();
        for (int i = 0; i < top5.size(); i++) {
            System.out.println("Puesto " + (i+1) + ": " + top5.get(i).getUsuario() + " - " + top5.get(i).getPuntaje());
        }
    }

    private void actualizarLabelsUsuarios() {
        Usuario1.setText(obtenerTextoUsuario(1));
        Usuario2.setText(obtenerTextoUsuario(2));
        Usuario3.setText(obtenerTextoUsuario(3));
        Usuario4.setText(obtenerTextoUsuario(4));
        Usuario5.setText(obtenerTextoUsuario(5));
        
        Usuario1.repaint();
        Usuario2.repaint();
        Usuario3.repaint();
        Usuario4.repaint();
        Usuario5.repaint();
    }

    private String obtenerTextoUsuario(int puesto) {
        ArrayList<Usuario> top5 = puntajes.mostrarTop5();
        int indice = puesto - 1; 
        
        if (indice < top5.size()) {
            Usuario usuario = top5.get(indice);
            return usuario.getUsuario() + " : " + usuario.getPuntaje();
        } else {
            return "---";
        }
    }

    private void agregarLabelsDatosUsuarios() {
        Usuario1 = new JLabel();
        Usuario2 = new JLabel();
        Usuario3 = new JLabel();
        Usuario4 = new JLabel();
        Usuario5 = new JLabel();
        
        Usuario1.setText(obtenerTextoUsuario(1));
        Usuario2.setText(obtenerTextoUsuario(2));
        Usuario3.setText(obtenerTextoUsuario(3));
        Usuario4.setText(obtenerTextoUsuario(4));
        Usuario5.setText(obtenerTextoUsuario(5));
        
        decorarLabelsUsuarios();
        imagenFondo.setLayout(null);
        imagenFondo.add(Usuario1);
        imagenFondo.add(Usuario2);   
        imagenFondo.add(Usuario3);
        imagenFondo.add(Usuario4);
        imagenFondo.add(Usuario5);
    }

    private void decorarLabelsUsuarios() {
        Usuario1.setBounds(180, 135, 400, 50);   
        Usuario2.setBounds(180, 220, 400, 50);   
        Usuario3.setBounds(180, 305, 400, 50);   
        Usuario4.setBounds(180, 390, 400, 50);   
        Usuario5.setBounds(180, 475, 400, 50);  
        java.awt.Color colorDorado = new java.awt.Color(255, 165, 0); 
        Usuario1.setForeground(colorDorado);
        Usuario2.setForeground(colorDorado);
        Usuario3.setForeground(colorDorado);
        Usuario4.setForeground(colorDorado);
        Usuario5.setForeground(colorDorado);
        Font fuenteGrande = new Font("Arial", Font.BOLD, 28);
        Usuario1.setFont(fuenteGrande);
        Usuario2.setFont(fuenteGrande);
        Usuario3.setFont(fuenteGrande);
        Usuario4.setFont(fuenteGrande);
        Usuario5.setFont(fuenteGrande);
    }


    private void agregarBotonVolver() {
        botonVolver = new JButton();
        decorarBotonVolver();
        agregarOyenteBotonVolver();
        add(botonVolver);
    }

    private void decorarBotonVolver() {
        transparentarBoton(botonVolver);
        botonVolver.setBounds(290, 540, 220, 80);
    }

    private void transparentarBoton(JButton boton) {  
        boton.setContentAreaFilled(false);
		boton.setBorderPainted(false); 
    }
    
    private void agregarOyenteBotonVolver() {
        botonVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                controladorVistas.accionarPantallaPrincipal();
            }
        });	
    }

    public Top5Usuarios getPuntajes() {
        return this.puntajes;
    }
}