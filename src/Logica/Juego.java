package Logica;
import Fabricas.FabricaEntidades;
import Fabricas.SpritesOriginales;
import Grafica.ControladorGrafica;
import Grafica.Observer;
import Hilos.HiloJugador;
import Parser.GeneradorNivel;
import java.util.List;

public class Juego implements ControladorJuego{
   
   protected Nivel nivelActual;
   protected boolean reinicialNivel;
   protected ControladorGrafica controladorGrafica;
   protected FabricaEntidades fabricaEntidades;
   protected HiloJugador hiloJugador;
   protected GeneradorNivel generadorNivel;

   public Juego(ControladorGrafica controladorGrafica){
      this.controladorGrafica = controladorGrafica;
      fabricaEntidades= new FabricaEntidades( new SpritesOriginales());
      generadorNivel = new GeneradorNivel();
   }
  
   // Operaciones para Launcher

   public void configurar(){
      controladorGrafica.mostrarPantallaJuego();
      iniciar(); // cuando tengamos la pantalla principal este metodo se borra 
   } 

   // Operaciones para ControladorGrafica

   public void iniciar(){
      nivelActual = generadorNivel.generarNivel(1,fabricaEntidades);
      registrarObservers();
      controladorGrafica.mostrarPantallaJuego();
      hiloJugador = new HiloJugador(this);
   }

   public void cambiarModoJuego(int modo) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'cambiarModoJuego'");
   }

   public void cambiarDireccionJugador(int direccion){
      nivelActual.getJugador().setDireccion(direccion);
   }

   public void lanzarBolaDeNieve() {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'lanzarBolaDeNieve'");
   }

   public void moverJugador(){
      nivelActual.getJugador().mover();
   }

   protected void registrarObservers() {
		registrarObserverJugador(nivelActual.getJugador());
		registrarObserverSilueta(nivelActual.getSilueta());
		registrarObserversParaEntidades(nivelActual.getEnemigos());
		registrarObserversParaEntidades(nivelActual.getObstaculos());
		registrarObserversParaEntidades(nivelActual.getPlataformas());
		registrarObserversParaEntidades(nivelActual.getPowerUps());
	}
   
   protected void registrarObserverJugador(Jugador jugador) {
		Observer observerJugador = controladorGrafica.registrarJugador(jugador);
		jugador.registrarObserver(observerJugador);
	}
	
	protected void registrarObserverSilueta(Silueta siluetaRuta) {
		Observer observer = controladorGrafica.registrarSilueta(siluetaRuta);
		siluetaRuta.registrarObserver(observer);
	}
	
	protected void registrarObserversParaEntidades(List<? extends Entidad> entidades) {
		for(Entidad entidad : entidades) {
			Observer observer = controladorGrafica.registrarEntidad(entidad);
			entidad.registrarObserver(observer);
		}
	}

   public void reiniciarNivel(){
      //
   }

   public void superarNivel(){
      //
   }

   //public boolean gameOver(){
   //}
    	
}