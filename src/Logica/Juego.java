package Logica;

import Enemigo.CongelableVisitable;
import Enemigo.Enemigo;
import Enemigo.Fantasma;
import Fabricas.*;
import Grafica.ControladorGrafica;
import Grafica.Observer;
import Hilos.*;
import Obstaculo.Obstaculo;
import Parser.GeneradorNivel;
import Plataforma.Plataforma;
import PowerUp.PowerUp;
import Proyectil.*;
import Sonido.GestorSonidos;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Juego implements ControladorJuego {

    protected Nivel nivelActual;
    protected boolean reinicialNivel;
    protected ControladorGrafica controladorGrafica;
    protected FabricaEntidades fabricaEntidades;
    protected HiloGeneral hiloGeneral;
    protected GeneradorNivel generadorNivel;
    protected Jugador jugador;
    protected boolean juegoTerminado = false;
    protected boolean activo = true;
    protected String nombreJugador;
    protected Top5Usuarios ranking;
    protected ModoJuego modoJuegoActual;
    protected boolean reiniciando = false;
    protected static Random random = new Random();
    protected boolean disparoSolicitado = false;
    protected long ultimoDisparo = 0;
    protected static final long TIEMPO_RECARGA_DISPARO = 200; 

    public Juego(ControladorGrafica controladorGrafica) {
        this.controladorGrafica = controladorGrafica;
        fabricaEntidades = new FabricaEntidades(new SpritesOriginales());
        generadorNivel = new GeneradorNivel();
        modoJuegoActual = new Clasica();
    }

    public Nivel getNivel() {
        return nivelActual;
    }

    public void configurar() {
        controladorGrafica.mostrarPantallaInicial();
    }

    public void actualizar(int deltaMs) {
        moverJugador();
        moverEnemigos();
        moverPlataformas();
        detectarColisiones();
        chequearListaDeEnemigos();
        actualizarTiempo(deltaMs);
        chequearCondicionesDeModo();
        controladorGrafica.actualizarTiempoEnPantalla(modoJuegoActual.getTiempoRestante());
        procesarDisparoPendiente();
    }

    private void chequearCondicionesDeModo() {
        jugador = nivelActual.getJugador();
        if (modoJuegoActual.verificarCondicionDerrota(jugador))
            gameOver(jugador);

    }

    public void iniciar() {
        try {
            Thread.sleep(900);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (hiloGeneral != null && hiloGeneral.isAlive()) {
            hiloGeneral.detener();
            try {
                if (Thread.currentThread() != hiloGeneral) {
                    hiloGeneral.join();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            hiloGeneral = null;
        }

        juegoTerminado = false;
        activo = true;

        if (nivelActual == null) {
            cargarNivel();
        }

        hiloGeneral = new HiloGeneral(this);
        hiloGeneral.start();
    }

    public void superarNivel() {
        try {
            if (nivelActual == null) {
                win(jugador);
                return;
            }
            modoJuegoActual.siguienteNivel();
            int puntajeAcumulado = jugador.getPuntaje();
            int vidasActuales = jugador.getVidas();
            limpiarNivel();
            cargarNivel();
             PowerUp.generarPowerUpsAleatorios(nivelActual, fabricaEntidades,  1+random.nextInt(2) );
               
            for (PowerUp powerUp : nivelActual.getPowerUps()) {
                if (powerUp.getObservers().isEmpty()) {
                Observer observer = controladorGrafica.registrarEntidad(powerUp);
                powerUp.registrarObserver(observer);
                } 
            }
            if (jugador != null) {
                jugador.setPuntaje(puntajeAcumulado);
                jugador.setVidasAbsolutas(vidasActuales);
            }
            iniciar();
        } catch (Exception e) {
            win(jugador);
        }
    }

    private void limpiarNivel() {
        if (nivelActual != null) {
            nivelActual.limpiarEntidades();
            nivelActual.eliminarJugador(jugador);
            nivelActual = null;
        }
    }

    private void cargarNivel() {
        nivelActual = generadorNivel.generarNivel(modoJuegoActual.obtenerNivelActual(), fabricaEntidades);
        jugador = nivelActual.getJugador();
        jugador.setNivel(modoJuegoActual.getNumeroNivel());

        if (jugador != null) {
            modoJuegoActual.inicializar(jugador);
            jugador.reiniciarEstado();
            jugador.respawn();
        }
        registrarObservers();
        controladorGrafica.actualizarNivelEnPantalla(modoJuegoActual.getNumeroNivel());
        GestorSonidos.getInstancia().detenerTodos();
        GestorSonidos.getInstancia().loop("nivel");
        controladorGrafica.mostrarPantallaJuego();
        controladorGrafica.getPantallaJuego().actualizarScrollHaciaJugador(jugador);
    }

    public void perder() {
        controladorGrafica.mostrarPantallaGameOver();
    }

    public void cambiarEstiloJuego(int estilo) {
        FabricaSprites fabricaSprites;
        if (estilo == 2) {
            fabricaSprites = new SpritesAlternativos();
        } else {
            fabricaSprites = new SpritesOriginales();
        }
        fabricaEntidades = new FabricaEntidades(fabricaSprites);
    }

    public void cambiarModoJuego(int modo) {
        switch (modo) {
            case 1:
                modoJuegoActual = new Clasica();
                break;
            case 2:
                modoJuegoActual = new Contrareloj();
                break;
            case 3:
                modoJuegoActual = new Supervivencia();
                break;
            default:
                modoJuegoActual = new Clasica();
        }
    }

    public void actualizarTiempo(int deltaMs) {
        if (nivelActual == null)
            return;

        modoJuegoActual.actualizar(deltaMs);
        Jugador j = nivelActual.getJugador();
        j.decrementarTimerGeneral(deltaMs);
        controladorGrafica.actualizarTiempoEnPantalla(modoJuegoActual.getTiempoRestante());

        for (Enemigo enemigo : nivelActual.getEnemigos()) {
            enemigo.actualizarDetencion(deltaMs);
        }
        for (PowerUp p : nivelActual.getPowerUps()) {
            if (p.getObservers().isEmpty()) {
                Observer observer = controladorGrafica.registrarEntidad(p);
                p.registrarObserver(observer);
            }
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

    private void procesarDisparoPendiente() {
        if (disparoSolicitado) {
            long tiempoActual = System.currentTimeMillis();
            if (tiempoActual - ultimoDisparo >= TIEMPO_RECARGA_DISPARO) {
                ejecutarDisparo();
                ultimoDisparo = tiempoActual;
            }
            disparoSolicitado = false; 
        }
    }

    private void ejecutarDisparo() {
        Jugador jugador = nivelActual.getJugador();
        int direccionDisparo = jugador.ultimaDireccionDerecha ? 1 : -1;
        ProyectilDeNieve proyectilDeNieve = fabricaEntidades.getProyectilDeNieve(
                jugador.getPosicionX() + (direccionDisparo * 30),
                jugador.getPosicionY());
        proyectilDeNieve.setDireccion(direccionDisparo);
        proyectilDeNieve.setNivel(nivelActual);
        proyectilDeNieve.setEstado(nivelActual.getJugador().getDanio());
        nivelActual.getProyectiles().add(proyectilDeNieve);
        Observer observer = controladorGrafica.registrarEntidad(proyectilDeNieve);
        proyectilDeNieve.registrarObserver(observer);
        GestorSonidos.getInstancia().reproducir("disparo");
    }
   
    @Override
    public void lanzarProyectilDeNieve() {
        disparoSolicitado = true;
    }

    public void lanzarBolaDeFuego(Enemigo enemigo, int direccion) {
        BolaDeFuego bola = fabricaEntidades.getBolaDeFuego(enemigo.getPosicionX() + (direccion * 30),
            enemigo.getPosicionY());
        bola.setDireccion(direccion);
        bola.setNivel(nivelActual);
        nivelActual.getProyectiles().add(bola);
        Observer observer = controladorGrafica.registrarEntidad(bola);
        bola.registrarObserver(observer);
        GestorSonidos.getInstancia().reproducir("bolaDeFuego");
    }

    public void lanzarBomba(Enemigo enemigo, int direccion) {
        Bomba bomba = fabricaEntidades.getBomba(enemigo.getPosicionX() + (direccion * 30),
            enemigo.getPosicionY());
        bomba.setDireccion(direccion);
        bomba.setNivel(nivelActual);
        nivelActual.getProyectiles().add(bomba);
        Observer observer = controladorGrafica.registrarEntidad(bomba);
        bomba.registrarObserver(observer);
        GestorSonidos.getInstancia().reproducir("bolaDeFuego");
    }

    public void moverJugador() {
        if (nivelActual == null || nivelActual.getJugador() == null) {
            return;
        }
        Jugador jugador = nivelActual.getJugador();
        jugador.mover();
    }

    public void detectarColisiones() {
        detectarColisionDesdeJugador();
        detectarColisionDesdeEnemigo();
    }

    private void detectarColisionDesdeJugador() {
        Jugador jugador = nivelActual.getJugador();
        jugador.enSuperficieChequeo = false;

        jugador.enEscalera = false;

        for (Obstaculo obstaculo : new ArrayList<>(nivelActual.getObstaculos())) {
            if (jugador.getHitBox().colisionaCon(obstaculo.getHitBox())) {
                jugador.accept(obstaculo);
            }
        }

        if (!jugador.enEscalera) {
            jugador.subiendoEscalera = false;
            jugador.bajarPorEscalera=false;
        }
        
        List<Plataforma> todasLasPlataformas = new ArrayList<>(nivelActual.getPlataformas());
        for (Plataforma plataforma : todasLasPlataformas) {
            if (plataforma.debeSerEliminada()) {
                nivelActual.eliminarPlataforma(plataforma);
            }
        }

        for (Plataforma plataforma : new ArrayList<>(nivelActual.getPlataformas())) {
            if (jugador.getHitBox().colisionaCon(plataforma.getHitBox())) {
                plataforma.visit(jugador);
            }
        }

        if (!jugador.enSuperficieChequeo) {
            jugador.enSuelo = false;
        } 

        for (Enemigo enemigo : new ArrayList<>(nivelActual.getEnemigos())) {
            if (jugador.getHitBox().colisionaCon(enemigo.getHitBox())) {
                jugador.accept(enemigo);
            } else if(jugador.estaEmpujando) {
                jugador.estaEmpujando = false;
            }

        }

        PowerUp powerUpAEliminar = null;

        for (PowerUp power : new ArrayList<>(nivelActual.getPowerUps())) {
            if (jugador.getHitBox().colisionaCon(power.getHitBox())) {
                jugador.accept(power);
                powerUpAEliminar = power;
            }
        }

        if (powerUpAEliminar != null) {
            nivelActual.eliminarPowerUp(powerUpAEliminar);
        }

        for (Proyectil proyectil : new ArrayList<>(nivelActual.getProyectiles())) {
            if (jugador.getHitBox().colisionaCon(proyectil.getHitBox())) {
                jugador.accept(proyectil);
            }
        }
    }

    public void moverEnemigos() {
        for (Enemigo enemigo : new ArrayList<>(nivelActual.getEnemigos())) {
            enemigo.mover();
            enemigo.verificarDisparo(this);
        }

        for (Proyectil proyectil : (nivelActual.getProyectiles())) {
            proyectil.mover();
        }
    }

    private void detectarColisionDesdeEnemigo() {
        for (CongelableVisitable congelable : new ArrayList<>(nivelActual.getCongelablesVisitables())) {

            congelable.setEnEscalera(false);

            for (Obstaculo obstaculo : new ArrayList<>(nivelActual.getObstaculos())) {
                if (congelable.getHitBox().colisionaCon(obstaculo.getHitBox())) {
                    congelable.accept(obstaculo);
                }
            }

            if (!congelable.getEnEscalera()) {
                congelable.setSubiendoEscalera(false);
                congelable.setBajandoEscalera(false);
            }

            for (Enemigo enemigo : new ArrayList<>(nivelActual.getEnemigos())) {
                if (congelable.getHitBox().colisionaCon(enemigo.getHitBox())) {
                    if (congelable != enemigo) {
                        congelable.accept(enemigo);
                    }
                }
            }

            for (Proyectil proyectil : new ArrayList<>(nivelActual.getProyectiles())) {
                if (congelable.getHitBox().colisionaCon(proyectil.getHitBox())) {
                    congelable.accept(proyectil);
                }
            }

            for (Plataforma plataforma : nivelActual.getPlataformas()) {
                if (congelable.getHitBox().colisionaCon(plataforma.getHitBox())) {
                    congelable.accept(plataforma);
                }

            }
        }
    }

    public void moverPlataformas() {
        for (Plataforma plataforma : nivelActual.getPlataformas()) {
            plataforma.mover();
        }
    }

    protected void chequearListaDeEnemigos() {
        if (nivelActual.getEnemigos().isEmpty()) {
            this.superarNivel();
        }
    }

    public void jugadorArriba() {
        nivelActual.getJugador().arriba();
    }

    public void jugadorAbajo() {
        nivelActual.getJugador().abajo();

    }

    protected void registrarObservers() {
        registrarObserverJugador(nivelActual.getJugador());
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
        }
    }

    protected void registrarObserversParaEntidades(List<? extends Entidad> entidades) {
        for (Entidad entidad : entidades) {
            Observer observer = controladorGrafica.registrarEntidad(entidad);
            entidad.registrarObserver(observer);
        }
    }

    public void generarFantasma(Enemigo enemigo, int direccion) {        
        Fantasma fantasma = fabricaEntidades.getFantasma(enemigo.getPosicionX() + 20, enemigo.getPosicionY() - 80);
        fantasma.setNivel(nivelActual);
        nivelActual.agregarEnemigo(fantasma);
        Observer observer = controladorGrafica.registrarEntidad(fantasma);
        fantasma.registrarObserver(observer);
    }

    public void win(Jugador j) {
        if (juegoTerminado) {
            return;
        }
        if (modoJuegoActual.verificarCondicionVictoria(j)) {
            juegoTerminado = true;
            activo = false;
        }

        if (ranking != null && nombreJugador != null) {
            ranking.agregarAlTop5(nombreJugador, j.getPuntaje());
        }

        if (hiloGeneral != null) {
            hiloGeneral.detener();

            if (Thread.currentThread() != hiloGeneral) {
                try {
                    hiloGeneral.join();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        try {
            Thread.sleep(750);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        GestorSonidos.getInstancia().detener("nivel");
        controladorGrafica.mostrarPantallaGanaste();
        GestorSonidos.getInstancia().reproducir("win");
    }

    public void gameOver(Jugador j) {
        if (juegoTerminado) {
            return;
        }

        if (modoJuegoActual.verificarCondicionDerrota(j)) {
            juegoTerminado = true;
            activo = false;

            if (ranking != null && nombreJugador != null) {
                ranking.agregarAlTop5(nombreJugador, j.getPuntaje());
            }

            hiloGeneral.detener();

            if (Thread.currentThread() != hiloGeneral) {
                try {
                    hiloGeneral.join();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            try {
                Thread.sleep(750);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            GestorSonidos.getInstancia().detener("nivel");
            limpiarNivel();
            controladorGrafica.mostrarPantallaGameOver();
            GestorSonidos.getInstancia().reproducir("gameOver");
        }
    }

    public boolean estaActivo() {
        return activo;
    }

    public void detenerJuego() {
        activo = false;
    }

}
