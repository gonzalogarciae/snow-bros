package Plataforma;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;

public class PlataformaEstatica extends Plataforma {

    protected boolean resbaladiza = false;

    public boolean izquierdaAire = false;
    public boolean derechaAire = false;

    private long ultimoCambioDireccion = 0;
    private final long COOLDOWN_CAMBIO = 2000; // ms, ajustar si querés

    public PlataformaEstatica(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX, posicionY + distanciaAlPiso, 25, 5);
    }

    public void setResbaladiza(boolean resbaladiza) {
        this.resbaladiza = resbaladiza;
    }

    public void visit(Jugador j) {
        if (resbaladiza)
            j.corriendo(1, 1);
        colisionConEntidad(j);
    }

    protected void colisionConEntidad(Jugador j) {
        if (j.isEstaCayendo() || j.getSubiendoEscalera()) {
            j.setBajarPorEscalera(false);
            j.aterrizoEnSuperficie();
            j.setEnSuperficieChequeo(true);
        } else {
            int jugadorPosY = j.getPosicionY();
            if (jugadorPosY <= getYSuperficie() + 20)
                if (jugadorPosY >= getYSuperficie() - 20) {
                    j.setEnSuperficieChequeo(true);
                    if (j.getVelocidadY() != 0) {
                        return;
                    }
                }

            int jugadorPosX = j.getPosicionX();
            int mitadAnchoJugador = j.getHitBox().getAncho() / 2;
            int paredIzquierda = getXSuperficieParedIzquierda();
            int paredDerecha = getXSuperficieParedDerecha();
            colisionConParedIzquierda(j, jugadorPosX, mitadAnchoJugador, paredIzquierda);
            colisionConParedDerecha(j, jugadorPosX, mitadAnchoJugador, paredDerecha);
            colisionConTecho(j, jugadorPosY);
        }

    }

    @Override
    public void visit(RanaDeFuego r) {
        if (izquierdaAire || derechaAire) {
            if (puedeCambiarDireccion()) {
                r.cambiarDireccion();
            }
        }
    }

    @Override
    public void visit(TrollAmarillo t) {
        if (t.enemigoEstaCayendo()) {
            int trollBaseY = t.getPosicionY();
            int plataformaY = getYSuperficie();
            int margenY = 10;

            if (Math.abs(trollBaseY - plataformaY) <= margenY) {
                int trollMitadAncho = t.getHitBox().getAncho() / 2;
                int trollIzquierda = t.getPosicionX() - trollMitadAncho;
                int trollDerecha = t.getPosicionX() + trollMitadAncho;

                int paredIzquierda = getXSuperficieParedIzquierda();
                int paredDerecha = getXSuperficieParedDerecha();

                if (trollDerecha >= paredIzquierda && trollIzquierda <= paredDerecha) {
                    t.setPosicionY(plataformaY - t.getDistanciaAlPiso());
                    t.setVelocidadY(0);
                    t.setEnSuelo(true);
                    t.setEstaCayendo(false);
                    t.getHitBox().actualizar(t.getPosicionX(), t.getPosicionY());
                }
            }
        }
    }

    @Override
    public void visit(DemonioRojo d) {
        if (izquierdaAire || derechaAire) {
            if (puedeCambiarDireccion()) {
                d.cambiarDireccion();
            }
        }

        // int margen = 10;
        // int margenIzquierdo = getPosicionX() + margen;
        // int margenDerecho = getPosicionX() + getHitBox().getAncho() - margen;

        // System.out.println("Demonio posicion: " + posicionDelDemonio);
        // System.out.println("Margen izquierdo: " + margenIzquierdo);
        // System.out.println("Margen derecho: " + margenDerecho);

        // if (posicionDelDemonio >= margenIzquierdo)
        // d.cambiarDireccion();

        // if (posicionDelDemonio >= margenDerecho)
        // d.cambiarDireccion();
    }

    private boolean puedeCambiarDireccion() {
        long ahora = System.currentTimeMillis();
        if (ahora - ultimoCambioDireccion >= COOLDOWN_CAMBIO) {
            ultimoCambioDireccion = ahora;
            return true;
        }
        return false;
    }

    @Override
    public void visit(Fantasma f) {

    }

    @Override
    public void visit(Calabaza c) {

    }

    @Override
    public void visit(Moghera moghera) {
        if (moghera.enemigoEstaCayendo()) {
            int mogheraBaseY = moghera.getPosicionY();
            int plataformaY = getYSuperficie();
            int margenY = 10;

            if (Math.abs(mogheraBaseY - plataformaY) <= margenY) {
                int mogheraMitadAncho = moghera.getHitBox().getAncho() / 2;
                int mogheraIzquierda = moghera.getPosicionX() - mogheraMitadAncho;
                int mogheraDerecha = moghera.getPosicionX() + mogheraMitadAncho;

                int paredIzquierda = getXSuperficieParedIzquierda();
                int paredDerecha = getXSuperficieParedDerecha();

                if (mogheraDerecha >= paredIzquierda && mogheraIzquierda <= paredDerecha) {
                    moghera.setPosicionY(plataformaY - moghera.getDistanciaAlPiso());
                    moghera.setVelocidadY(0);
                    moghera.setEnSuelo(true);
                    moghera.setEstaCayendo(false);
                    moghera.getHitBox().actualizar(moghera.getPosicionX(), moghera.getPosicionY());
                }
            }
        }
    }

    @Override
    public void visit(Kamakichi k) {

    }

    @Override
    public void visit(ProyectilDeNieve b) {

    }

}
