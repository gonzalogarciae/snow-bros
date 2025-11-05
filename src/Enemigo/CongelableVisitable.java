package Enemigo;

import Fabricas.Sprites;
import Logica.Juego;
import Logica.Nivel;
import Proyectil.BolaDeNieve;
import Visitor.Visitable;

public abstract class CongelableVisitable extends Enemigo implements Visitable {

    protected Nivel nivel;
    protected int velocidadEmpuje = 6; 
    protected boolean eliminado = false;
    
    public CongelableVisitable(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
    }

    public void sumarDisparosRecibidos(int n){
        if(disparosRecibidos<4){
            disparosRecibidos += n;
        }
    }
    
    public void marcarParaEliminacion() {
        this.eliminado = true;
    }

    public boolean debeEliminarse() {
        return eliminado;
    }

    public void congelar(int danio){
        sumarDisparosRecibidos(danio);
        detenerPor(6000);
        this.misSprites.setEstadoActual(10 + disparosRecibidos);
         if (disparosRecibidos >= 4) {
            System.out.println("Transformando en bola de nieve...");
            convertirABolaDeNieve();
        }
        notificarObservers();
    }

     public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public void verificarDisparo(Juego juego) {
      
    }

   
    public void convertirABolaDeNieve() {
        if (nivel == null) {
            System.out.println("Nivel es null, no se puede agregar bola");
            return;
        }

        BolaDeNieve bola = new BolaDeNieve(this.misSprites, this.posicionX, this.posicionY);
        bola.setEmpujable(true);
        bola.setNivel(nivel);
        nivel.agregarProyectil(bola);
        this.marcarParaEliminacion();
    }
    

    public boolean getCongelado(){
        return congelado;
    }

    public boolean setCongelado(boolean c){
        return congelado = c;
    }
}
