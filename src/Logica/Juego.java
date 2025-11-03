package Logica;

import Enemigo.CongelableVisitable;
import Enemigo.Enemigo;
import Fabricas.*;
import Grafica.ControladorGrafica;
import Grafica.Observer;
import Hilos.HiloEnemigos;
import Hilos.HiloJugador;
import Obstaculo.Obstaculo;
import Parser.GeneradorNivel;
import Plataforma.Plataforma;
import PowerUp.PowerUp;
import Proyectil.BolaDeFuego;
import Proyectil.BolaDeNieve;
import Proyectil.Proyectil;
import Sonido.GestorSonidos;
import java.util.List;

public class Juego implements ControladorJuego{
   
   protected Nivel nivelActual;
   protected boolean reinicialNivel;
   protected ControladorGrafica controladorGrafica;
   protected FabricaEntidades fabricaEntidades;
   protected HiloJugador hiloJugador;
   protected HiloEnemigos hiloEnemigos;
   protected GeneradorNivel generadorNivel;
   protected Jugador jugador;
   private boolean juegoTerminado = false; 
   private boolean activo = true;
   protected String nombreJugador;
   protected Top5Usuarios ranking;
   protected ModoJuego modoJuegoActual;

   public Juego(ControladorGrafica controladorGrafica){
      this.controladorGrafica = controladorGrafica;
      fabricaEntidades= new FabricaEntidades( new SpritesOriginales());
      generadorNivel = new GeneradorNivel();
      modoJuegoActual = new Clasica(); 
   }

   public void configurar(){
      controladorGrafica.mostrarPantallaInicial();
   } 

   public void iniciar(){
      nivelActual = generadorNivel.generarNivel(0,fabricaEntidades);
      registrarObservers();
      GestorSonidos.getInstancia().loop("nivel");
      controladorGrafica.mostrarPantallaJuego();
      hiloJugador = new HiloJugador(this);
      hiloEnemigos = new HiloEnemigos(this);
      hiloJugador.start();
      hiloEnemigos.start();
   }

   public void perder(){ //esta incompleto 
      controladorGrafica.mostrarPantallaGameOver();
   }

   public void cambiarModoJuego(int modo) {
      FabricaSprites fabricaSprites;
      if (modo == 2) {
         fabricaSprites = new SpritesAlternativos();
      } else {
         fabricaSprites = new SpritesOriginales();
      }
      fabricaEntidades = new FabricaEntidades(fabricaSprites);

   }

    public void cambiarEstiloJuego(int estilo) {
      switch(estilo) {
         case 1:
            modoJuegoActual = new Clasica();
            System.out.println("[JUEGO] Estilo: Clásico");
            break;
         case 2:
            modoJuegoActual = new Contrareloj();
            System.out.println("[JUEGO] Estilo: Contrareloj");
            break;
         case 3:
            modoJuegoActual = new Supervivencia();
            System.out.println("[JUEGO] Estilo: Contrareloj");
            break;
         default:
            modoJuegoActual = new Clasica();
      }
   }

   public void actualizarTiempo() {
      if (nivelActual != null && nivelActual.getJugador() != null) {
         nivelActual.getJugador().decrementarTiempo();
         nivelActual.getJugador().notificarObservers();
      }
   }

   public void cambiarDireccionJugador(int direccion) {
      nivelActual.getJugador().setDireccion(direccion);
   }

   @Override
   public void setDatosJugador(String nombre, Top5Usuarios ranking) {
      this.nombreJugador = nombre;
      this.ranking = ranking;
   }

   public void lanzarBolaDeNieve() {      
      Jugador jugador = nivelActual.getJugador();
      int direccionDisparo = jugador.ultimaDireccionDerecha ? 1 : -1;
      BolaDeNieve bola = fabricaEntidades.getBolaDeNieve(
         jugador.getPosicionX() + (direccionDisparo * 30), 
         jugador.getPosicionY()
      );
      
      bola.setDireccion(direccionDisparo);  
      bola.setNivel(nivelActual);
      bola.setEstado(nivelActual.getJugador().getDanio());           
      nivelActual.getProyectiles().add(bola);      
      Observer observer = controladorGrafica.registrarEntidad(bola);
      bola.registrarObserver(observer);
      detectarColisionDesdeEnemigo();
      GestorSonidos.getInstancia().reproducir("disparo");
   }

   public void lanzarBolaDeFuego(Enemigo enemigo, int direccion) {
      System.out.println("[JUEGO] lanzarBolaDeFuego llamado - Enemigo: " + enemigo.getClass().getSimpleName() + " Dirección: " + direccion);
      BolaDeFuego bola = fabricaEntidades.getBolaDeFuego(
         enemigo.getPosicionX() + (direccion * 30), 
         enemigo.getPosicionY()
      );
      
      bola.setDireccion(direccion);  
      bola.setNivel(nivelActual);
      nivelActual.getProyectiles().add(bola);      
      Observer observer = controladorGrafica.registrarEntidad(bola);
      bola.registrarObserver(observer);
      detectarColisionDesdeEnemigo();
      GestorSonidos.getInstancia().reproducir("bolaDeFuego");
      System.out.println("[JUEGO] BolaDeFuego creada en: (" + bola.getPosicionX() + ", " + bola.getPosicionY() + ")");
   }

   public void moverJugador(){
      if (nivelActual == null || nivelActual.getJugador() == null) {
        return;
      }
      Jugador jugador = nivelActual.getJugador();
      if (!jugador.estaVivo()) {
        return;
      }
      jugador.mover();
      detectarColisionDesdeJugador();
    
    // Verificar si ACABA de morir
      if (!jugador.estaVivo()) {
        gameOver(jugador);
      }
   }
   
   private void detectarColisionDesdeJugador() {
      Jugador jugador = nivelActual.getJugador();
      //supongamos el peor de los casos SIEMPRE ESTA CAYENDO
      //DEJO QUE LA COLISION CON LA PLATAFORMA SI ESTA ENCIMA DE ELLA LO PONGA DE VUELTA EN EL SUELO
      jugador.enSuperficieChequeo = false;
      for (Obstaculo obstaculo : nivelActual.getObstaculos()){
         if (jugador.getHitBox().colisionaCon(obstaculo.getHitBox())){
            jugador.accept(obstaculo);
         }
      }
      
      for (Plataforma plataforma : nivelActual.getPlataformas())
         if (jugador.getHitBox().colisionaCon(plataforma.getHitBox()))
            jugador.accept(plataforma);

      if(!jugador.enSuperficieChequeo)
         jugador.enSuelo = false;
      
      for (Enemigo enemigo: nivelActual.getEnemigos()){
         if (jugador.getHitBox().colisionaCon(enemigo.getHitBox())){
            jugador.accept(enemigo);
         }
      }

      PowerUp powerUpAEliminar = null;

      for (PowerUp power : nivelActual.getPowerUps()){
         if (jugador.getHitBox().colisionaCon(power.getHitBox())){
            jugador.accept(power);  
            powerUpAEliminar = power;
         }
      }
      
      if(powerUpAEliminar != null){
         nivelActual.eliminarPowerUp(powerUpAEliminar); 
      }

      for (Proyectil proyectil : nivelActual.getProyectiles()){
         if (jugador.getHitBox().colisionaCon(proyectil.getHitBox())){
            jugador.accept(proyectil);
         }
      }
   }
   
   public void moverEnemigos(){
      for (Enemigo enemigo : nivelActual.getEnemigos()){
         enemigo.mover();
         enemigo.verificarDisparo(this);
      }
      for (Proyectil proyectil : nivelActual.getProyectiles()){
         proyectil.mover();
      }
      detectarColisionDesdeEnemigo(); 
   }

   private void detectarColisionDesdeEnemigo(){
      for (CongelableVisitable congelable : nivelActual.getCongelablesVisitables()){
         for (Obstaculo obstaculo : nivelActual.getObstaculos()){
            if (congelable.getHitBox().colisionaCon(obstaculo.getHitBox())){
               congelable.accept(obstaculo);
            }
         }
         for (Enemigo enemigo : nivelActual.getEnemigos()){
            if (congelable.getHitBox().colisionaCon(enemigo.getHitBox())){
               congelable.accept(enemigo);
            }
         }
         /*for (Plataforma plataforma : nivelActual.getPlataformas()){
            if (congelable.getHitBox().colisionaCon(plataforma.getHitBox())){
               congelable.accept(plataforma);
            }
         }*/
         /*for (PowerUp power : nivelActual.getPowerUps()){
            if (congelable.getHitBox().colisionaCon(power.getHitBox())){
               congelable.accept(power);
            }
         }*/
         for (Proyectil proyectil : nivelActual.getProyectiles()){
            if (congelable.getHitBox().colisionaCon(proyectil.getHitBox())){
               congelable.accept(proyectil);
               
            }
         }
      } 
   }
   
   public void saltarJugador() {
      nivelActual.getJugador().saltar();
   }

   protected void registrarObservers() {
      registrarObserverJugador(nivelActual.getJugador());
      //registrarObserverSilueta(nivelActual.getSilueta());
      registrarObserversParaEntidades(nivelActual.getEnemigos());
      registrarObserversParaEntidades(nivelActual.getCongelablesVisitables());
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

   public void superarNivel(){
      //
   }

   public Nivel getNivel(){
      return nivelActual;
   }

   public void gameOver(Jugador j){
      if (juegoTerminado) {
         return; 
      }
        if (j.getVidas() <= 0 && !j.estaVivo()) {
        juegoTerminado = true;
        activo = false;
        
        if (hiloJugador != null) {
            hiloJugador.detener();
        }
        if (hiloEnemigos != null) {
            hiloEnemigos.detener();
        }
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        try {
            GestorSonidos.getInstancia().detener("nivel");
        } catch (Exception e) {
            System.out.println("[ERROR] No se pudo detener música");
        }
        controladorGrafica.mostrarPantallaGameOver();
        
        System.out.println("[GAME OVER] ==================");
      }
      if (ranking != null && nombreJugador != null) {
         ranking.agregarAlTop5(nombreJugador, j.getPuntaje());
      }
   } 

    public boolean estaActivo() {
         return activo;
   }

   public void detenerJuego() {
         activo = false;
   }
}
