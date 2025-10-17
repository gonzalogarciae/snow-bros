package Logica;

public class Entidad{
    
    protected int posicionX;
    protected int posicionY;
    Sprites sprites;

    public Entidad(Sprites sprites, int posicionX, int posicionY){
        this.sprites = sprites;
        this.posicionX = posicionX;
        this.posicionY = posicionY;
    }

    public void setPosicionX(int p){
        posicionX = p;
    }

    public void setPosicionY(int p){
        posicionY = p;
    }

    public int getPosicionX(){
        return posicionX;
    }

    public int getPosicionY(){
        return posicionY;
    }
    
}