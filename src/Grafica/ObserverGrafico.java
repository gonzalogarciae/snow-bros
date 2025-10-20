package Grafica;

import Logica.EntidadLogica;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
public class ObserverGrafico extends JLabel implements Observer{
	
	private static final long serialVersionUID = 1L;
	protected EntidadLogica entidadObservada;
	
	public ObserverGrafico(EntidadLogica entidadObservada) {
		super();
		this.entidadObservada = entidadObservada;
		actualizar();
	}
	
public void actualizar() {
    if (entidadObservada == null) {
        System.err.println("[WARN] entidadObservada is null in ObserverGrafico. Stacktrace follows:");
        Thread.dumpStack(); // prints where this update is called from
        return;
    }

    actualizarImagen();
    actualizarPosicionTamano();
}
	
protected void actualizarImagen() {
    if (entidadObservada == null) {
        System.err.println("[WARN] entidadObservada is null in ObserverGrafico");
        return; // skip updating image
    }

    String rutaImagen = entidadObservada.getSprites().getRutaImagenActual();
    if (rutaImagen == null) {
        System.err.println("[ERROR] Ruta de imagen es null para " + entidadObservada.getClass().getSimpleName());
        return;
    }

    java.net.URL resource = getClass().getClassLoader().getResource(rutaImagen);
    if (resource == null) {
        System.err.println("[ERROR] No se encontró recurso: " + rutaImagen +
                           " para " + entidadObservada.getClass().getSimpleName());
        return; // skip updating icon
    }

    // ✅ Debug log before setting the icon
    /*System.out.println("[DEBUG] Cargando imagen: " + rutaImagen +
                       " | Recurso URL: " + resource +
                       " | Entidad: " + entidadObservada.getClass().getSimpleName()); */

    ImageIcon icono = new ImageIcon(resource);
    setIcon(icono);
}
	
	protected void actualizarPosicionTamano() {
		int x = AdaptadorPosicionPixel.transformarX(entidadObservada.getPosicionX());
		int y = AdaptadorPosicionPixel.transformarY(entidadObservada.getPosicionY());
		int ancho = this.getIcon().getIconWidth();
		int alto = this.getIcon().getIconHeight();
		setBounds(x, y, ancho, alto);
	}
}
