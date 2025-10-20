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

    public int getDireccion()
    {
       return direccion;
    }

    public void cambiarDireccion(int dir){
        this.direccion = dir;
        System.out.println("[DEBUG] Dirección actual: " + direccion);
    }

    public void mover(){
       /* int velocidad = jugador.getVelocidad();
        jugador.setPosicionX(jugador.getPosicionX() + direccion * velocidad);*/
        if (direccion != ConstantesTeclado.NEUTRAL) {
            int velocidad = jugador.getVelocidad();
            int nuevaX = jugador.getPosicionX() + (direccion * velocidad);
            
            // Verificar límites del mapa (ajusta según tu nivel)
            if (nuevaX >= 0 && nuevaX <= (ConstantesVistas.PANEL_ANCHO - 50)) {
                jugador.setPosicionX(nuevaX);
            }
     
           }   }
   }
