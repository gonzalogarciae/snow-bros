package Grafica;

import java.awt.Graphics;
import java.awt.Color;
import java.awt.Container;

import Logica.HitBox;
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
            Thread.dumpStack(); 
            return;
        }
        actualizarImagen();
        actualizarPosicionTamano();
    }
	
    protected void actualizarImagen() {
        if (entidadObservada == null) {
            System.err.println("[WARN] entidadObservada is null in ObserverGrafico");
            return; 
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
            return; 
        }

        ImageIcon icono = new ImageIcon(resource);
        setIcon(icono);
    }
	
	protected void actualizarPosicionTamano() {
		int x = AdaptadorPosicionPixel.transformarX(entidadObservada.getPosicionX());
		int y = AdaptadorPosicionPixel.transformarY(entidadObservada.getPosicionY());
		int ancho = this.getIcon().getIconWidth();
		int alto = this.getIcon().getIconHeight();
        setBounds(entidadObservada.getPosicionX(), 
          entidadObservada.getPosicionY(), 
          ancho, alto);
		setBounds(x, y, ancho, alto);
	}

   void hitboxOverlay(Graphics g)
   {
      // despues el overlay del hitbox si es Q tiene
      if (entidadObservada != null && entidadObservada.getHitBox() != null) {
         HitBox hb = entidadObservada.getHitBox();

         // Hitbox relative to this JLabel
         int relX = hb.getX() - entidadObservada.getPosicionX();
         int relY = hb.getY() - entidadObservada.getPosicionY();
         int width = hb.getAncho();
         int height = hb.getAlto();

         g.setColor(new Color(255, 0, 0, 100));
         g.fillRect(relX, relY, width, height);

         g.setColor(Color.RED); // red border
         g.drawRect(relX, relY, width, height);
         
      }
   }

   @Override
   protected void paintComponent(Graphics g) {
      super.paintComponent(g); 
      hitboxOverlay(g);
    }

    public void eliminarComponenteVisual(){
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

