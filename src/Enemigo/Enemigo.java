package Enemigo;

import Fabricas.Sprites;
import Logica.Entidad;
import Logica.Jugador;
import Proyectil.BolaDeNieve;
import Visitor.Visitor;

public class Enemigo extends Entidad implements Visitor{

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

    @Override
    public void visit(Jugador j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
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
    public void visit(BolaDeNieve b) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

}
