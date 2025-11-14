package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Logica.Nivel;
import Proyectil.ProyectilDeNieve;

public class Fantasma extends Enemigo {

    protected int distanciaAlPiso;
    protected long tiempoCreacion;
    protected long tiempoParaMorir = 20000;

    public Fantasma(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
        distanciaAlPiso = 15;
        hitbox = new HitBox(posicionX, posicionY, 110, 74);

        this.enSuelo = true;

        this.tiempoCreacion = System.currentTimeMillis();
    }

    public int getDistanciaAlPiso() {
        return distanciaAlPiso;
    }

    @Override
    public int getPosicionY() {
        return posicionY + distanciaAlPiso;
    }

    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    protected void verificarAparicion() {
        if (System.currentTimeMillis() - tiempoCreacion >= tiempoParaMorir) {
            nivel.eliminarEnemigo(this);
        }
    }

    @Override
    public void mover() {

        verificarAparicion();
        if (!detenido) {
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
    }

    @Override
    public void actualizarFisica() {

    }

    @Override
    public void visit(Jugador jugador) {
        if (!jugador.esInvencible()) {
            jugador.setVidas(-1);
            jugador.respawn();
        }
    }

    @Override
    public void visit(RanaDeFuego r) {
        if (puedeColisionarConEnemigo()) {
            cambiarDireccion();
            r.cambiarDireccion();
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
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
