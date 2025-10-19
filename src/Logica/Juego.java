package Logica;
import Grafica.ControladorGrafica;
import Grafica.Observer;
import Parser.GeneradorNivel;

import java.util.List;

import Fabricas.FabricaEntidades;
import Fabricas.SpritesOriginales;
import Parser.GeneradorNivel;

public class Juego implements ControladorJuego{
   
   protected Nivel nivel;
   protected boolean reinicialNivel;
   protected int puntajes;
   protected ControladorGrafica controladorGrafica;
   protected FabricaEntidades fabricaEntidades;
   //protected HiloJugador hiloJugador;
   protected GeneradorNivel parser;
   protected int vidas=3;

   public Juego(ControladorGrafica controladorGrafica){
      this.controladorGrafica= controladorGrafica;
      fabricaEntidades= new FabricaEntidades( new SpritesOriginales());
      //generadorRutas
      //parser=new 
   }
  
   public void configurar(){
      controladorGrafica.mostrarPantallaInicial();
   } 

   public void iniciar(){
      nivel= parser.generarNivel(1,fabricaEntidades);
      registrarObservers();
      controladorGrafica.mostrarPantallaInicial();
      //hilos
   }

   public void reiniciarNivel(){
      //
   }

   public void suerarNivel(){
      //
   }

   public int getPuntaje(){
      return puntajes;
   }

   public int getVidas(){
      return vidas;
   }

   /*public int actualizarVidas(){

   }
   /*public void modo(int modo) {}
   public int actualizarPuntos(){
   }
   public boolean gameOver(){
   }
   */

   public void cambiarDireccionJugador(int direccion){
      nivel.getJugador().setDireccion(direccion);
   }
  
   public void moverJugador(){
      nivel.getJugador().mover();
   }

   protected void registrarObservers() {
		registrarObserverJugador(nivel.getJugador());
		registrarObserverSilueta(nivel.getSilueta());
		registrarObserversParaEntidades(nivel.getEnemigos());
		registrarObserversParaEntidades(nivel.getObstaculos());
		registrarObserversParaEntidades(nivel.getPlataformas());
		registrarObserversParaEntidades(nivel.getPowerUps());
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

   @Override
   public void cambiarModoJuego(int modo) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'cambiarModoJuego'");
   }

   @Override
   public void lanzarBolaDeNieve() {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'lanzarBolaDeNieve'");
   }
    	
}