package Enemigo;

import Fabricas.Sprites;
import Logica.Entidad;

public class Enemigo extends Entidad{

    protected int puntajeEmpujado;
    protected int puntajeCongelado;
    protected int disparosRecibidos;

    public Enemigo(Sprites sprites, int posicionX, int posicionY, int puntajeEmpujado, int puntajeCongelado, int disparosRecibidos){
        super(sprites, posicionX, posicionY);
        this.puntajeEmpujado = puntajeEmpujado;
        this.puntajeCongelado = puntajeCongelado;
    }

    public void setDisparosRecibidos(int n){
        disparosRecibidos = n;
    }

    public int getDisparosRecibidos(){
        return disparosRecibidos;
    }

    public int getPuntajeEmpujado(){
        return puntajeEmpujado;
    }

    public int getPuntajeCongelado(){
        return puntajeCongelado;
    }

}
