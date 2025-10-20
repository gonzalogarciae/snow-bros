package EstadoDireccion;

import Grafica.ConstantesTeclado;
import Logica.Jugador;

public class EstadoDireccion {
    protected Jugador jugador;
    protected int direccion; // -1=left, 0=neutral, 1=right

    public EstadoDireccion(Jugador jugador){
        this.jugador = jugador;
        this.direccion = ConstantesTeclado.NEUTRAL;
    }

    public int getDireccion() {
        return direccion;
    }

    public void cambiarDireccion(int dir){
        this.direccion = dir;
    }

    public void mover(){
        // Move linearly: currentX += direction * speed
        jugador.setPosicionX(jugador.getPosicionX() + direccion * jugador.getVelocidad());
    }
}
