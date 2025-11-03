package Plataforma;
import Fabricas.Sprites;
import Logica.*;
import Visitor.Visitor;

public abstract class Plataforma extends Entidad implements Visitor{

    protected int puntaje;
    protected int distanciaAlPiso;  // Offset desde la posición Y hasta donde realmente pisa el jugador
    protected Nivel nivelActual;
    protected int distanciaPared;
    protected int distanciaTecho;
    protected boolean estaUsada = false;
    
    public Plataforma(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        // Por defecto, la distancia al piso es 0 (puede cambiarse según el sprite)
        distanciaAlPiso = 70;
        distanciaPared=-1;
        distanciaTecho=-1;
        // Ajustamos la Y del hitbox sumando el offset
        hitbox = new HitBox(posicionX, posicionY + distanciaAlPiso, 25, 5);
    }
    
    // Constructor alternativo para especificar el offset
    public Plataforma(Sprites sprites, int posicionX, int posicionY, int distanciaAlPiso){
        super(sprites, posicionX, posicionY);
        this.distanciaAlPiso = distanciaAlPiso;
        hitbox = new HitBox(posicionX, posicionY + distanciaAlPiso, 25, 5);
    }

    public int getPuntaje(){
        return puntaje;
    }
    
    public int getDistanciaAlPiso(){
        return distanciaAlPiso;
    }

    public int getDistanciaPared(){
        return distanciaPared;
    }

    public int getDistanciaTecho(){
        return distanciaTecho;
    }

    // Método para obtener la Y real donde el jugador debe aterrizar
    public int getYSuperficie(){
        return getPosicionY() + distanciaAlPiso;
    }

    public int getYSuperficieTecho(){
        return getPosicionY() - distanciaTecho;
    }

    public int getXSuperficieParedIzquierda() {
        return getPosicionX() - getHitBox().getAncho() / 2 + distanciaPared;
    }

    // Devuelve el borde derecho de la plataforma (pared derecha)
    public int getXSuperficieParedDerecha() {
        return getPosicionX() + getHitBox().getAncho() / 2 + distanciaPared;
    }

}