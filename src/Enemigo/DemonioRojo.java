package Enemigo;

import Fabricas.Sprites;
import Grafica.ConstantesTeclado;
import Logica.*;
import Proyectil.BolaDeNieve;
import Visitor.Visitor;

public class DemonioRojo extends CongelableVisitable {
    protected int distanciaAlPiso;
    protected int puntajeEmpujado = 150;
    protected int puntajeCongelado = 300;
    
    public DemonioRojo(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        distanciaAlPiso=12;
        hitbox = new HitBox(posicionX, posicionY, 66, 59); 
    }

    public int getDistanciaAlPiso(){
        return distanciaAlPiso;
    }

    public int getPosicionY(){
        return posicionY+distanciaAlPiso;
    }

    public int getPuntajeCongelado(){
        return puntajeCongelado;
    }

    public int getPuntajeEmpujado(){
        return puntajeEmpujado;
    }

    public void mover(){
        if(!detenido){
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
            hitbox.actualizar(getPosicionX(), getPosicionY());
            notificarObservers();
        }
    }
    
    @Override
    public void visit(Jugador jugador) {
        if (!detenido) {
            if (!jugador.esInvencible()) {
                jugador.setVidas(-1);
                jugador.respawn();
            }
        } else {
            int direccionJugador = jugador.getDireccionDerecha() == 1 ? ConstantesTeclado.DERECHA : ConstantesTeclado.IZQUIERDA;
            int distancia = this.posicionX - jugador.getPosicionX();

            boolean puedeEmpujarDerecha = direccionJugador == ConstantesTeclado.DERECHA && distancia < 40 && distancia > 0;
            boolean puedeEmpujarIzquierda = direccionJugador == ConstantesTeclado.IZQUIERDA && distancia > -40 && distancia < 0;

            if (puedeEmpujarDerecha || puedeEmpujarIzquierda) {
                this.direccionEnX = direccionJugador;
                moverEmpujado(); 
                this.misSprites.setEstadoActual(10 + disparosRecibidos); 
                hitbox.actualizar(getPosicionX(), getPosicionY());
                notificarObservers();
                System.out.println("[DEMONIO] Empujada por jugador en dirección: " + direccionJugador);
            }
        }
    }

    public void visit(RanaDeFuego r){
        cambiarDireccion();
        r.cambiarDireccion();
    }

    public void visit(TrollAmarillo t){
        cambiarDireccion();
        t.cambiarDireccion();
    }

    public void visit(DemonioRojo d){
        cambiarDireccion();
        d.cambiarDireccion();
    }

    public void visit(Fantasma f){
        //hacer
    }

    public void visit(Calabaza c){
        //hacer
    }

    public void visit(BolaDeNieve b){
        //hacer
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
    public void accept(Visitor c){
        c.visit(this);
    }
}
