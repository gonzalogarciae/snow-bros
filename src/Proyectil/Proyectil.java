package Proyectil;

import java.util.Random;

import Fabricas.Sprites;
import Grafica.ConstantesVistas;
import Logica.Entidad;
import Logica.HitBox;
import Logica.Nivel;
import Visitor.Visitor;

public abstract class Proyectil extends Entidad implements Visitor{

    protected int disparosRecibidos;
    protected int velocidad;
    protected int limiteDerecho;
    protected int limiteIzquierdo;
    protected int direccion;
    protected int direccionAnterior;
    protected Random random;
    protected int contadorCambioDireccion;
    protected int intervaloAleatorio;
    protected boolean eliminado; 
    protected Nivel nivel; 
    protected boolean esEmpujable = false;
    protected int velocidadEmpuje = 6;
    protected int direccionEmpuje = 0;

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
        this.eliminado = false; 
        hitbox = new HitBox(posicionX, posicionY, 34, 49); 
    }

    public void cambiarDireccion(){
        direccion = direccion * -1; 
    }

    public void prepararNuevoFrame() {
    
    }

    public int getDireccion() {
        return direccion;
    }

    
    public void setDireccion(int direccion) {
        this.direccion = direccion;
        this.direccionAnterior = direccion;
    }

    
    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public void setEmpujable(boolean empujable) {
        this.esEmpujable = empujable;
    }

    public void empujar(int direccion) {
        if (esEmpujable) {
            this.direccionEmpuje = direccion;
            setPosicionX(getPosicionX() + direccion * velocidadEmpuje);
            hitbox.actualizar(getPosicionX(), getPosicionY());
            notificarObservers();
        }
    }

    public int getDireccionEmpuje() {
        return direccionEmpuje;
    }

    
    public void marcarParaEliminacion() {
        this.eliminado = true;
    }

    public void accept(Visitor c){
        
    }
    
    public boolean debeEliminarse() {
        return eliminado; 
    }

    // [public void mover() {
       
    //     contadorCambioDireccion++;
        
    //     if (contadorCambioDireccion >= intervaloAleatorio) {
    //         if (random.nextDouble() < 0.3) {
    //             cambiarDireccion();
    //         }
    //         contadorCambioDireccion = 0;
    //         intervaloAleatorio = random.nextInt(200) + 100;
    //     }
        
    //     if (direccion == -1) {
    //         moverIzquierda();
    //     } else {
    //         moverDerecha();
    //     }
        
    //     if (direccion != direccionAnterior) {
    //         direccionAnterior = direccion;
    //     }
        
    //     hitbox.actualizar(posicionX, posicionY);
    //     notificarObservers();
    // }

    
    public void mover() {
        if (esEmpujable && direccionEmpuje != 0) {
            if (direccionEmpuje == 1) {
                moverDerecha();
            } else {
                moverIzquierda();
            }
        } else if (!esEmpujable) {
            setPosicionX(getPosicionX() + direccion * velocidad);
        }
       hitbox.actualizar(getPosicionX(), getPosicionY());
       notificarObservers();
    }

    public void moverDerecha(){
        if (posicionX < limiteDerecho) {
            posicionX += velocidad;
        } else {
            marcarParaEliminacion(); 
        }
    }

    public void moverIzquierda() {
        if (posicionX > limiteIzquierdo) {
            posicionX -= velocidad;
        } else {
            marcarParaEliminacion(); 
        }
    }
}