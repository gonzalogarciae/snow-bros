package Enemigo;
import Fabricas.*;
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
    
    public RanaDeFuego(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        distanciaAlPiso=20;
        hitbox = new HitBox(posicionX, posicionY, 71, 66); 
    }

    public int getDistanciaAlPiso(){
        return distanciaAlPiso;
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
        }

        if(congelado){
            empujarBolaDeNieve(jugador);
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
        if(congelado){
            nivel.eliminarEnemigo(r);
            nivel.eliminarCongelableVisitable(r);
            nivel.eliminarEnemigo(this);
            nivel.eliminarCongelableVisitable(this);
        } else {
            if (this == r) return;

            if (this.posicionX <= r.posicionX && puedeColisionarConEnemigo()) {
                cambiarDireccion();
                r.cambiarDireccion();
                posicionX -= 3;
                r.posicionX += 3;
                tiempoUltimaColisionEnemigo = System.currentTimeMillis();
            }
        }
    }

    public void visit(TrollAmarillo t){
        if(congelado){
            nivel.eliminarEnemigo(t);
            nivel.eliminarCongelableVisitable(t);
            nivel.eliminarEnemigo(this);
            nivel.eliminarCongelableVisitable(this);
        } else {
            if (puedeColisionarConEnemigo()) {
                cambiarDireccion();
                t.cambiarDireccion();
                posicionX += 5;
                tiempoUltimaColisionEnemigo = System.currentTimeMillis();
            }
        }
    }

    public void visit(DemonioRojo d){
        if(congelado){
            nivel.eliminarEnemigo(d);
            nivel.eliminarCongelableVisitable(d);
            nivel.eliminarEnemigo(this);
            nivel.eliminarCongelableVisitable(this);
        } else {
            if (puedeColisionarConEnemigo()) {
                cambiarDireccion();
                d.cambiarDireccion();
                posicionX += 5;
                tiempoUltimaColisionEnemigo = System.currentTimeMillis();
            }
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

}