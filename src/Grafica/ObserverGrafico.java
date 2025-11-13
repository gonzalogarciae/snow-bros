package Grafica;

import java.awt.Container;
import Logica.EntidadLogica;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class ObserverGrafico extends JLabel implements Observer {

    private static final long serialVersionUID = 1L;
    protected EntidadLogica entidadObservada;

    public ObserverGrafico(EntidadLogica entidadObservada) {
        super();
        this.entidadObservada = entidadObservada;
        actualizar();
    }

    public void actualizar() {
        if (entidadObservada == null) {
            Thread.dumpStack();
            return;
        }
        actualizarImagen();
        actualizarPosicionTamano();
    }

    protected void actualizarImagen() {
        if (entidadObservada == null)
            return;

        if (!entidadObservada.debeDibujarse()) {
            setIcon(null); 
            return;
        }

        String rutaImagen = entidadObservada.getSprites().getRutaImagenActual();
        if (rutaImagen == null)
            return;

        java.net.URL resource = getClass().getClassLoader().getResource(rutaImagen);
        if (resource == null)
            return;

        ImageIcon icono = new ImageIcon(resource);
        setIcon(icono);
    }

    protected void actualizarPosicionTamano() {
        if (getIcon() == null || entidadObservada == null)
            return;

        int x = AdaptadorPosicionPixel.transformarX(entidadObservada.getPosicionX());
        int y = AdaptadorPosicionPixel.transformarY(entidadObservada.getPosicionY());
        int ancho = getIcon().getIconWidth();
        int alto = getIcon().getIconHeight();

        setBounds(x, y, ancho, alto);

    }

    public void eliminarComponenteVisual() {
        Container padre = getParent();
        if (padre != null) {
            padre.remove(this);
            padre.revalidate();
            padre.repaint();
        }
        setIcon(null);
        entidadObservada = null;
    }
}
