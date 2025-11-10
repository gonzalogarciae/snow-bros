package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Juego;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;
import Visitor.Visitor;

public class Moghera extends Jefe {

    protected int distanciaAlPiso;

    public Moghera(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        this.distanciaAlPiso = 15;
        enSuelo = false;
        estaCayendo = true;
        this.puntajeEmpujado = 5000;
        this.puntajeCongelado = 1000;
        hitbox = new HitBox(posicionX, posicionY, 142, 100);
    }

    public int getDistanciaAlPiso(){
        return distanciaAlPiso;
    }

    @Override
    public int getPosicionY(){
        return posicionY + distanciaAlPiso;
    }

    public int getPuntajeCongelado(){
        return puntajeCongelado;
    }

    @Override
    public void mover(){
       if (detenido) return;

        setEnSuelo(false);         
        actualizarFisica();        

        contadorCambioDireccion++;
        if (contadorCambioDireccion >= intervaloAleatorio) {
            if (random.nextDouble() < 0.3) {
                cambiarDireccion();
            }
            contadorCambioDireccion = 0;
            intervaloAleatorio = random.nextInt(200) + 100;
        }
        moverVerticalmente();
        moverHorizontalmente();

        if (direccionEnX != direccionAnterior) {
            direccionAnterior = direccionEnX;
        }

        misSprites.setEstadoActual(direccionEnX);
        hitbox.actualizar(getPosicionX(), getPosicionY());
        notificarObservers();
    }

    @Override
    public void verificarDisparo(Juego juego) {
        if (!juego.estaActivo()) return;
        if (contadorDisparo >= frecuenciaDisparo && !detenido) {
            contadorDisparo = 0;
            System.out.println("[RANA] ¡Intentando disparar! Dirección: " + direccionEnX);
            juego.lanzarBolaDeFuego(this, -1);
        }
    }

    @Override
    public void visit(Jugador jugador) {
        if(!jugador.esInvencible()){
            jugador.setVidas(-1);
            jugador.respawn();
        }
    }

    @Override
    public void accept(Visitor c) {
        c.visit(this);
    }

    @Override
    public void visit(ProyectilDeNieve b){

    }

    @Override
    public void visit(RanaDeFuego r) {
        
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
}