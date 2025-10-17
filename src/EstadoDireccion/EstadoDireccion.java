package EstadoDireccion;

import Grafica.ConstantesTeclado;
import Logica.Jugador;

public class EstadoDireccion {
    protected Jugador jugador;
    protected int [] derivaX;
    protected int [] derivaY;
    protected int direccionEnGrados;
    
    public EstadoDireccion(Jugador jugador){
        this.jugador = jugador;
        this.derivaX = new int [] {+3, +5, +0, -5, -5};
        this.derivaY = new int [] {+3, +3, +5, +3, +3};
        this.direccionEnGrados = 90; //Adelante
    }

    public void cambiarDireccion(int direccion){
        if (direccion == ConstantesTeclado.DERECHA){
            direccionEnGrados -=30;
            direccionEnGrados = (direccionEnGrados == 0 ? 30 : direccionEnGrados);
        }else{
            if (direccion == ConstantesTeclado.IZQUIERDA){
                direccionEnGrados +=30;
                direccionEnGrados = (direccionEnGrados == 180 ? 150 : direccionEnGrados);
            }   
        }
    }

    public int getDireccionEnGrados(){
        return direccionEnGrados;
    }

    public void mover(){
        jugador.setPosicionX( jugador.getPosicionX() + getDerivaX() * jugador.getVelocidad() / 30);
        jugador.setPosicionY( jugador.getPosicionY() + getDerivaY() * jugador.getVelocidad() / 30);
    }

    protected int getDerivaX(){
        int indice = getIndiceSegunGrados();
        return derivaX[indice];
    }

    protected int getDerivaY(){
        int indice = getIndiceSegunGrados();
        return derivaY[indice];
    }

     protected int getIndiceSegunGrados(){
        return (direccionEnGrados/30)-1;
    }
}
