package Plataforma;

import Enemigo.*;
import Fabricas.Sprites;
import Grafica.ConstantesVistas;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;

public class PlataformaMovil extends Plataforma{

    protected int puntaje = 200;
    protected int velocidad;
    protected int limiteIzquierdo; 
    protected int limiteDerecho; 

    public PlataformaMovil(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        this.velocidad = 1;
        this.limiteIzquierdo = posicionX - 150;
        this.limiteDerecho = 0;
        this.limiteDerecho = ConstantesVistas.PANEL_ANCHO - 140;
        hitbox = new HitBox(posicionX, posicionY, 44,10);
    }

    public int getDesplazamientoEnX(){
        if (!detenido){
            return velocidad * direccionEnX;
        }
        return 0;
    }

    @Override
    public void mover(){
        if(!detenido){
            if (direccionEnX == 1) {
                posicionX += velocidad;
                if (posicionX >= limiteDerecho) {
                    posicionX = limiteDerecho;
                    direccionEnX = -1;
                }
            } else {
                posicionX -= velocidad;
                if (posicionX <= limiteIzquierdo) {
                    posicionX = limiteIzquierdo;
                    direccionEnX = 1;
                }
            }
            this.misSprites.setEstadoActual(0);
            hitbox.actualizar(getPosicionX(), getPosicionY() + distanciaAlPiso);
            notificarObservers();
        }
    }

    @Override
    public void visit(Jugador j) {
        if (j.isEstaCayendo()) {
            j.aterrizoEnSuperficie();
            j.setEnSuperficieChequeo(true);
            if (!estaUsada){
                j.setPuntaje(puntaje);
                estaUsada = true;
            }
        } else  {
            int jugadorPosY = j.getPosicionY();
            if (jugadorPosY <= getYSuperficie() + 25 && jugadorPosY >= getYSuperficie() - 25) {
                j.setEnSuperficieChequeo(true);
                j.setEnSuelo(true);
                j.setPosicionX(j.getPosicionX() + getDesplazamientoEnX());
                j.getHitBox().actualizar(j.getPosicionX(), j.getPosicionY());
                
                return;
            }
            colisionConTecho(j, jugadorPosY);
        }
    }

    private void colisionConTecho(Jugador jugador, int jugadorPosY){
        if(jugador.getVelocidadY() > 0) { 
            int mitadAltoJugador = jugador.getHitBox().getAlto() / 2;
            int jugadorCabezaY = jugadorPosY + mitadAltoJugador;
            int techoY = getYSuperficieTecho(); 

            if (jugadorCabezaY >= techoY - 5) {
                jugador.setPosicionY(techoY );
                jugador.setVelocidadY(0); 
                jugador.setEnSuperficieChequeo(false);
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