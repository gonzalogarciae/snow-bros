package Plataforma;
import Fabricas.Sprites;
import Logica.*;
import Visitor.Visitor;

public abstract class Plataforma extends Entidad implements Visitor{

    protected int puntaje;
    protected int distanciaAlPiso;  
    protected Nivel nivelActual;
    protected int distanciaPared;
    protected int distanciaTecho;
    protected boolean estaUsada = false;
    protected int velocidad = 2; 
    protected int direccionEnX = 1; 
    protected boolean detenido = false; 
    
    public Plataforma(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        distanciaAlPiso = 70;
        distanciaPared=-1;
        distanciaTecho=-1;
        //hitbox = new HitBox(posicionX, posicionY + distanciaAlPiso, 25, 5);
    }
    
    
    public Plataforma(Sprites sprites, int posicionX, int posicionY, int distanciaAlPiso){
        super(sprites, posicionX, posicionY);
        this.distanciaAlPiso = distanciaAlPiso;
        hitbox = new HitBox(posicionX, posicionY + distanciaAlPiso, 25, 5);
    }
     public boolean debeSerEliminada() {
        return false; // Por defecto, las plataformas no se eliminan
    }

    public void mover() {
        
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

    public int getYSuperficie(){
        return getPosicionY() + distanciaAlPiso;
    }

    public int getYSuperficieTecho(){
        return getPosicionY() - distanciaTecho;
    }

    public int getXSuperficieParedIzquierda() {
        return getPosicionX() - getHitBox().getAncho() / 2 + distanciaPared;
    }

    public int getXSuperficieParedDerecha() {
        return getPosicionX() + getHitBox().getAncho() / 2 + distanciaPared;
    }

}