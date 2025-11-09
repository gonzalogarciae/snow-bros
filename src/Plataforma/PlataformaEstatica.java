package Plataforma;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;

public class PlataformaEstatica extends Plataforma {

    boolean resbaladiza = false;

    public PlataformaEstatica(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX, posicionY + distanciaAlPiso, 25, 5);
    }

    public void setResbaladiza(boolean resbaladiza) {
        this.resbaladiza = resbaladiza;
    }

    public void visit(Jugador j) {
        if (resbaladiza)
            j.corriendo(1, 2);
        colisionConEntidad(j);
    }

    // estaria bueno hacer esto mas general para tambien incluir enemigos que se
    // muevan igual q el jugador
    protected void colisionConEntidad(Jugador j) {
        if (j.isEstaCayendo() || j.subiendoEscalera) {
            System.out.println("ha tocado superficie de una plataforma no deberia poder bajaer mas");
            j.bajarPorEscalera = false;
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
            int margen = 5; // margen lateral

            int paredIzquierda = getXSuperficieParedIzquierda();
            int paredDerecha = getXSuperficieParedDerecha();

            // Pared izquierda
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

            // pared Derecha
            if (j.estadoDireccion.getDireccion() < 0) { // Moviéndose a la izquierda
                int bordeIzquierdoJugador = jugadorPosX - mitadAnchoJugador;

                if (bordeIzquierdoJugador < paredDerecha && jugadorPosX > paredDerecha) {
                    j.setPosicionX(paredDerecha + mitadAnchoJugador + 1);
                    j.getHitBox().actualizar(j.getPosicionX(), j.getPosicionY());
                    j.bloqueadoPorParedDerecha();
                    return;
                }
            }
            // colision con techo
            if (j.getVelocidadY() > 0) {

                int mitadAltoJugador = j.getHitBox().getAlto() / 2;
                int jugadorCabezaY = jugadorPosY + mitadAltoJugador;
                int techoY = getYSuperficieTecho();

                if (jugadorCabezaY >= techoY - 5) {
                    j.setPosicionY(techoY);
                    j.setVelocidadY(0);
                    j.setEnSuperficieChequeo(false);
                    System.out.println("[TECHO] Chocó con techo en Y=" + j.getPosicionY());
                    return;
                }
            }
        }

    }

    @Override
    public void visit(RanaDeFuego r) {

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
