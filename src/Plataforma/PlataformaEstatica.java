package Plataforma;

import Fabricas.Sprites;
import Logica.Jugador;

public class PlataformaEstatica extends Plataforma{;

    public PlataformaEstatica(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
    }
   
    public void visit(Jugador j){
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
           
         
          if(jugadorPosY <= getYSuperficie() + 20 )
             if(jugadorPosY >= getYSuperficie() - 20  )
             {  
               
                j.enSuperficieChequeo = true;
                  if (j.velocidadY != 0) {
                    
            return;
        }
             }
            
             int jugadorPosX = j.getPosicionX();
             int mitadAnchoJugador = j.getHitBox().getAncho() / 2;
           int margen =5 ; // margen lateral

               // 📏 Calcular las paredes de la plataforma
                int paredIzquierda = getXSuperficieParedIzquierda();
               int paredDerecha = getXSuperficieParedDerecha();//getHitBox().getX() + (getHitBox().getAncho() / 2);
 

   
      
//  Pared izquierda ---
         // --- 🧱 Pared izquierda ---
if (j.estadoDireccion.getDireccion() > 0) { // moviéndose a la derecha
    int bordeDerechoJugador = jugadorPosX + mitadAnchoJugador;

    // Solo si el jugador viene desde la izquierda y aún no sobrepasó la pared
    if (bordeDerechoJugador >= paredIzquierda-margen &&
        jugadorPosX < paredIzquierda+margen) {

        // Bloqueamos justo en el borde
        j.setPosicionX(paredIzquierda - mitadAnchoJugador - 1);
        j.hitbox.actualizar(j.getPosicionX(), j.getPosicionY());
        j.bloqueadoPorParedIzquierda();
        System.out.println("✅ BLOQUEADO izquierda | pared=" + paredIzquierda + " | jugadorX=" + j.getPosicionX());
        //System.out.println("direcion +" + j.setDireccion(0));
        return;
    }
}


   //pared Derecha
            if (j.estadoDireccion.getDireccion() < 0) { // Moviéndose a la izquierda
                 int bordeIzquierdoJugador = jugadorPosX - mitadAnchoJugador;

                if (bordeIzquierdoJugador < paredDerecha&& 
                    jugadorPosX > paredIzquierda) { // Ya atravesó
        
                     j.setPosicionX(paredDerecha + mitadAnchoJugador + 1);
                     j.hitbox.actualizar(j.getPosicionX(), j.getPosicionY());
                     j.bloqueadoPorParedDerecha();
                  return;
                }
            }

         } 
     
       }
    }
    
