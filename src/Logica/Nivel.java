package Logica;

import Enemigo.*;
import Grafica.Observer;
import Obstaculo.Obstaculo;
import Plataforma.Plataforma;
import PowerUp.PowerUp;
import Proyectil.Proyectil;
import java.util.LinkedList;

public class Nivel {

    protected int numero;
    protected Jugador jugador;
    protected Silueta silueta;
    protected LinkedList<Obstaculo> obstaculos;
    protected LinkedList<Plataforma> plataformas;
    protected LinkedList<Enemigo> enemigos;
    protected LinkedList<PowerUp> powerUps;
    protected LinkedList<Proyectil> proyectiles;
    protected LinkedList<CongelableVisitable> congelablesVisitables;

    public Nivel(int n) {
        this.numero = n;
        this.obstaculos = new LinkedList<>();
        this.plataformas = new LinkedList<>();
        this.enemigos = new LinkedList<>();
        this.powerUps = new LinkedList<>();
        this.proyectiles = new LinkedList<>();
        this.congelablesVisitables = new LinkedList<>();
    }

    public int getNumero() {
        return numero;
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
        powerUps.add(powerUp);
    }

    public void agregarEnemigo(Enemigo e) {
        enemigos.add(e);
    }

    public void agregarProyectil(Proyectil proyectil){
        proyectiles.add(proyectil);
    }

    public void agregarCongelableVisitable(CongelableVisitable congelable){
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

}
