package Logica;

import Fabricas.FabricaEntidades;
import Fabricas.SpritesOriginales;
import Grafica.ControladorGrafica;
import Grafica.Observer;
import Hilos.HiloJugador;
import Parser.GeneradorNivel;
import Plataforma.Plataforma;
import Sonido.GestorSonidos;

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
      controladorGrafica.mostrarPantallaInicial();
     
   } 


   // Operaciones para ControladorGrafica

   public void iniciar(){
      nivelActual = generadorNivel.generarNivel(0,fabricaEntidades);
      registrarObservers();
     GestorSonidos.getInstancia().loop("nivel");
      controladorGrafica.mostrarPantallaJuego();
      hiloJugador = new HiloJugador(this);
      hiloJugador.start();
      
      
   }

   public void cambiarModoJuego(int modo) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'cambiarModoJuego'");
   }

   public void cambiarDireccionJugador(int direccion) {
      System.out.println("[DEBUG] Cambiando dirección del jugador a: " + direccion + "°");
      nivelActual.getJugador().setDireccion(direccion);
   }

   public void lanzarBolaDeNieve() {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'lanzarBolaDeNieve'");
   }

   public void moverJugador(){
      if (nivelActual != null && nivelActual.getJugador() != null) {
        nivelActual.getJugador().mover();
       
      }
   }
  //
 /* *public void moverJugador() {
    if (nivelActual == null || nivelActual.getJugador() == null) return;
   //
    Jugador jugador = nivelActual.getJugador();
   jugador.mover(); // Aplica movimiento + gravedad

    // Detectar colisiones con plataformas
     for (Plataforma p : nivelActual.getPlataformas()) {
        p.visit(jugador);
    }
   
   }*/
   public void saltarJugador() {
      nivelActual.getJugador().saltar();
   }

   protected void registrarObservers() {
      registrarObserverJugador(nivelActual.getJugador());
      //registrarObserverSilueta(nivelActual.getSilueta());
      registrarObserversParaEntidades(nivelActual.getEnemigos());
		//registrarObserversParaEntidades(nivelActual.getObstaculos());
		registrarObserversParaEntidades(nivelActual.getPlataformas());
		//registrarObserversParaEntidades(nivelActual.getPowerUps());
	}
   
   protected void registrarObserverJugador(Jugador jugador) {
		Observer observerJugador = controladorGrafica.registrarJugador(jugador);
		jugador.registrarObserver(observerJugador);
	}
	
   protected void registrarObserverSilueta(Silueta siluetaRuta) {
      if (siluetaRuta == null) {
        System.err.println("[ERROR] Se intentó registrar una Silueta null!");
        Thread.dumpStack();
        return; // skip registration entirely
      }

      Observer observer = controladorGrafica.registrarSilueta(siluetaRuta);

      if (observer != null) {
        siluetaRuta.registrarObserver(observer);
      } else {
            System.out.println("[INFO] No se creó ObserverGrafico para: " 
            + siluetaRuta.getClass().getSimpleName() 
            + " en (" + siluetaRuta.getPosicionX() + ", " + siluetaRuta.getPosicionY() + ")");
         }
   }  
	
	protected void registrarObserversParaEntidades(List<? extends Entidad> entidades) {
		for(Entidad entidad : entidades) {
			Observer observer = controladorGrafica.registrarEntidad(entidad);
			entidad.registrarObserver(observer);
		}
	}

   public boolean verificarColision() {
      por cada eentidad si interseta
         for(Entidad ent : nivelActual.getPlataformas())
            if(jugador.getBounds().intersecta(ent.getBounds()))
//for (Obstacle obs : obstacles) {
         //if (jugador.getBounds().intersects(obs.getBounds())) {
            //return true;  // Collision detected
         //}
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
