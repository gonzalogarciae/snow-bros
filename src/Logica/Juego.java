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
    private boolean juegoTerminado = false;
    private boolean activo = true;
    protected String nombreJugador;
    protected Top5Usuarios ranking;
    protected ModoJuego modoJuegoActual;
    protected boolean reiniciando = false;
    protected static Random random = new Random();

    public Juego(ControladorGrafica controladorGrafica) {
        this.controladorGrafica = controladorGrafica;
        fabricaEntidades = new FabricaEntidades(new SpritesOriginales());
        generadorNivel = new GeneradorNivel();
        modoJuegoActual = new Clasica();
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
                System.out.println("[JUEGO] modo: Clásico");
                break;
            case 2:
                modoJuegoActual = new Contrareloj();
                System.out.println("[JUEGO] modo: Contrareloj");
                break;
            case 3:
                modoJuegoActual = new Supervivencia();
                System.out.println("[JUEGO] modo: Contrareloj");
                break;
            default:
                System.out.println("[JUEGO] hmm se ha defaulteado a modo clasica");
                modoJuegoActual = new Clasica();
        }
    }

    public void actualizarTiempo(int deltaMs) {
        if (nivelActual == null)
            return;

        modoJuegoActual.actualizar(deltaMs);

        //actualizar tiempo para jugador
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

    public void lanzarProyectilDeNieve() {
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

    public void lanzarBolaDeFuego(Enemigo enemigo, int direccion) {
        System.out.println("[JUEGO] lanzarBolaDeFuego llamado - Enemigo: " + enemigo.getClass().getSimpleName()
                + " Dirección: " + direccion);
        BolaDeFuego bola = fabricaEntidades.getBolaDeFuego(
                enemigo.getPosicionX() + (direccion * 30),
                enemigo.getPosicionY());

        bola.setDireccion(direccion);
        bola.setNivel(nivelActual);
        nivelActual.getProyectiles().add(bola);
        Observer observer = controladorGrafica.registrarEntidad(bola);
        bola.registrarObserver(observer);
        GestorSonidos.getInstancia().reproducir("bolaDeFuego");
        System.out.println("[JUEGO] BolaDeFuego creada en: (" + bola.getPosicionX() + ", " + bola.getPosicionY() + ")");
    }

    public void lanzarBomba(Enemigo enemigo, int direccion) {
        System.out.println("[JUEGO] lanzarBolaDeFuego llamado - Enemigo: " + enemigo.getClass().getSimpleName()
                + " Dirección: " + direccion);
        Bomba bomba = fabricaEntidades.getBomba(
                enemigo.getPosicionX() + (direccion * 30),
                enemigo.getPosicionY());

        bomba.setDireccion(direccion);
        bomba.setNivel(nivelActual);
        nivelActual.getProyectiles().add(bomba);
        Observer observer = controladorGrafica.registrarEntidad(bomba);
        bomba.registrarObserver(observer);
        GestorSonidos.getInstancia().reproducir("bolaDeFuego");
        System.out.println("[JUEGO] Bomba creada en: (" + bomba.getPosicionX() + ", " + bomba.getPosicionY() + ")");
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
        }

        List<Plataforma> todasLasPlataformas = new ArrayList<>(nivelActual.getPlataformas());
        for (Plataforma plataforma : todasLasPlataformas) {
            if (plataforma.debeSerEliminada()) {
                nivelActual.eliminarPlataforma(plataforma);
                System.out.println(">>> PLATAFORMA ROTA ELIMINADA <<<");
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

            congelable.enEscalera = false;

            for (Obstaculo obstaculo : new ArrayList<>(nivelActual.getObstaculos())) {
                if (congelable.getHitBox().colisionaCon(obstaculo.getHitBox())) {
                    congelable.accept(obstaculo);
                }
            }

            if (!congelable.enEscalera) {
                congelable.subiendoEscalera = false;
                congelable.bajandoEscalera = false;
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
        // registrarObserverSilueta(nivelActual.getSilueta());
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
        for (Entidad entidad : entidades) {
            Observer observer = controladorGrafica.registrarEntidad(entidad);
            entidad.registrarObserver(observer);
        }
    }

    public void generarFantasma(Enemigo enemigo, int direccion) {
        System.out.println("[JUEGO] generarFantasma llamado - Enemigo: " + enemigo.getClass().getSimpleName());
        
        Fantasma fantasma = fabricaEntidades.getFantasma(
                enemigo.getPosicionX() + 20,
                enemigo.getPosicionY() - 80);

        fantasma.setNivel(nivelActual);
        nivelActual.agregarEnemigo(fantasma);
        
        Observer observer = controladorGrafica.registrarEntidad(fantasma);
        fantasma.registrarObserver(observer);
        
        System.out.println("[JUEGO] Fantasma creado en: (" + fantasma.getPosicionX() + ", " + fantasma.getPosicionY() + ")");
    }

    public Nivel getNivel() {
        return nivelActual;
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

        try {
            GestorSonidos.getInstancia().detener("nivel");
        } catch (Exception e) {
            System.out.println("[ERROR] No se pudo detener música");
        }

        controladorGrafica.mostrarPantallaGanaste();
        GestorSonidos.getInstancia().reproducir("win");
        System.out.println("[WIN] ¡JUEGO COMPLETADO! ==================");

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

            try {
                GestorSonidos.getInstancia().detener("nivel");
            } catch (Exception e) {
                System.out.println("[ERROR] No se pudo detener música");
            }

            limpiarNivel();
            controladorGrafica.mostrarPantallaGameOver();
            GestorSonidos.getInstancia().reproducir("gameOver");
            System.out.println("[GAME OVER] ==================");
        }
    }

    public boolean estaActivo() {
        return activo;
    }

    public void detenerJuego() {
        activo = false;
    }

}
