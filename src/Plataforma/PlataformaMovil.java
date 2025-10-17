package Plataforma;

import Fabricas.Sprites;

public class PlataformaMovil extends Plataforma{

    public PlataformaMovil(Sprites sprites, int posicionX, int posicionY, int puntaje){
        super(sprites, posicionX, posicionY);
        puntaje = 200;
    }    
}