package Enemigo;

import Fabricas.Sprites;
import Logica.Jugador;
import Proyectil.BolaDeNieve;

public class Moghera extends Jefe {

    public Moghera(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY, 5000, 1000, 0);
    }

    public void visit(Jugador j){
        //hacer
    }

    public void visit(BolaDeNieve b){
        //hacer
    }
}