package Plataforma;

public class Plataforma extends Entidad{

    protected int puntaje;

    public Plataforma(Sprites sprites, int posicionX, int posicionY, int puntaje){
        super(sprites, posicionX, posicionY);
        this.puntaje = puntaje;
    }

    public int getPuntaje(){
        return puntaje;
    }
}