package Logica;

import Enemigo.*;
import Grafica.Observer;
import Obstaculo.Obstaculo;
import Plataforma.Plataforma;
import PowerUp.PowerUp;
import Proyectil.Proyectil;
import java.util.LinkedList;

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
        o.setNivel(this);
        obstaculos.add(o);
    }


    public void agregarPlataforma(Plataforma p) {
        plataformas.add(p);
    }

    public void agregarPowerUp(PowerUp powerUp) {
        powerUp.setNivel(this); 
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

    public void eliminarObstaculo(Obstaculo ob){
        ob.getHitBox().eliminar();
        for (Observer observer : ob.getObservers()){
            observer.eliminarComponenteVisual(); 
            ob.removerObserver(observer);
        }
        obstaculos.remove(ob);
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
        plataformas.remove(plataforma);
    }
    
    public void eliminarEnemigo(Enemigo enemigo){
        enemigo.getHitBox().eliminar();
        for (Observer observer : enemigo.getObservers()){
            observer.eliminarComponenteVisual(); 
            enemigo.removerObserver(observer);
        }
        enemigos.remove(enemigo);
        System.out.println(enemigos);
    }

    public void eliminarCongelableVisitable(CongelableVisitable congelable){
        congelable.getHitBox().eliminar();
        for (Observer observer : congelable.getObservers()){
            observer.eliminarComponenteVisual(); 
            congelable.removerObserver(observer);
        }
        congelablesVisitables.remove(congelable);
        System.out.println(enemigos);
    }

    public void eliminarJugador(Jugador jugador){
        jugador.getHitBox().eliminar();
        for (Observer observer : jugador.getObservers()){
            observer.eliminarComponenteVisual(); 
            jugador.removerObserver(observer);
        }
        
        this.jugador = null;
    }

    public void limpiarEntidades() {
        eliminarObserversEnemigos();
        enemigos.clear();
        eliminarObserversProyectiles();
        proyectiles.clear();
        eliminarObserversPlataformas();
        plataformas.clear();
        eliminarObserversObstaculos();
        obstaculos.clear();
        eliminarObserversPowerUps();
        powerUps.clear();
        eliminarObserversCongelablesVisitables();
        congelablesVisitables.clear();
    }

    private void eliminarObserversPlataformas() {
        for(Plataforma plat: plataformas){
            for (Observer observer : plat.getObservers()){
                observer.eliminarComponenteVisual(); 
                plat.removerObserver(observer);
            }
        }
    }

    private void eliminarObserversEnemigos(){
        for(Enemigo enemigo : enemigos){
            for (Observer observer : enemigo.getObservers()){
                observer.eliminarComponenteVisual(); 
                enemigo.removerObserver(observer);
            }
        }
    }

    private void eliminarObserversProyectiles(){
        for(Proyectil proyectil : proyectiles){
            for (Observer observer : proyectil.getObservers()){
                observer.eliminarComponenteVisual(); 
                proyectil.removerObserver(observer);
            }
        }
    }

    private void eliminarObserversPowerUps(){
        for(PowerUp power : powerUps){
            for (Observer observer : power.getObservers()){
                observer.eliminarComponenteVisual(); 
                power.removerObserver(observer);
            }
        }
    }

    private void eliminarObserversObstaculos(){
        for(Obstaculo obstaculo : obstaculos){
            for (Observer observer : obstaculo.getObservers()){
                observer.eliminarComponenteVisual(); 
                obstaculo.removerObserver(observer);
            }
        }
    }

    private void eliminarObserversCongelablesVisitables(){
        for(CongelableVisitable congelable : congelablesVisitables){
            for (Observer observer : congelable.getObservers()){
                observer.eliminarComponenteVisual(); 
                congelable.removerObserver(observer);
            }
        }
    }
    
}
