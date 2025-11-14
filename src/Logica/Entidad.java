package Logica;

import Fabricas.Sprites;
import Grafica.Observer;
import java.util.LinkedList;
import java.util.List;

public class Entidad implements EntidadLogica {

    protected int posicionX;
    protected int posicionY;
    protected Sprites misSprites;
    protected List<Observer> misObservers;
    protected HitBox hitbox;
    protected Juego miJuego;

    public Entidad(Sprites sprites, int posicionX, int posicionY) {
        this.misSprites = sprites;
        this.misObservers = new LinkedList<Observer>();
        this.posicionX = posicionX;
        this.posicionY = posicionY;
    }

    public void setPosicionX(int p) {
        posicionX = p;
    }

    public void setPosicionY(int p) {
        posicionY = p;
    }

    public int getPosicionX() {
        return posicionX;
    }

    public int getPosicionY() {
        return posicionY;
    }

    public HitBox getHitBox() {
        return hitbox;
    }

    public Sprites getSprites() {
        return misSprites;
    }

    public List<Observer> getObservers() {
        return misObservers;
    }

    public void registrarObserver(Observer observer) {
        this.misObservers.add(observer);
    }

    public void removerObserver(Observer observer) {
        this.misObservers.remove(observer);
    }

    public void notificarObservers() {
        for (Observer o : misObservers) {
            o.actualizar();
        }
    }

    public boolean debeDibujarse() {
        return true;
    }

}
