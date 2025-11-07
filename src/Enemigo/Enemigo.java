package Enemigo;

import Fabricas.Sprites;
import Grafica.ConstantesVistas;
import Logica.ConstantesJugador;
import Logica.Entidad;
import Logica.Juego;
import Logica.Nivel;
import Visitor.Visitor;
import java.util.Random;

public abstract class Enemigo extends Entidad implements Visitor{

    protected int puntajeEmpujado;
    protected int puntajeCongelado;
    protected int disparosRecibidos = 0;
    protected int velocidad;
    protected int direccionAnterior;
    protected Random random;
    protected int contadorCambioDireccion;
    protected int intervaloAleatorio;
    protected boolean detenido = false;
    protected int tiempoDetenido = 0; 
    protected boolean congelado = false;
    protected int direccionEnY;
    protected int direccionEnX;
    protected long tiempoUltimaColisionEnemigo;
    protected long tiempoEntreColisionesEnemigos;
    protected Nivel nivel;
    protected boolean enSuelo;
    protected boolean subiendoEscalera= false;
    protected boolean estaCayendo;
    protected int velocidadX= 0;
    protected int velocidadY= 0;
    protected static final int GRAVEDAD_ENEMIGO = -1;
    
    public Enemigo(Sprites sprites, int posicionX, int posicionY){
       super(sprites, posicionX, posicionY);
        this.velocidad = 1;
        this.random = new Random();
        this.direccionEnX = random.nextBoolean() ? 1 : -1;
        this.direccionAnterior = this.direccionEnX;
        this.contadorCambioDireccion = 0;
        this.intervaloAleatorio = random.nextInt(200) + 100;
        this.direccionEnY = 1;
        this.tiempoEntreColisionesEnemigos = 500;
        this.tiempoUltimaColisionEnemigo = 0;
    }

    public void setPosicionX(int p){
        posicionX = p;
    }

    public void setPosicionY(int p){
        posicionY = p;
    }

    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public int getPosicionX(){
        return posicionX;
    }

    public int getPosicionY(){
        return posicionY;
    }

    public void actualizarFisica() {
         if (enSuelo)
            return;
        if (subiendoEscalera)
        return;

        System.out.println("se esta actualizando la fisica");
        velocidadY += GRAVEDAD_ENEMIGO;

        if (velocidadY < 0)
            estaCayendo = true;
        else
            estaCayendo = false;

        int nuevaY = getPosicionY() + velocidadY;
        setPosicionY(nuevaY);
    }

    public void setVelocidadY(int v) {
        velocidadY = v;
    }

    public void setEnSuelo(boolean s) {
        enSuelo = s;
    }

    public void setEstaCayendo(boolean c) {
        estaCayendo = c;
    }


    public void cambiarDireccion(){
        direccionEnX = direccionEnX * -1; 
        direccionEnY = direccionEnY * -1;
    }

    public int getDireccion() {
        return direccionEnX;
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

    public int getVelocidadY() {
        return velocidadY;
    }

    public void verificarDisparo(Juego juego) {
    
    }
    
    public boolean estaDetenido(){
        return detenido;
    }   

    public void mover() {
    }

    public void moverHorizontalmente(){
        if (direccionEnX == -1) {
            moverIzquierda();
        } else {
            moverDerecha();
        }
    }

    protected void moverDerecha(){
        int limiteDerecho = ConstantesVistas.PANEL_ANCHO - 100;
        if (posicionX < limiteDerecho) {
            posicionX += velocidad;
        } else {
            direccionEnX = -1;
            posicionX = limiteDerecho; 
        }
    }

    protected void moverIzquierda() {
        int limiteIzquierdo = 0;
        if (posicionX > limiteIzquierdo) {
            posicionX -= velocidad;
        } else {
            direccionEnX = 1;
            posicionX = limiteIzquierdo; 
        }
    }

    public void moverVerticalmente(){
        if (direccionEnY == 1) {
            moverArriba();
        } else {
            moverAbajo();
        }
    }

    protected void moverArriba(){
        int limiteSuperior = ConstantesVistas.PANEL_JUEGO_ALTO - 100;
        if (posicionY < limiteSuperior) {
            posicionY += velocidad;
        } else {
            direccionEnY = -1;
            posicionY = limiteSuperior;
        }
    }

    public void moverAbajo() {
        int limiteInferior = 100;
        if (posicionY > limiteInferior) {
            posicionY -= velocidad;
        } else {
                direccionEnY = 1;
                posicionY = limiteInferior;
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

    protected boolean puedeColisionarConEnemigo() {
        long ahora = System.currentTimeMillis();
        return (ahora - tiempoUltimaColisionEnemigo) >= tiempoEntreColisionesEnemigos;
    }

    public boolean enemigoEstaCayendo() {
        return estaCayendo;
    }
}