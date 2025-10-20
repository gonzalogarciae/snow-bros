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

    public int getDireccion()
    {
       return direccion;
    }

    public void cambiarDireccion(int dir){
        this.direccion = dir;
        System.out.println("[DEBUG] Dirección actual: " + direccion);
    }

    public void mover(){
        int velocidad = jugador.getVelocidad();
        jugador.setPosicionX(jugador.getPosicionX() + direccion * velocidad / 30);
    }
}
