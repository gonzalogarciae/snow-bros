package Logica;

import Enemigo.*;
import Grafica.Observer;
import Obstaculo.Obstaculo;
import Plataforma.Plataforma;
import PowerUp.PowerUp;
import Proyectil.Proyectil;
import java.util.LinkedList;
import java.util.List;

public class Nivel {
   
    protected Jugador jugador;
    protected Silueta silueta;
    protected LinkedList<Obstaculo> obstaculos;
    protected LinkedList<Plataforma> plataformas;
    protected LinkedList<Enemigo> enemigos;
    protected LinkedList<PowerUp> powerUps;
    protected LinkedList<Proyectil> proyectiles;
    protected LinkedList<CongelableVisitable> congelablesVisitables;

    public Nivel() {
        this.obstaculos = new LinkedList<>();
        this.plataformas = new LinkedList<>();
        this.enemigos = new LinkedList<>();
        this.powerUps = new LinkedList<>();
        this.proyectiles = new LinkedList<>();
        this.congelablesVisitables = new LinkedList<>();
    }

    public Jugador getJugador() {
        return jugador;
    }

    public LinkedList<Obstaculo> getObstaculos() {
        return obstaculos;
    }

    public LinkedList<Plataforma> getPlataformas() {
        return plataformas;
    }

    public LinkedList<Enemigo> getEnemigos() {
        return enemigos;
    }

    public LinkedList<PowerUp> getPowerUps() {
        return powerUps;
    }

    public LinkedList<Proyectil> getProyectiles(){
        return proyectiles;
    }

    public Silueta getSilueta(){
        return silueta;
    }

    public LinkedList<CongelableVisitable> getCongelablesVisitables(){
        return congelablesVisitables;
    }

    public void agregarJugador(Jugador j) {
        this.jugador = j;
    }

    public void agregarObstaculo(Obstaculo o) {
        obstaculos.add(o);
    }

    public void agregarPlataforma(Plataforma p) {
        plataformas.add(p);
    }

    public void agregarPowerUp(PowerUp powerUp) {
        powerUp.setNivel(this); // ← asigna el nivel actual
        powerUps.add(powerUp);
    }

    public void agregarEnemigo(Enemigo e) {
        enemigos.add(e);
    }

    public void agregarProyectil(Proyectil proyectil){
        proyectiles.add(proyectil);
    }

    public void agregarCongelableVisitable(CongelableVisitable congelable){
        congelable.setNivel(this);
        congelablesVisitables.add(congelable);
        enemigos.add(congelable);
    }

    public void eliminarPowerUp(PowerUp powerUp){
        powerUp.getHitBox().eliminar();
        for (Observer observer : powerUp.getObservers()){
            observer.eliminarComponenteVisual(); 
            powerUp.removerObserver(observer);
        }
        powerUps.remove(powerUp);
    }

    public void eliminarProyectil(Proyectil proyectil){
        proyectil.getHitBox().eliminar();
        for (Observer observer : proyectil.getObservers()){
            observer.eliminarComponenteVisual(); 
            proyectil.removerObserver(observer);
        }
        proyectiles.remove(proyectil);
    }

    public void eliminarPlataforma(Plataforma plataforma){
        plataforma.getHitBox().eliminar();
        for (Observer observer : plataforma.getObservers()){
            observer.eliminarComponenteVisual(); 
            plataforma.removerObserver(observer);
        }
        proyectiles.remove(plataforma);
    }
    
    public void eliminarEnemigo(Enemigo enemigo){
        enemigo.getHitBox().eliminar();
        for (Observer observer : enemigo.getObservers()){
            observer.eliminarComponenteVisual(); 
            enemigo.removerObserver(observer);
        }
        enemigos.remove(enemigo);
    }


    public void reiniciar() {
    
//     limpiarLista(obstaculos);
//     limpiarLista(plataformas);
//     limpiarLista(enemigos);
//     limpiarLista(powerUps);
//     limpiarLista(proyectiles);
//     limpiarLista(congelablesVisitables);

//    if (jugador != null) {
//         jugador.setVidas(3); 
//         jugador.setPuntaje(0);
//         jugador.setPosicionX(264);
//         jugador.setPosicionY(200);
//         jugador.setVelocidadY(0);
//         jugador.setVelocidadY(0);
//         jugador.setEnSuelo(false);
//         jugador.setEstaCayendo(true);
//        jugador.respawn(); // si querés usar el respawn propio
//         jugador.notificarObservers();
//     }
}
    
private void limpiarLista(List<? extends Entidad> lista) {
    for (Entidad e : lista) {
        for (Observer o : e.getObservers()) {
            o.eliminarComponenteVisual();
            e.removerObserver(o);
        }
        e.getHitBox().eliminar();
    }
    lista.clear();
}

}
