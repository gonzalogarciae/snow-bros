package Proyectil;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Logica.Nivel;

public class BolaDeNieve extends Proyectil {

    private int estado;
    private Nivel nivel;
    private boolean activa = true;

    public BolaDeNieve(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX, posicionY, 50, 50);
    }

    @Override
    public void visit(Jugador j) {
        if (!esEmpujable) return;

        int direccionJugador = j.getDireccionDerecha() == 1 ? 1 : -1;
        int distancia = this.posicionX - j.getPosicionX();

        boolean puedeEmpujarDerecha = direccionJugador == 1 && distancia < 40 && distancia > 0;
        boolean puedeEmpujarIzquierda = direccionJugador == -1 && distancia > -40 && distancia < 0;

        if (puedeEmpujarDerecha) {
            empujar(1);
            j.setPuntaje(150); 
            System.out.println("[BOLA DE NIEVE] Empujada a la DERECHA");
        } else if (puedeEmpujarIzquierda) {
            empujar(-1);
            j.setPuntaje(150);
            System.out.println("[BOLA DE NIEVE] Empujada a la IZQUIERDA");
        }
    }

    @Override
    public void visit(RanaDeFuego r) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(TrollAmarillo t) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(DemonioRojo d) {
        System.out.println("CHOCA CON DEMONIO ROJO");
    }

    @Override
    public void visit(Fantasma f) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Calabaza c) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Moghera m) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(Kamakichi k) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public void visit(ProyectilDeNieve b) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    
}
