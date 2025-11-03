package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.BolaDeNieve;

public class Fantasma extends Enemigo {

    protected int distanciaAlPiso;
    protected int puntajeEmpujado = 0;
    protected int puntajeCongelado = 0;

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
        //hacer
    }

    public void visit(TrollAmarillo t){
        //hacer
    }

    public void visit(DemonioRojo d){
        //hacer
    }

    public void visit(Fantasma f){
        //hacer
    }

    public void visit(Calabaza c){
        //hacer
    }

    public void visit(Moghera m) {
        // TODO 
    }

    public void visit(Kamakichi k) {
        // TODO 
    }

    public void visit(BolaDeNieve b) {
        // TODO 
    }

}