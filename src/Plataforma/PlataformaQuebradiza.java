package Plataforma;


import Enemigo.*;
import Fabricas.Sprites;
import Grafica.GUI;
import Logica.HitBox;
import Logica.Jugador;
import Logica.Nivel;
import Proyectil.ProyectilDeNieve;

public class PlataformaQuebradiza extends Plataforma {
    
    protected int puntaje = 300;
    protected boolean rota = false;
    protected boolean estaUsada = false;
    private int contadorFrames = 0;
    private static final int FRAMES_ANTES_DE_ROMPER = 60; // ~1 segundo a 60fps

    public PlataformaQuebradiza(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX, posicionY + distanciaAlPiso, 140, 5);
    }

    @Override
    public void visit(Jugador j) {
        if (rota) {
            return;
        }

        // Copia exacta de PlataformaEstatica
        if (j.isEstaCayendo()) {
            j.aterrizoEnSuperficie();
            j.setEnSuperficieChequeo(true);
            
            if (!estaUsada) {
                System.out.println("  *** ATERRIZANDO - DANDO PUNTOS ***");
                j.setPuntaje(puntaje);
                estaUsada = true;
            }
        } else {
            int jugadorPosY = j.getPosicionY();
            
            if (jugadorPosY <= getYSuperficie() + 20) {
                if (jugadorPosY >= getYSuperficie() - 20) {
                    j.setEnSuperficieChequeo(true);
                    
                    // Incrementar contador mientras está parado
                    if (estaUsada) {
                        contadorFrames++;
                        if (contadorFrames >= FRAMES_ANTES_DE_ROMPER) {
                            System.out.println("  *** ROMPIENDO POR TIEMPO ***");
                            rota = true;
                            return; // Salir inmediatamente
                        }
                    }
                    
                    if (j.getVelocidadY() != 0) {
                        return;
                    }
                }
            }
            
            // Colisiones con paredes (igual que PlataformaEstatica)
            int jugadorPosX = j.getPosicionX();
            int mitadAnchoJugador = j.getHitBox().getAncho() / 2;
            int margen = 5;

            int paredIzquierda = getXSuperficieParedIzquierda();
            int paredDerecha = getXSuperficieParedDerecha();

            // Pared izquierda
            if (j.estadoDireccion.getDireccion() > 0) {
                int bordeDerechoJugador = jugadorPosX + mitadAnchoJugador;
                if (bordeDerechoJugador >= paredIzquierda - margen && jugadorPosX < paredIzquierda) {
                    if (j.isEstaCayendo() && j.getVelocidadY() < 0) {
                        j.setVelocidadY(0);
                    }
                    j.setPosicionX(paredIzquierda - mitadAnchoJugador - 1);
                    j.getHitBox().actualizar(j.getPosicionX(), j.getPosicionY());
                    j.bloqueadoPorParedIzquierda();
                    return;
                }
            }

            // Pared derecha
            if (j.estadoDireccion.getDireccion() < 0) {
                int bordeIzquierdoJugador = jugadorPosX - mitadAnchoJugador;
                if (bordeIzquierdoJugador < paredDerecha && jugadorPosX > paredDerecha) {
                    j.setPosicionX(paredDerecha + mitadAnchoJugador + 1);
                    j.getHitBox().actualizar(j.getPosicionX(), j.getPosicionY());
                    j.bloqueadoPorParedDerecha();
                    return;
                }
            }

            // Colisión con techo
            if (j.getVelocidadY() > 0) {
                int mitadAltoJugador = j.getHitBox().getAlto() / 2;
                int jugadorCabezaY = jugadorPosY + mitadAltoJugador;
                int techoY = getYSuperficieTecho();
                
                if (jugadorCabezaY >= techoY - 5) {
                    j.setPosicionY(techoY);
                    j.setVelocidadY(0);
                    j.setEnSuperficieChequeo(false);
                    return;
                }
            }
        }
    }

    @Override
    public boolean debeSerEliminada() {
        return rota;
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