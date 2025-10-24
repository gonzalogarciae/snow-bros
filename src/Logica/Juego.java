package Logica;

import Fabricas.FabricaEntidades;
import Fabricas.SpritesOriginales;
import Grafica.ControladorGrafica;
import Grafica.Observer;
import Hilos.HiloJugador;
import Obstaculo.Obstaculo;
import Parser.GeneradorNivel;
import Plataforma.Plataforma;
import PowerUp.PowerUp;
import Proyectil.Proyectil;
import Sonido.GestorSonidos;
import Visitor.Visitor;

import java.util.LinkedList;
import java.util.List;

import Enemigo.Enemigo;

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
        detectarColisionDesdeJugador();
       
      }
   }
   
   private void detectarColisionDesdeJugador() {
        Jugador jugador = nivelActual.getJugador();
      
      // Activar estaCayendo si velocidadY es negativa
      if (jugador.velocidadY < 0) {
         jugador.estaCayendo = true;
      }
      
      // Resetear enSuelo antes de chequear colisiones
      boolean hayColisionConPlataforma = false;
      
      for (Obstaculo obstaculo : nivelActual.getObstaculos()){
         if (jugador.getHitBox().colisionaCon(obstaculo.getHitBox())){
            jugador.accept(obstaculo);
         }
      }
      
      for (Plataforma plataforma : nivelActual.getPlataformas()){
         if (jugador.getHitBox().colisionaCon(plataforma.getHitBox())){
            boolean estabaCayendo = jugador.estaCayendo;
            jugador.accept(plataforma);
            // Si estaba cayendo y ya no está, significa que aterrizó
            if (estabaCayendo && !jugador.estaCayendo) {
               hayColisionConPlataforma = true;
               System.out.println("esta colicionando");
            }
         }
      }
      
      // Si no hubo colisión con ninguna plataforma, no está en suelo
      if (!hayColisionConPlataforma && jugador.velocidadY < 0) {
         jugador.enSuelo = false;
      }
      
      for (Enemigo enemigo: nivelActual.getEnemigos()){
         if (jugador.getHitBox().colisionaCon(enemigo.getHitBox())){
            jugador.accept(enemigo);
         }
      }
      for (PowerUp power : nivelActual.getPowerUps()){
         if (jugador.getHitBox().colisionaCon(power.getHitBox())){
            jugador.accept(power);
         }
      }
      for (Proyectil proyectil : nivelActual.getProyectiles()){
         if (jugador.getHitBox().colisionaCon(proyectil.getHitBox())){
            jugador.accept(proyectil);
         }
      }
   }

   // public void moverEnemigos(){
   //    LinkedList<Entidad> enemigosMoviles = creacionListaEnemigosMoviles();
   //    for (Entidad entidad : enemigosMoviles){
   //       entidad.mover();
   //    }
   //    detectarColisionDesdeEnemigo(); 
   // }

   // private LinkedList<Entidad> creacionListaEnemigosMoviles() {
   //    LinkedList<Entidad> enemigosMoviles = new LinkedList<>();
   //    enemigosMoviles.addAll(nivelActual.getEnemigos());
   //    enemigosMoviles.addAll(nivelActual.getProyectiles());
   //    return enemigosMoviles;
   // }


   // private void detectarColisionDesdeEnemigo(){
   //    for (Enemigo jefe : nivelActual.getEnemigos()){
   //       for (Enemigo e : nivelActual.getEnemigos()){
   //          if (enemigo.getHitBox().colisionaCon(e.getHitBox())){
   //             enemigo.accept(e);
   //          }
   //       }
   //          }
   //       }
   //    }
   // }

   //
 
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

   public void reiniciarNivel(){
      //
   }

   public void superarNivel(){
      //
   }

   //public boolean gameOver(){
   //}
    	
}