package Enemigo;

import Fabricas.Sprites;
import Grafica.ConstantesVistas;
import Logica.Entidad;
import Logica.Juego;
import Visitor.Visitor;
import java.util.Random;

public abstract class Enemigo extends Entidad implements Visitor{

    protected int puntajeEmpujado;
    protected int puntajeCongelado;
    protected int disparosRecibidos = 0;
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
    protected boolean congelado = false;
    
    public Enemigo(Sprites sprites, int posicionX, int posicionY){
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

    public void sumarDisparosRecibidos(int n){
        if(disparosRecibidos<4){
            disparosRecibidos += n;
        }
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

    public void verificarDisparo(Juego juego) {
    
    }
    
    public boolean estaDetenido(){
        return detenido;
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
                if(disparosRecibidos >= 4){
                    congelado = false;
                    System.out.println("[DEBUG] Enemigo descongelado. Cantidad de disparos: " + disparosRecibidos + "Congelado: " + congelado);
                }
                disparosRecibidos = 0;   
            }
        }
    }
}