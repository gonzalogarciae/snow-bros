package Logica;

import java.util.LinkedList;

import Enemigo.Enemigo;
import Obstaculo.Obstaculo;
import Plataforma.Plataforma;
import PowerUp.PowerUp;

public class Nivel {

    private int numero;
    private Jugador jugador;
    private Silueta silueta;
    private LinkedList<Obstaculo> obstaculos;
    private LinkedList<Plataforma> plataformas;
    private LinkedList<Enemigo> enemigos;
    private LinkedList<PowerUp> powerUps;

    public Nivel(int n) {
        this.numero = n;
        this.obstaculos = new LinkedList<>();
        this.plataformas = new LinkedList<>();
        this.enemigos = new LinkedList<>();
        this.powerUps = new LinkedList<>();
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

    public Silueta getSilueta(){
        return silueta;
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
}
