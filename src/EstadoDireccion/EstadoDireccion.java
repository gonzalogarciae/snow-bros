package EstadoDireccion;

import Grafica.ConstantesTeclado;
import Grafica.ConstantesVistas;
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
        int velocidad = jugador.getVelocidad();
        int nuevaX = jugador.getPosicionX() + direccion * velocidad;
        jugador.setPosicionX(jugador.getPosicionX() + direccion * velocidad);
        if (direccion != ConstantesTeclado.NEUTRAL) {
            if (nuevaX < 0) {
                nuevaX = 0;
            } else if (nuevaX > ConstantesVistas.PANEL_ANCHO - 100) {
                       nuevaX = ConstantesVistas.PANEL_ANCHO - 100;
            }
             jugador.setPosicionX(nuevaX);
            
        }  
    }
}
