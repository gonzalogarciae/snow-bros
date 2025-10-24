package Proyectil;

import java.util.Random;

import Enemigo.Calabaza;
import Enemigo.DemonioRojo;
import Enemigo.Fantasma;
import Enemigo.Kamakichi;
import Enemigo.Moghera;
import Enemigo.RanaDeFuego;
import Enemigo.TrollAmarillo;
import Fabricas.Sprites;
import Grafica.ConstantesTeclado;
import Grafica.ConstantesVistas;
import Logica.Entidad;
import Logica.Jugador;
import Visitor.Visitor;

public class Proyectil extends Entidad implements Visitor{

    protected int disparosRecibidos;
    protected int velocidad;
    protected int limiteDerecho;
    protected int limiteIzquierdo;
    protected int direccion;
    protected int direccionAnterior;
    protected Random random;
    protected int contadorCambioDireccion;
    protected int intervaloAleatorio;

    public Proyectil(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        this.limiteIzquierdo = 0;
        this.limiteDerecho = ConstantesVistas.PANEL_ANCHO - 120; 
        this.velocidad = 1;
        this.random = new Random();
        this.direccion = random.nextBoolean() ? 1 : -1;
        this.direccionAnterior = this.direccion;
        this.contadorCambioDireccion = 0;
        this.intervaloAleatorio = random.nextInt(200) + 100;
    }

    public void cambiarDireccion(){
        direccion = direccion * -1; 
    }

    public int getDireccion() {
        return direccion;
    }

    public void accept(Visitor c){
        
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

    public void mover() {
       
        contadorCambioDireccion++;
        
        if (contadorCambioDireccion >= intervaloAleatorio) {
            if (random.nextDouble() < 0.3) {
                cambiarDireccion();
            }
            contadorCambioDireccion = 0;
            intervaloAleatorio = random.nextInt(200) + 100;
        }
        
        if (direccion == -1) {
            moverIzquierda();
        } else {
            moverDerecha();
        }
        
        if (direccion != direccionAnterior) {
            direccionAnterior = direccion;
        }
        
        hitbox.actualizar(posicionX, posicionY);
        notificarObservers();
    }

    public void moverDerecha(){
        if (posicionX < limiteDerecho) {
            posicionX += velocidad;
        } else {
            direccion = -1;
            posicionX = limiteDerecho; 
        }
    }

    public void moverIzquierda() {
        if (posicionX > limiteIzquierdo) {
            posicionX -= velocidad;
        } else {
            direccion = 1;
            posicionX = limiteIzquierdo; 
        }
    }
}