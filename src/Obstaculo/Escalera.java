package Obstaculo;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.BolaDeNieve;

public class Escalera extends Obstaculo{
  /*   private static final int VELOCIDAD_ESCALERA = 4;
    private static final int MARGEN_TOPE = 20;

    public Escalera(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX, posicionY, 62,135);
    }

    public void visit(Jugador j) {
       if (hitbox.colisionaCon(j.getHitBox())) {
            // Marcar que el jugador está en una escalera
            j.setEnEscalera(true);
            
            // Calcular si está en el tope de la escalera
            int topeEscalera = getPosicionY() + (hitbox.getAlto() / 2);
            int posicionJugador = j.getPosicionY();
            boolean enElTope = posicionJugador >= (topeEscalera - MARGEN_TOPE);
            
            // La tecla W se usa para subir/bajar dependiendo de la posición
            if (j.getQuiereSubirEscalera()) {
                if (enElTope) {
                    // Si está arriba del todo, bajar en lugar de subir
                    bajarJugador(j);
                    System.out.println("[ESCALERA] En el tope - bajando automáticamente");
                } else {
                    // Si no está en el tope, subir normalmente
                    subirJugador(j);
                }
            } else {
                // No se está moviendo, mantener en la escalera sin gravedad
                mantenerEnEscalera(j);
            }
            
            System.out.println("[ESCALERA] Jugador en contacto - Y: " + j.getPosicionY() + 
                             " | Tope: " + topeEscalera + " | EnTope: " + enElTope);
        }
    }

    private void subirJugador(Jugador j) {
        int nuevaY = j.getPosicionY() + VELOCIDAD_ESCALERA;
        j.setPosicionY(nuevaY);
        j.setVelocidadY(0); // Cancelar gravedad
        j.setEnSuelo(false); // No está en el suelo mientras sube
        j.setEstaCayendo(false); // No está cayendo
        System.out.println("[ESCALERA] Subiendo - Y: " + j.getPosicionY());
    }

    private void bajarJugador(Jugador j) {
        int nuevaY = j.getPosicionY() - VELOCIDAD_ESCALERA;
        j.setPosicionY(nuevaY);
        j.setVelocidadY(0); // Cancelar gravedad
        j.setEnSuelo(false); // No está en el suelo mientras baja
        j.setEstaCayendo(false); // No está cayendo
        System.out.println("[ESCALERA] Bajando - Y: " + j.getPosicionY());
    }

    private void mantenerEnEscalera(Jugador j) {
        // El jugador está en la escalera pero quieto
        j.setVelocidadY(0); // Sin gravedad
        j.setEstaCayendo(false);
    }*/
   /*private static final int VELOCIDAD_ESCALERA = 4; //////////////////////////////////////////////////////
    private static final int MARGEN_TOPE = 30; 
    public Escalera(Sprites sprites, int posicionX, int posicionY) { 
         super(sprites, posicionX, posicionY); 
        hitbox = new HitBox(posicionX, posicionY, 62, 135); 
    }
     @Override public void visit(Jugador j) { 
  final int VELOCIDAD_ESCALERA = 4;
    final int MARGEN_TOPE = 10;
    final int MARGEN_FONDO = 4;

    if (!hitbox.colisionaCon(j.getHitBox())) {
        j.setEnEscalera(false);
        return;
    }

    j.setEnEscalera(true);
    j.setVelocidadY(0);
    j.setEstaCayendo(false);
    j.setEnSuelo(false);

    int posY = j.getPosicionY();
    int topeEscalera = getPosicionY() + hitbox.getAlto() / 2 - MARGEN_TOPE;
    int fondoEscalera = getPosicionY() - hitbox.getAlto() / 2 + MARGEN_FONDO;

    // Subir
    if (j.isSubiendo()) {
        j.setPosicionY(Math.min(posY + VELOCIDAD_ESCALERA, topeEscalera));
        System.out.println("[ESCALERA] Subiendo - Y: " + posY + " → " + j.getPosicionY());
    }

    // Bajar
    if (j.isBajando()) {
        j.setPosicionY(Math.max(posY - VELOCIDAD_ESCALERA, fondoEscalera));
        System.out.println("[ESCALERA] Bajando - Y: " + posY + " → " + j.getPosicionY());
    }

    j.getHitBox().actualizar(j.getPosicionX(), j.getPosicionY());
}*/

    ///////////////////////////////////////////////////////////////////////

   /*  if (!hitbox.colisionaCon(j.getHitBox())) {
        j.setEnEscalera(false);
        return;
    }

    j.setEnEscalera(true);
    j.setVelocidadY(0);
    j.setEstaCayendo(false);
    j.setEnSuelo(false);

    int topeEscalera = getPosicionY() + hitbox.getAlto()/2 - 5;
    int fondoEscalera = getPosicionY() - hitbox.getAlto()/2 + 5;
    int posY = j.getPosicionY();
    int velocidadEscalera = 4;

    // Si presiona W → sube si está abajo del tope, baja si está arriba del tope
    if (j.estaMoviendoseEnEscalera()) {
        if (posY >= topeEscalera) {
            j.setPosicionY(Math.max(posY - velocidadEscalera, fondoEscalera)); // bajar
        } else {
            j.setPosicionY(Math.min(posY + velocidadEscalera, topeEscalera)); // subir
        }
    }

    j.getHitBox().actualizar(j.getPosicionX(), j.getPosicionY());
}


private void procesarBajada(Jugador j) {
    final int VELOCIDAD_ESCALERA = 4;
    final int MARGEN_FONDO = 4;
    int posY = j.getPosicionY();
    int fondoEscalera = getPosicionY() - hitbox.getAlto()/2 + MARGEN_FONDO;

    if (j.isBajando()) {
        j.setPosicionY(Math.max(posY - VELOCIDAD_ESCALERA, fondoEscalera));
        System.out.println("[ESCALERA] Bajando - Y: " + posY + " → " + j.getPosicionY());
    }
}*/
 private static final int VELOCIDAD_ESCALERA = 4;
    private static final int MARGEN_TOPE = 20;

public Escalera(Sprites sprites, int posicionX, int posicionY) {
     super(sprites, posicionX, posicionY); 
     hitbox = new HitBox(posicionX, posicionY, 62, 135);
     } 
     @Override public void visit(Jugador j) {
         if (!hitbox.colisionaCon(j.getHitBox())) { 
            j.setEnEscalera(false);
             return;
             } // Solo procesar si presiona W 
             if (!j.isIntentandoSubir()) { 
                j.setEnEscalera(false); 
                return; }
                 // Jugador está en escalera y presiona W
                  j.setEnEscalera(true);
                   j.setVelocidadY(0); 
                   j.setEstaCayendo(false);
                    j.setEnSuelo(false); 
                    int topeEscalera = getPosicionY() + hitbox.getAlto() / 2; 
                    int posY = j.getPosicionY();
                     // LÓGICA: Si está en el tope → baja, si no → sube
                      if (posY >= topeEscalera - MARGEN_TOPE) { 
                        // Está en el tope → BAJAR 
                        j.setPosicionY(posY - VELOCIDAD_ESCALERA);
                         System.out.println("[ESCALERA] Bajando - Y: " + posY + " → " + j.getPosicionY());
                         }
                          else { // Está abajo o en el medio → SUBIR 
                            j.setPosicionY(posY + VELOCIDAD_ESCALERA); 
                            System.out.println("[ESCALERA] Subiendo - Y: " + posY + " → " + j.getPosicionY()); } }
     
    

private void actualizarHitBox(Jugador j) {
    j.getHitBox().actualizar(j.getPosicionX(), j.getPosicionY());
}             
    
    
    @Override
    public void visit(RanaDeFuego r) {
    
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
    public void visit(BolaDeNieve b) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
}
