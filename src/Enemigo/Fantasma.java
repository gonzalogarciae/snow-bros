package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;

public class Fantasma extends Enemigo {

    protected int distanciaAlPiso;
    protected int puntajeEmpujado = 0;
    protected int puntajeCongelado = 0;
    protected long tiempoUltimaColisionEnemigo = 0;
    protected long tiempoEntreColisionesEnemigos = 500;


    public Fantasma(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        distanciaAlPiso=15;
        hitbox = new HitBox(posicionX, posicionY, 110, 74); 
    }
    
    public int getDistanciaAlPiso(){
        return distanciaAlPiso;
    }

    public int getPosicionY(){
        return posicionY+distanciaAlPiso;
    }

    public void mover(){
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

    public void visit(Jugador jugador){
        if(!jugador.esInvencible()){
            jugador.setVidas(-1);
            jugador.respawn();
        }
    }

    public void visit(RanaDeFuego r){
       if (puedeColisionarConEnemigo()) {
            cambiarDireccion();
            r.cambiarDireccion();
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
    }

    public void visit(TrollAmarillo t){
        //hacer
    }

    public void visit(DemonioRojo d){
        //hacer
    }

    public void visit(Fantasma f){
        System.out.println("DemonioRojo colisionó con RanaDeFuego");
        if (this == f) 
            return; // evita colisión consigo mismo

        // Solo el Demonio con menor posición X procesa la colisión
        if (this.posicionX <= f.posicionX && puedeColisionarConEnemigo()) {
            cambiarDireccion();
            f.cambiarDireccion();
            posicionX -= 3;
            f.posicionX += 3;
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
    }

    public void visit(Calabaza c){
        if (puedeColisionarConEnemigo()) {
            cambiarDireccion();
            c.cambiarDireccion();
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
    }

    public void visit(Moghera m) {
        // TODO 
    }

    public void visit(Kamakichi k) {
        // TODO 
    }

    public void visit(ProyectilDeNieve b) {
        // TODO 
    }

    protected boolean puedeColisionarConEnemigo() {
        long ahora = System.currentTimeMillis();
        return (ahora - tiempoUltimaColisionEnemigo) >= tiempoEntreColisionesEnemigos;
    }


}