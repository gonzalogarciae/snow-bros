package Plataforma;
import Fabricas.Sprites;
import Logica.*;
import Visitor.Visitor;

public abstract class Plataforma extends Entidad implements Visitor{

    protected int puntaje;
    protected int distanciaAlPiso;  
    protected int distanciaPared;
    protected int distanciaTecho;
    protected boolean estaUsada = false;
    protected int direccionEnX = 1; 
    protected boolean detenido = false; 
    
    public Plataforma(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        distanciaAlPiso = 70;
        distanciaPared=-1;
        distanciaTecho=-1;
    }

    public Plataforma(Sprites sprites, int posicionX, int posicionY, int distanciaAlPiso){
        super(sprites, posicionX, posicionY);
        this.distanciaAlPiso = distanciaAlPiso;
        hitbox = new HitBox(posicionX, posicionY + distanciaAlPiso, 25, 5);
    }

    public int getPuntaje(){
        return puntaje;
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

    protected void colisionConParedIzquierda(Jugador j, int jugadorPosX, int mitadAnchoJugador, int paredIzquierda){
        int margen = 5; 
        if (j.estadoDireccion.getDireccion() > 0) {
                int bordeDerechoJugador = jugadorPosX + mitadAnchoJugador;
                if (bordeDerechoJugador >= paredIzquierda - margen &&
                        jugadorPosX < paredIzquierda) {
                    if (j.isEstaCayendo() && j.getVelocidadY() < 0) {
                        j.setVelocidadY(0);
                    }
                    j.setPosicionX(paredIzquierda - mitadAnchoJugador - 1);
                    j.getHitBox().actualizar(j.getPosicionX(), j.getPosicionY());
                    j.bloqueadoPorParedIzquierda();
                    return;
                }
            }
    }

    protected void colisionConParedDerecha(Jugador j, int jugadorPosX, int mitadAnchoJugador, int paredDerecha){
        if (j.estadoDireccion.getDireccion() < 0) {
                int bordeIzquierdoJugador = jugadorPosX - mitadAnchoJugador;

                if (bordeIzquierdoJugador < paredDerecha && jugadorPosX > paredDerecha) {
                    j.setPosicionX(paredDerecha + mitadAnchoJugador + 1);
                    j.getHitBox().actualizar(j.getPosicionX(), j.getPosicionY());
                    j.bloqueadoPorParedDerecha();
                    return;
                }
            }
    }

    protected void colisionConTecho(Jugador jugador, int jugadorPosY){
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
    
    public boolean debeSerEliminada() {
        return false; 
    }

    public void mover() {
        
    }

}