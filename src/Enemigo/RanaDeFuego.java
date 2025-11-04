package Enemigo;
import Fabricas.*;
import Grafica.ConstantesTeclado;
import Logica.HitBox;
import Logica.Juego;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;
import Visitor.Visitor;

public class RanaDeFuego extends CongelableVisitable {

    protected int distanciaAlPiso;
    protected int puntajeEmpujado = 150;
    protected int puntajeCongelado = 300;
    protected int contadorDisparo = 0;
    protected int frecuenciaDisparo = 180; 
    protected long tiempoUltimaColisionEnemigo = 0;
    protected long tiempoEntreColisionesEnemigos = 500;
    
    public RanaDeFuego(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        distanciaAlPiso=20;
        hitbox = new HitBox(posicionX, posicionY, 71, 66); 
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
            // Rana activa: daña al jugador si no es invencible
            if (!jugador.esInvencible()) {
                jugador.setVidas(-1);
                jugador.respawn();
            }
        } else {
            // Rana congelada: puede ser empujada
            int direccionJugador = jugador.getDireccionDerecha() == 1 ? ConstantesTeclado.DERECHA : ConstantesTeclado.IZQUIERDA;
            int distancia = this.posicionX - jugador.getPosicionX();

            boolean puedeEmpujarDerecha = direccionJugador == ConstantesTeclado.DERECHA && distancia < 40 && distancia > 0;
            boolean puedeEmpujarIzquierda = direccionJugador == ConstantesTeclado.IZQUIERDA && distancia > -40 && distancia < 0;

            if (puedeEmpujarDerecha || puedeEmpujarIzquierda) {
                this.direccionEnX = direccionJugador;
                moverEmpujado(); // usa velocidad de empuje
                this.misSprites.setEstadoActual(10 + disparosRecibidos); // mantiene sprite congelado
                hitbox.actualizar(getPosicionX(), getPosicionY());
                notificarObservers();
                System.out.println("[RANA] Empujada por jugador en dirección: " + direccionJugador);
            }
        }
    }
    
    @Override
    public void verificarDisparo(Juego juego) {
        if (!juego.estaActivo()) return;
        if (contadorDisparo >= frecuenciaDisparo && !detenido) {
            contadorDisparo = 0;
            System.out.println("[RANA] ¡Intentando disparar! Dirección: " + direccionEnX);
            juego.lanzarBolaDeFuego(this, this.direccionEnX);
        }
    }

    @Override
    public void mover() {
        if(!detenido){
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

    protected void contarDisparosLanzados(){
        if (!detenido) {
            contadorDisparo++;
            if (contadorDisparo % 60 == 0) {
                System.out.println("[RANA] Contador: " + contadorDisparo + " / " + frecuenciaDisparo);
            }
        }
    }

    public void accept(Visitor c){
        c.visit(this);
    }

    public void visit(RanaDeFuego r){
        System.out.println("DemonioRojo colisionó con RanaDeFuego");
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

    public void visit(TrollAmarillo t){
       
    }

    public void visit(DemonioRojo d){
        System.out.println("DemonioRojo colisionó con RanaDeFuego");
        if (puedeColisionarConEnemigo()) {
            cambiarDireccion();
            d.cambiarDireccion();
            posicionX += 5;
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
    }

    public void visit(Fantasma f){
        
    }

    public void visit(Calabaza c){
        if (puedeColisionarConEnemigo()) {
            cambiarDireccion();
            c.cambiarDireccion();
            posicionX += 5;
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
    }

    public void visit(ProyectilDeNieve b){
        
    }

    @Override
    public void visit(Moghera m) {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Kamakichi k) {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    protected boolean puedeColisionarConEnemigo() {
        long ahora = System.currentTimeMillis();
        return (ahora - tiempoUltimaColisionEnemigo) >= tiempoEntreColisionesEnemigos;
    }

}