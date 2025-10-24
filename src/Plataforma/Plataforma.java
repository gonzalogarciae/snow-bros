package Plataforma;

import Enemigo.Calabaza;
import Enemigo.DemonioRojo;
import Enemigo.Fantasma;
import Enemigo.Kamakichi;
import Enemigo.Moghera;
import Enemigo.RanaDeFuego;
import Enemigo.TrollAmarillo;
import Fabricas.Sprites;
import Logica.*;
import Proyectil.BolaDeNieve;
import Visitor.Visitor;

public class Plataforma extends Entidad implements Visitor{

    protected int puntaje;
    protected int distanciaAlPiso;  // Offset desde la posición Y hasta donde realmente pisa el jugador
    protected Nivel nivelActual;
    public Plataforma(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        
        // Por defecto, la distancia al piso es 0 (puede cambiarse según el sprite)
        distanciaAlPiso = 0;
        
        // Dimensiones del hitbox de prueba
        // Ajustamos la Y del hitbox sumando el offset
        hitbox = new HitBox(posicionX, posicionY + distanciaAlPiso, 20, 20);
    }
    
    // Constructor alternativo para especificar el offset
    public Plataforma(Sprites sprites, int posicionX, int posicionY, int distanciaAlPiso){
        super(sprites, posicionX, posicionY);
        this.distanciaAlPiso = distanciaAlPiso;
        hitbox = new HitBox(posicionX, posicionY + distanciaAlPiso, 20, 20);
    }

    public int getPuntaje(){
        return puntaje;
    }
    
    public int getDistanciaAlPiso(){
        return distanciaAlPiso;
    }
    
    public void setDistanciaAlPiso(int distanciaAlPiso){
        this.distanciaAlPiso = distanciaAlPiso;
        // Actualizar el hitbox con el nuevo offset
        hitbox = new HitBox(getPosicionX(), getPosicionY() + distanciaAlPiso, 
                           hitbox.getAncho(), hitbox.getAlto());
    }
    
    // Método para obtener la Y real donde el jugador debe aterrizar
    public int getYSuperficie(){
        return getPosicionY() + distanciaAlPiso + hitbox.getAlto();
    }
 

    @Override
    public void visit(Jugador j) {
       System.out.println("snow bro?");
       j.enElAire = false;
    }

    @Override
    public void visit(RanaDeFuego r) {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(TrollAmarillo t) {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(DemonioRojo d) {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Fantasma f) {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Calabaza c) {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Moghera m) {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Kamakichi k) {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(BolaDeNieve b) {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
}