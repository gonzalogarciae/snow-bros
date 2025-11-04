package Plataforma;

import Enemigo.*;
import Fabricas.Sprites;
import Grafica.ConstantesVistas;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;

public class PlataformaMovil extends Plataforma{

    protected int puntaje = 200;
    protected int velocidad = 1; 
    protected int limiteIzquierdo; 
    protected int limiteDerecho; 

    public PlataformaMovil(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        this.limiteIzquierdo = posicionX - 150;
        this.limiteDerecho = 0;
        this.limiteDerecho = ConstantesVistas.PANEL_ANCHO - 150;
        hitbox = new HitBox(posicionX, posicionY, 200,36);
    }

    @Override
    public void mover(){
        if(!detenido){
            if (direccionEnX == 1) {
                posicionX += velocidad;
            
                if (posicionX >= limiteDerecho) {
                    posicionX = limiteDerecho;
                    direccionEnX = -1;
                }
            } else {

                posicionX -= velocidad;
                
                if (posicionX <= limiteIzquierdo) {
                    posicionX = limiteIzquierdo;
                    direccionEnX = 1;
                }
            }
            
            this.misSprites.setEstadoActual(0);
            hitbox.actualizar(getPosicionX(), getPosicionY() + distanciaAlPiso);
            notificarObservers();
        }
    }

    
    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }



    @Override
    public void visit(Jugador j) {
        if(!estaUsada){
            j.setPuntaje(puntaje);
            estaUsada = true;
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
    public void visit(ProyectilDeNieve b) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }    
}