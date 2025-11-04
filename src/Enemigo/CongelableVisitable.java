package Enemigo;

import Fabricas.Sprites;
import Logica.Juego;
import Logica.Nivel;
import Visitor.Visitable;

public abstract class CongelableVisitable extends Enemigo implements Visitable {

    protected Nivel nivel;
    protected int velocidadEmpuje = 6; 

    public CongelableVisitable(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
    }

    public void sumarDisparosRecibidos(int n){
        if(disparosRecibidos<4){
            disparosRecibidos += n;
        }
    }
    
    public void congelar(int danio){
        sumarDisparosRecibidos(danio);
        detenerPor(4000);
        this.misSprites.setEstadoActual(10 + disparosRecibidos);
        notificarObservers();
    }

     public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public void verificarDisparo(Juego juego) {
      
    }

    public void moverEmpujado() {
        setPosicionX(getPosicionX() + direccionEnX * velocidadEmpuje);
        hitbox.actualizar(getPosicionX(), getPosicionY());
        notificarObservers();
    }

    public void convertirABolaDeNieve(){
        
    }

    public boolean getCongelado(){
        return congelado;
    }

    public boolean setCongelado(boolean c){
        return congelado = c;
    }
}
