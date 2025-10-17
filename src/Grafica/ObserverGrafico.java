package Grafica;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

import Logica.EntidadLogica;
public class ObserverGrafico extends JLabel implements Observer{
	
	private static final long serialVersionUID = 1L;
	protected EntidadLogica entidadObservada;
	
	public ObserverGrafico(EntidadLogica entidadObservada) {
		super();
		this.entidadObservada = entidadObservada;
		actualizar();
	}
	
	public void actualizar() {
		actualizarImagen();
		actualizarPosicionTamano();
	}
	
	protected void actualizarImagen() {
<<<<<<< HEAD
		String rutaImagen = entidadObservada.getSprites().getRutaImagenActual();
=======
		String rutaImagen = entidadObservada.getSprites().get_ruta_imagen_actual();
>>>>>>> 25d684c2d121d12c0615440e703edfaec334f0fc
		ImageIcon icono = new ImageIcon(getClass().getClassLoader().getResource(rutaImagen));
		setIcon(icono);
	}
	
	protected void actualizarPosicionTamano() {
<<<<<<< HEAD
		int x = AdaptadorPosicionPixel.transformarX(entidadObservada.getPosicionX());
		int y = AdaptadorPosicionPixel.transformarY(entidadObservada.getPosicionY());
=======
		int x = AdaptadorPosicionPixel.transformarX(entidadObservada.getPosX());
		int y = AdaptadorPosicionPixel.transformarY(entidadObservada.getPosY());
>>>>>>> 25d684c2d121d12c0615440e703edfaec334f0fc
		int ancho = this.getIcon().getIconWidth();
		int alto = this.getIcon().getIconHeight();
		setBounds(x, y, ancho, alto);
	}
}
