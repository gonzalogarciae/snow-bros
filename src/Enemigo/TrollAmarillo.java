package Enemigo;

import Fabricas.Sprites;
import Grafica.ConstantesTeclado;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;
import Visitor.Visitor;

public class TrollAmarillo extends CongelableVisitable {

    protected int distanciaAlPiso;
    protected int puntajeEmpujado = 300;
    protected int puntajeCongelado = 500;
     protected long tiempoUltimaColisionEnemigo = 0;
    protected long tiempoEntreColisionesEnemigos = 500;


    public TrollAmarillo(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        distanciaAlPiso=20;
        hitbox = new HitBox(posicionX, posicionY, 98, 71); 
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
                System.out.println("[TROLL AMARILLO] Empujado por jugador en dirección: " + direccionJugador);
            }
        }
    }

    public void accept(Visitor c){
        c.visit(this);
    }
  public void visit(RanaDeFuego r){
           System.out.println("DemonioRojo colisionó con RanaDeFuego");
     
    if (puedeColisionarConEnemigo()) {
        cambiarDireccion();
        r.cambiarDireccion();
        posicionX += 5;
        tiempoUltimaColisionEnemigo = System.currentTimeMillis();
    }
    }

    public void visit(TrollAmarillo t){
           System.out.println("DemonioRojo colisionó con RanaDeFuego");
        if (this == t) return; 
        if (this.posicionX <= t.posicionX && puedeColisionarConEnemigo()) {
        cambiarDireccion();
        t.cambiarDireccion();
        posicionX -= 3;
        t.posicionX += 3;
        tiempoUltimaColisionEnemigo = System.currentTimeMillis();
     }
    }

    public void visit(DemonioRojo d){
         
    }

    public void visit(Fantasma f){
        //hacer
    }

    public void visit(Calabaza c){
        //hacer
    }

    public void visit(ProyectilDeNieve b){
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
     protected boolean puedeColisionarConEnemigo() {
      long ahora = System.currentTimeMillis();
      return (ahora - tiempoUltimaColisionEnemigo) >= tiempoEntreColisionesEnemigos;
   }

}