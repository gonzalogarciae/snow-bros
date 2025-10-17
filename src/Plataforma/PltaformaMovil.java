package Plataforma;

import Fabricas.Sprites;

public class PltaformaMovil extends Plataforma{

    public PltaformaMovil(Sprites sprites, int posicionX, int posicionY, int puntaje){
        super(sprites, posicionX, posicionY);
        puntaje = 200;
    }    
}