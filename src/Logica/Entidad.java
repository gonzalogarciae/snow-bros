package Logica;

import java.util.List;

import Fabricas.Sprites;
import Grafica.Observer;

public class Entidad implements EntidadLogica{
    
    protected int posicionX;
    protected int posicionY;
    protected Sprites misSprites;
    protected List<Observer> misObservers;

    public Entidad(Sprites sprites, int posicionX, int posicionY){
        this.misSprites = sprites;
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
    public void registrarObserver(Observer observer) {
		this.misObservers.add(observer);
	}

	public void removerObserver(Observer observer) {
		this.misObservers.remove(observer);
	}

	public void notificarObservers(){
		for(Observer o: misObservers){
			o.actualizar();
		}
	}

    @Override
    public Sprites getSprites() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getSprites'");
    }
    
}