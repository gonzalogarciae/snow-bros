package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Juego;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;
import Visitor.Visitor;

public class Kamakichi extends Jefe {
    protected int contadorDisparo=0;
    protected int frecuenciaDisparo= 100;
    
    public Kamakichi(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX, posicionY, 350, 195);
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
        moverVerticalmente();

        if (direccionEnX != direccionAnterior) {
            direccionAnterior = direccionEnX;
        }

        this.misSprites.setEstadoActual(0);
        hitbox.actualizar(getPosicionX(), getPosicionY());
        notificarObservers();
        contarDisparosLanzados();
        }
    }
    

    @Override
    public void verificarDisparo(Juego juego) {
        if (!juego.estaActivo()) return;
        if (contadorDisparo >= frecuenciaDisparo && !detenido) {
            contadorDisparo = 0;
            System.out.println("[KAMIKACHI] ¡Intentando disparar! Dirección: " + direccionEnX);
            juego.lanzarBomba(this, this.direccionEnX);
        }
    }

    @Override
    public void visit(Jugador jugador) {
        if(!jugador.esInvencible()){
            jugador.setVidas(-1);
            jugador.respawn();
        }
    }

    public void visit(ProyectilDeNieve b){
        //hacer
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

    public void accept(Visitor c) {
        c.visit(this);
    }
}