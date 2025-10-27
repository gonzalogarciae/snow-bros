package Grafica;

import Logica.EntidadJugador;

public class ObserverJugador extends ObserverGrafico{
   private static final long serialVersionUID=7017967195998406908L;
   private PanelPantallaJuego panelPantallaJuego;
   private EntidadJugador jugadorObservado;
 
   public ObserverJugador(PanelPantallaJuego panelPantallaJuego, EntidadJugador jugadorObservado){
      super(jugadorObservado);
      this.panelPantallaJuego = panelPantallaJuego;
      this.jugadorObservado=jugadorObservado;
  }

   public void actualizar() {
		super.actualizar();
		if (panelPantallaJuego != null){
			panelPantallaJuego.actualizarScrollHaciaJugador(jugadorObservado);
         panelPantallaJuego.actualizarInfoJugador(jugadorObservado);
		}
	} 
}
