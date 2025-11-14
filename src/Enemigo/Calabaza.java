package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Juego;
import Logica.Jugador;
import Logica.Nivel;
import Proyectil.ProyectilDeNieve;
import Visitor.Visitor;

public class Calabaza extends CongelableVisitable {

    protected long tiempoAparicion = 10000;
    protected long tiempoParaMorir = 25000;
    protected long tiempoCreacion;
    protected boolean pausado = true;
    protected boolean aparecio = false;
    protected boolean fantasmaGenerado = false;
    protected int fantasmasGenerados = 0;
    protected int maxFantasmas = 3;
    protected long intervaloEntreFantasmas = 5000; 
    protected long tiempoUltimoFantasma = 0;

    public Calabaza(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX, posicionY, 50, 100);
        this.tiempoCreacion = System.currentTimeMillis();
        this.tiempoEntreColisionesEnemigos = 500;
        this.tiempoUltimaColisionEnemigo = 0;
        this.puntajeCongelado = 400;
    }

    @Override
    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    protected void verificarAparicion() {
        if (!aparecio && System.currentTimeMillis() - tiempoCreacion >= tiempoAparicion) {
            aparecio = true;
            pausado = false;
        }
        if (aparecio && fantasmasGenerados >= maxFantasmas) {
            if (System.currentTimeMillis() - tiempoCreacion >= tiempoParaMorir) {
                nivel.eliminarEnemigo(this);
                nivel.eliminarCongelableVisitable(this);
            }
        }
    }

   @Override
    public void verificarDisparo(Juego juego) {
        if (aparecio && !detenido && fantasmasGenerados < maxFantasmas) {
            long tiempoActual = System.currentTimeMillis();
            if (fantasmasGenerados == 0) {
                juego.generarFantasma(this, direccionEnX);
                fantasmasGenerados++;
                tiempoUltimoFantasma = tiempoActual;
            }
            else if (tiempoActual - tiempoUltimoFantasma >= intervaloEntreFantasmas) {
                juego.generarFantasma(this, direccionEnX);
                fantasmasGenerados++;
                tiempoUltimoFantasma = tiempoActual;
            }
        }
    }

    @Override
    public void mover() {
        verificarAparicion();
        if (!aparecio || detenido)
            return;

        contadorCambioDireccion++;

        if (contadorCambioDireccion >= intervaloAleatorio) {
            if (random.nextDouble() < 0.3) {
                cambiarDireccion();
            }
            contadorCambioDireccion = 0;
            intervaloAleatorio = random.nextInt(200) + 100;
        }

        moverHorizontalmente();
        moverVerticalmente();

        if (direccionEnX != direccionAnterior) {
            direccionAnterior = direccionEnX;
        }

        this.misSprites.setEstadoActual(direccionEnX);
        hitbox.actualizar(getPosicionX(), getPosicionY());
        notificarObservers();
    }

    @Override
    public boolean debeDibujarse() {
        return aparecio;
    }

    @Override
    public void congelar(int estado) {
        if (estado == 1) {
            detenerPor(2000);
        } else {
            detenerPor(4000);
        }
    }

    public void lanzarHabilidad() {

    }

    @Override
    public void visit(Jugador jugador) {
        if (!detenido) {
            if (!pausado && !jugador.esInvencible()) {
                jugador.setVidas(-1);
                jugador.respawn();
            }
        }

    }

    @Override
    public void visit(TrollAmarillo t) {
        if (puedeColisionarConEnemigo()) {
            cambiarDireccion();
            t.cambiarDireccion();
            posicionX += 5;
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
    }

    @Override
    public void visit(DemonioRojo d) {
        if (puedeColisionarConEnemigo()) {
            cambiarDireccion();
            d.cambiarDireccion();
            posicionX += 5;
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
    }

    @Override
    public void visit(Fantasma f) {

    }

    @Override
    public void visit(Calabaza c) {
        if (this == c)
            return;
        if (this.posicionX <= c.posicionX && puedeColisionarConEnemigo()) {
            cambiarDireccion();
            c.cambiarDireccion();
            posicionX -= 3;
            c.posicionX += 3;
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

    @Override
    public void visit(RanaDeFuego r) {
    }

    @Override
    public void accept(Visitor c) {
        c.visit(this);
    }

}
