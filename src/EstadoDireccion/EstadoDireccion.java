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
        this.direccionEnGrados = 90; //neutral
    }

public void cambiarDireccion(int direccion) {
    if (direccion == ConstantesTeclado.DERECHA) {
        direccionEnGrados = 0;
    } else if (direccion == ConstantesTeclado.IZQUIERDA) {
        direccionEnGrados = 180;
    }

    System.out.println("[DEBUG] Dirección actual: " + direccionEnGrados + "°");
}

    public int getDireccionEnGrados(){
        return direccionEnGrados;
    }

public void mover(){
        int deltaX = 0;


        if (direccionEnGrados == 0) deltaX = +1;      // mover derecha
        else if (direccionEnGrados == 180) deltaX = -1; // mover izquierda

        jugador.setPosicionX(jugador.getPosicionX() + deltaX * jugador.getVelocidad() / 30);

        System.out.println("[DEBUG] Mover -> Δx: " + deltaX);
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
