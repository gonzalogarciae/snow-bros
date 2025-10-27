package Enemigo;

import Fabricas.Sprites;
import Grafica.ConstantesVistas;
import Logica.Entidad;
import Logica.Jugador;
import Proyectil.BolaDeNieve;
import Visitor.Visitor;
import java.util.Random;

public class Enemigo extends Entidad implements Visitor{

    protected int puntajeEmpujado;
    protected int puntajeCongelado;
    protected int disparosRecibidos;
    protected int velocidad;
    protected int limiteDerecho;
    protected int limiteIzquierdo;
    protected int direccion;
    protected int direccionAnterior;
    protected Random random;
    protected int contadorCambioDireccion;
    protected int intervaloAleatorio;
    protected boolean detenido = false;
    protected int tiempoDetenido = 0; 
    
    public Enemigo(Sprites sprites, int posicionX, int posicionY, int puntajeEmpujado, int puntajeCongelado, int disparosRecibidos){
       super(sprites, posicionX, posicionY);
        this.puntajeEmpujado = puntajeEmpujado;
        this.puntajeCongelado = puntajeCongelado;
        this.limiteIzquierdo = 0;
        this.limiteDerecho = ConstantesVistas.PANEL_ANCHO - 120; 
        this.velocidad = 1;
        this.random = new Random();
        this.direccion = random.nextBoolean() ? 1 : -1;
        this.direccionAnterior = this.direccion;
        this.contadorCambioDireccion = 0;
        this.intervaloAleatorio = random.nextInt(200) + 100;
    }

    public void setDisparosRecibidos(int n){
        disparosRecibidos = n;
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

    public void cambiarDireccion(){
        direccion = direccion * -1; 
    }

    public int getDireccion() {
        return direccion;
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
    
    public void mover() {
        if(!detenido){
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
            
            this.misSprites.setEstadoActual(direccion);
            hitbox.actualizar(getPosicionX(), getPosicionY());
            notificarObservers();
        }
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

    public void detenerPor(int duracionMs){
        detenido = true;
        tiempoDetenido = duracionMs;
    }

    public void actualizarDetencion(int deltaMs){
        if(detenido){
            tiempoDetenido -= deltaMs;
            if(tiempoDetenido <= 0){
                detenido = false;
                tiempoDetenido = 0;
            }
        }
    }
}