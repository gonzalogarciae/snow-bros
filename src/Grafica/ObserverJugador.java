package Grafica;

import Logica.EntidadJugador;

public class ObserverJugador extends ObserverGrafico{
   private static final long serialVersionUID=7017967195998406908L;
   private PanelPantallaJuego panelPanallaJuego;
   private EntidadJugador jugadorObservado;
 
   public ObserverJugador(PanelPantallaJuego panelPnatallaJuego, EntidadJugador jugadorObvservado){
      super(jugadorObvservado);
      this.panelPanallaJuego = panelPnatallaJuego;
      this.jugadorObservado=jugadorObvservado;
  }

   public void actualizar() {
		super.actualizar();
		if (panelPanallaJuego != null){
			//panelPantallaJuego.actualizar_scroll_hacia_jugador(jugadorObservado);
		}
	} 
}
