package Enemigo;

import Fabricas.Sprites;
import Logica.*;
import Proyectil.ProyectilDeNieve;
import Visitor.Visitor;

public class DemonioRojo extends CongelableVisitable {
    
    protected int distanciaAlPiso;

    private int pasoEscalera = 6;
    private int topeEscaleraY = 0;
    private int baseEscaleraY = 0;
    private int contadorTomarEscalera = 0;
    private int intervaloEscalera = 5;

    public DemonioRojo(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
        distanciaAlPiso = 12;
        this.puntajeCongelado = 300;
        this.puntajeEmpujado = 150;
        hitbox = new HitBox(posicionX, posicionY, 66, 49);
    }

    public int getDistanciaAlPiso() {
        return distanciaAlPiso;
    }

    public int getPosicionY() {
        return posicionY;
    }

    public int getPuntajeCongelado() {
        return puntajeCongelado;
    }

    public int getPuntajeEmpujado() {
        return puntajeEmpujado;
    }

    public void setEnEscalera(int baseEscalera, int topeEscalera) {
        enEscalera = true;
        topeEscaleraY = topeEscalera;
        baseEscaleraY = baseEscalera;
    }

    public void decisionEscalera() {
        if (subiendoEscalera || bajandoEscalera)
            return;

        contadorTomarEscalera++;
        if (contadorTomarEscalera >= 50) {
            if (random.nextDouble() < 0.8) {
                tomarEscalera();
                contadorTomarEscalera = 0;
            }

        }
    }

    void tomarEscalera() {
        boolean bajar = getPosicionY() + 5 >= topeEscaleraY;
        if (bajar) {
            subiendoEscalera = false;
            bajandoEscalera = true;
        } else {
            subiendoEscalera = true;
            bajandoEscalera = false;
        }
    }

    public void subirEscalera() {
        int nuevaY = getPosicionY() + pasoEscalera;

        System.out.println(
                "[demoniorojo] subiendo escalera. nueva posicion: " + nuevaY + "tope de escalera: " + topeEscaleraY);
        if (nuevaY >= topeEscaleraY) {

            System.out.println(" [DemonioRojo] llego al tope");
            nuevaY = topeEscaleraY;
            subiendoEscalera = false;
        }

        setPosicionY(nuevaY);
        System.out.println("[DemonioRojo] posicion seteada " + nuevaY);
    }

    public void bajarEscalera() {
        int nuevaY = getPosicionY() - pasoEscalera;

        System.out.println(
                "[demoniorojo] bajando escalera. nueva posicion: " + nuevaY + "base de escalera: " + baseEscaleraY);
        if (nuevaY <= baseEscaleraY) {

            System.out.println("llego al minimo");
            nuevaY = baseEscaleraY;
            bajandoEscalera = false;
        }

        setPosicionY(nuevaY);
        System.out.println("posicion seteada " + nuevaY);
    }

    public void mover() {
        if (detenido) {
            return;
        }

        if (enEscalera) {
            decisionEscalera();

            if (subiendoEscalera)
                subirEscalera();

            if (bajandoEscalera)
                bajarEscalera();
        }

        if (!subiendoEscalera && !bajandoEscalera) {
            contadorCambioDireccion++;
            if (contadorCambioDireccion >= intervaloAleatorio) {
                if (random.nextDouble() < 0.3) {
                    cambiarDireccion();
                }
                contadorCambioDireccion = 0;
                intervaloAleatorio = random.nextInt(200) + 100;
            }
            moverHorizontalmente();

            if (direccionEnX != direccionAnterior) {
                direccionAnterior = direccionEnX;
            }

            this.misSprites.setEstadoActual(direccionEnX);
        }

        hitbox.actualizar(getPosicionX(), getPosicionY());
        notificarObservers();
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
            if(!fueEmpujado){
                nivel.getJugador().setPuntaje(puntajeEmpujado);
                fueEmpujado = true;
            }
            empujarBolaDeNieve(jugador);
        }
    }

    public void visit(RanaDeFuego r) {
        if (congelado) {
            r.eliminarYTransformarEnFruta();
            this.eliminarYTransformarEnFruta();

        } else {
            if (puedeColisionarConEnemigo()) {
                cambiarDireccion();
                r.cambiarDireccion();
                posicionX += 5;
                tiempoUltimaColisionEnemigo = System.currentTimeMillis();
            }
        }
    }

    public void visit(TrollAmarillo t) {
        if (congelado) {
            t.eliminarYTransformarEnFruta();
            this.eliminarYTransformarEnFruta();
        } else {
            if (puedeColisionarConEnemigo()) {
                cambiarDireccion();
                t.cambiarDireccion();
                tiempoUltimaColisionEnemigo = System.currentTimeMillis();
            }
        }
    }

    public void visit(DemonioRojo d) {
        if (congelado) {
            d.eliminarYTransformarEnFruta();
            this.eliminarYTransformarEnFruta();
            d.generarPowerUpAleatorio();
           
        } else {
            if (this == d)
                return;

            if (this.posicionX <= d.posicionX && puedeColisionarConEnemigo()) {
                cambiarDireccion();
                d.cambiarDireccion();
                posicionX -= 3;
                d.posicionX += 3;
                tiempoUltimaColisionEnemigo = System.currentTimeMillis();
            }
        }
    }

    public void visit(Fantasma f) {
        if (puedeColisionarConEnemigo()) {
            cambiarDireccion();
            f.cambiarDireccion();
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
    }

    public void visit(Calabaza c) {

    }

    public void visit(ProyectilDeNieve b) {

    }

    @Override
    public void visit(Moghera m) {
    }

    @Override
    public void visit(Kamakichi k) {
    }

    @Override
    public void accept(Visitor c) {
        c.visit(this);
    }

}
