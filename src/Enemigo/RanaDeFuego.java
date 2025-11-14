package Enemigo;

import Fabricas.*;
import Logica.HitBox;
import Logica.Juego;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;
import Visitor.Visitor;

public class RanaDeFuego extends CongelableVisitable {

    protected int distanciaAlPiso;
    protected int contadorDisparo = 0;
    protected int frecuenciaDisparo = 180;

    public RanaDeFuego(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
        distanciaAlPiso = 20;
        this.puntajeEmpujado = 150;
        this.puntajeCongelado = 300;
        hitbox = new HitBox(posicionX, posicionY, 71, 66);
        System.out.println("posicionY: " + getPosicionY());
    }

    public int getDistanciaAlPiso() {
        return distanciaAlPiso;
    }

    @Override
    public void visit(Jugador jugador) {
        if (!detenido) {
            if (!jugador.esInvencible()) {
                jugador.setVidas(-1);
                jugador.respawn();
            }
        }

        if (congelado) {
            if (!fueEmpujado) {
                nivel.getJugador().setPuntaje(puntajeEmpujado);
                fueEmpujado = true;
            }
            empujarBolaDeNieve(jugador);
        }
    }

    @Override
    public void verificarDisparo(Juego juego) {
        if (!juego.estaActivo())
            return;
        if (contadorDisparo >= frecuenciaDisparo && !detenido) {
            contadorDisparo = 0;
            juego.lanzarBolaDeFuego(this, this.direccionEnX);
        }
    }

    @Override
    public void mover() {
        if (!detenido) {
            contadorCambioDireccion++;
            if (contadorCambioDireccion >= intervaloAleatorio) {
                if (random.nextDouble() < 0.3) {
                    cambiarDireccion();
                }
                contadorCambioDireccion = 0;
                intervaloAleatorio = random.nextInt(100) + 100;
            }
            moverHorizontalmente();

            if (direccionEnX != direccionAnterior) {
                direccionAnterior = direccionEnX;
            }

            this.misSprites.setEstadoActual(direccionEnX);
            hitbox.actualizar(getPosicionX(), getPosicionY());
            notificarObservers();
            contarDisparosLanzados();
        }

    }

    protected void contarDisparosLanzados() {
        if (!detenido) {
            contadorDisparo++;
            if (contadorDisparo % 60 == 0) {
            }
        }
    }

    @Override
    public void accept(Visitor c) {
        c.visit(this);
    }

    @Override
    public void visit(RanaDeFuego r) {
        if (congelado) {
            r.eliminarYTransformarEnFruta();
            this.eliminarYTransformarEnFruta();
            r.generarPowerUpAleatorio();
        } else {
            if (this == r)
                return;

            if (this.posicionX <= r.posicionX && puedeColisionarConEnemigo()) {
                cambiarDireccion();
                r.cambiarDireccion();
                posicionX -= 3;
                r.posicionX += 3;
                tiempoUltimaColisionEnemigo = System.currentTimeMillis();
            }
        }
    }

    @Override
    public void visit(TrollAmarillo t) {
        if (congelado) {
            t.eliminarYTransformarEnFruta();
            this.eliminarYTransformarEnFruta();
            t.generarPowerUpAleatorio();
        } else {
            if (puedeColisionarConEnemigo()) {
                cambiarDireccion();
                t.cambiarDireccion();
                posicionX += 5;
                tiempoUltimaColisionEnemigo = System.currentTimeMillis();
            }
        }
    }

    @Override
    public void visit(DemonioRojo d) {
        if (congelado) {
            d.eliminarYTransformarEnFruta();
            this.eliminarYTransformarEnFruta();
            d.generarPowerUpAleatorio();
        } else {
            if (puedeColisionarConEnemigo()) {
                cambiarDireccion();
                d.cambiarDireccion();
                posicionX += 5;
                tiempoUltimaColisionEnemigo = System.currentTimeMillis();
            }
        }
    }

    @Override
    public void visit(Fantasma f) {
    }

    @Override
    public void visit(Calabaza c) {
        if (puedeColisionarConEnemigo()) {
            cambiarDireccion();
            c.cambiarDireccion();
            posicionX += 5;
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
    }

    @Override
    public void visit(ProyectilDeNieve b) {
    }

    @Override
    public void visit(Moghera m) {
    }

    @Override
    public void visit(Kamakichi k) {
    }

}
