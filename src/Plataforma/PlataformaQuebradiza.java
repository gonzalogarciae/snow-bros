package Plataforma;


import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;

public class PlataformaQuebradiza extends Plataforma {
    
    protected int puntaje = 300;
    protected boolean rota = false;
    protected boolean estaUsada = false;
    protected int contadorFrames = 0;
    protected static final int FRAMES_ANTES_DE_ROMPER = 10; 

    public PlataformaQuebradiza(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX, posicionY + distanciaAlPiso, 140, 5);
    }

    @Override
    public void visit(Jugador jugador) {
        if (rota) {
            return;
        }
        colisionConEntidad(jugador);
    }

    private void colisionConEntidad(Jugador jugador){
        if (jugador.isEstaCayendo()) {
            jugador.aterrizoEnSuperficie();
            jugador.setEnSuperficieChequeo(true);
            
            if (!estaUsada) {
                jugador.setPuntaje(puntaje);
                estaUsada = true;
            }
        } else {
            int jugadorPosY = jugador.getPosicionY();
            
            if (jugadorPosY <= getYSuperficie() + 20) {
                if (jugadorPosY >= getYSuperficie() - 20) {
                    jugador.setEnSuperficieChequeo(true);
                    
                    if (estaUsada) {
                        contadorFrames++;
                        if (contadorFrames >= FRAMES_ANTES_DE_ROMPER) {
                            rota = true;
                            return; 
                        }
                    }
                    
                    if (jugador.getVelocidadY() != 0) {
                        return;
                    }
                }
            }
            
            int jugadorPosX = jugador.getPosicionX();
            int mitadAnchoJugador = jugador.getHitBox().getAncho() / 2;
            colisionConParedIzquierda(jugador, jugadorPosX, mitadAnchoJugador, mitadAnchoJugador);
            colisionConParedDerecha(jugador, jugadorPosX, mitadAnchoJugador, mitadAnchoJugador);
            colisionConTecho(jugador, jugadorPosY);
        }
    }

    @Override
    public boolean debeSerEliminada() {
        return rota;
    }

    @Override
    public void visit(RanaDeFuego r) {

    }

    @Override
    public void visit(TrollAmarillo t) {

    }

    @Override
    public void visit(DemonioRojo d) {

    }

    @Override
    public void visit(Fantasma f) {

    }

    @Override
    public void visit(Calabaza c) {

    }

    @Override
    public void visit(Moghera m) {

    }

    @Override
    public void visit(Kamakichi k) {

    }

    @Override
    public void visit(ProyectilDeNieve b) {

    }

}