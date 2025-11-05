package Plataforma;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;

public class PlataformaEstatica extends Plataforma{

    public PlataformaEstatica(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX, posicionY + distanciaAlPiso, 25, 5);
    }
   
    public void visit(Jugador j){
        if(j.isEstaCayendo()){
            int jugadorPosY = j.getPosicionY();
            //System.out.println("jugador aterrizo con pies en " + j.getPosicionY() + " con superficie de plataforma en " + getYSuperficie());
            j.aterrizoEnSuperficie();
           
          j.setEnSuperficieChequeo(true);
        }
       else
       {
            //System.out.println("chequeando posicion del jugador de los pieces en " + j.getPosicionjugadorPiesY() + " con superficie de plataforma en " + getYSuperficie());
            //int jugadorPosY = j.getPosicionjugadorPiesY();
            int jugadorPosY = j.getPosicionY();
            if(jugadorPosY <= getYSuperficie() + 20 )
                if(jugadorPosY >= getYSuperficie() - 20  ){
                //j.enSuperficieChequeo = true;
                j.setEnSuperficieChequeo(true);
                    if (j.getVelocidadY() != 0) {  
                        return;
                    }
                }
               
                
            int jugadorPosX = j.getPosicionX();
            int mitadAnchoJugador = j.getHitBox().getAncho() / 2;
            int margen =5 ; // margen lateral

            int paredIzquierda = getXSuperficieParedIzquierda();
            int paredDerecha = getXSuperficieParedDerecha();//getHitBox().getX() + (getHitBox().getAncho() / 2);

            //  Pared izquierda 
            if (j.estadoDireccion.getDireccion() > 0) { // moviéndose a la derecha
                int bordeDerechoJugador = jugadorPosX + mitadAnchoJugador;
                if (bordeDerechoJugador >= paredIzquierda-margen &&
                    jugadorPosX < paredIzquierda) {
                    if (j.isEstaCayendo() && j.getVelocidadY() < 0) {
                      j.setVelocidadY(0);
                     }
                    j.setPosicionX(paredIzquierda - mitadAnchoJugador - 1);
                    j.getHitBox().actualizar(j.getPosicionX(), j.getPosicionY());
                    j.bloqueadoPorParedIzquierda();
                    System.out.println(" BLOQUEADO izquierda | pared=" + paredIzquierda + " | jugadorX=" + j.getPosicionX());
                    //System.out.println("direcion +" + j.setDireccion(0));
                    return;
                }
            }

            //pared Derecha
            if (j.estadoDireccion.getDireccion() < 0) { // Moviéndose a la izquierda
                int bordeIzquierdoJugador = jugadorPosX - mitadAnchoJugador;

                if (bordeIzquierdoJugador < paredDerecha && jugadorPosX > paredDerecha) { // Ya atravesó
                    j.setPosicionX(paredDerecha + mitadAnchoJugador + 1);
                    j.getHitBox().actualizar(j.getPosicionX(), j.getPosicionY());
                    j.bloqueadoPorParedDerecha();
                    return;
                }
            }
            //colision con techo
            if(j.getVelocidadY() > 0) {  // Si está subiendo
       
              int mitadAltoJugador = j.getHitBox().getAlto() / 2;
              int jugadorCabezaY = jugadorPosY + mitadAltoJugador;
              int techoY = getYSuperficieTecho(); 
        
              // Si la cabeza choca con el techo
               if (jugadorCabezaY >= techoY - 5) {
               j.setPosicionY(techoY );
               //j.setPosicionY(techoY - mitadAltoJugador - 1);
               j.setVelocidadY(0); // Lo hacemos caer inmediatamente
               j.setEnSuperficieChequeo(false);
               System.out.println("[TECHO] Chocó con techo en Y=" + j.getPosicionY());
                 return;
               }
           }
           
        } 
     
    }

    @Override
    public void visit(RanaDeFuego r) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(TrollAmarillo t) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(DemonioRojo d) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Fantasma f) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Calabaza c) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Moghera m) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Kamakichi k) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(ProyectilDeNieve b) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

}
    
