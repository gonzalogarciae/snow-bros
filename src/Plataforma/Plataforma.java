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
        distanciaAlPiso = 60;
        
        // Dimensiones del hitbox de prueba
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
    
    
    // Método para obtener la Y real donde el jugador debe aterrizar
    public int getYSuperficie(){
        return getPosicionY() + distanciaAlPiso;
    }
 

    @Override
    public void visit(Jugador j) {
       if(j.estaCayendo)
       {
          int jugadorPosY = j.getPosicionY();
          //System.out.println("jugador aterrizo con pies en " + j.getPosicionY() + " con superficie de plataforma en " + getYSuperficie());
          j.aterrizoEnSuperficie();

                j.enSuperficieChequeo = true;
       }
       else
       {
          //System.out.println("chequeando posicion del jugador de los pieces en " + j.getPosicionjugadorPiesY() + " con superficie de plataforma en " + getYSuperficie());
          //int jugadorPosY = j.getPosicionjugadorPiesY();
          int jugadorPosY = j.getPosicionY();
          if(jugadorPosY <= getYSuperficie() + 20)
             if(jugadorPosY >= getYSuperficie() - 20)
             {
                j.enSuperficieChequeo = true;
                return;
             }
          //System.out.println("no entro en el rango de colision");
       }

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
