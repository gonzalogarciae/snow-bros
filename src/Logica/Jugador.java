package Logica;
import EstadoDireccion.EstadoDireccion;
import Fabricas.Sprites;
import Grafica.ConstantesTeclado;
import Sonido.GestorSonidos;
import Visitor.Visitable;
import Visitor.Visitor;

public class Jugador extends Entidad implements EntidadJugador,Visitable{

    protected int vidas;
    protected int puntaje;
    protected int velocidad;
    public boolean enElAire = false;
    public boolean cayendo = false;
    protected int danioActual;
    protected int danioPorDefecto;
    protected EstadoDireccion  estadoDireccion;
    protected ConstantesTeclado direccion;
    public boolean enSuelo = true; 
    public boolean estaCayendo = true; 
    public int velocidadY = 0;
    private static final int GRAVEDAD = -1;
    private static final int FUERZA_SALTO = 15;
    protected int posicionYAnterior = 0;
    public int alto;


    public Jugador(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        estadoDireccion = new EstadoDireccion(this);
        vidas = 3;
        puntaje = 0;
        velocidad = 3;
        danioActual = 1;
        danioPorDefecto = 1;
        enSuelo = false;

        hitbox = new HitBox(posicionX, posicionY, 50, 100);
        alto = 100;
        posicionYAnterior = getPosicionY();
    }

    public void setDireccion(int direccion){
        estadoDireccion.cambiarDireccion(direccion);
        this.misSprites.setEstadoActual(getClaveRepresentandoEstado());
        notificarObservers();
    }

    protected int getClaveRepresentandoEstado(){
        return getClaveEstadoSimplificada();
    }

    protected int getClaveEstadoSimplificada(){
        return estadoDireccion.getDireccion();
    }

    public void setVelocidad(int velocidad, int tiempo){
        this.velocidad += velocidad;
    }

    public void setPuntaje(int puntaje){
        this.puntaje += puntaje;
    }

    public void setVidas(int vidas){
        this.vidas += vidas;
    }

    public void setDanio(int danio, int tiempo){
        this.danioActual += danio;
    }

    @Override
    public Sprites getSprites() {
        return misSprites;
    }

    @Override
    public int getVidas() {
        return vidas;
    }

    @Override
    public int getPuntaje() {
        return puntaje;
    }

    @Override
    public int getVelocidad() {
        return velocidad;
    }

    public void saltar() {
        if (enSuelo) {
            velocidadY = FUERZA_SALTO;
            enSuelo = false;
            GestorSonidos.getInstancia().reproducir("salto");
            System.out.println("[SALTO] VelocidadY: " + velocidadY + " | Y: " + getPosicionY());
        } else {
            System.out.println("[SALTO] No puede saltar - enSuelo: " + enSuelo);
        }
    }

    public void actualizarFisica() {
        // 1. Aplicar gravedad
        velocidadY += GRAVEDAD;

        // 2. Aplicar movimiento vertical
        int nuevaY = getPosicionY() + velocidadY;
        setPosicionY(nuevaY);

        System.out.println("[DEBUG] VelocidadY actual: " + velocidadY + " | PosY: " + getPosicionY());

        // 3. NO modificar enSuelo aquí - lo maneja JugadorEstaColisionando()
        // Solo actualizar estaCayendo
        if(velocidad<0){
            estaCayendo=true;
        }
        else {
            estaCayendo=false;
            velocidadY=0;
        }
    }

    public void mover(){
        posicionYAnterior = getPosicionY();
        estadoDireccion.mover();
        actualizarFisica();
        hitbox.actualizar(getPosicionX(), getPosicionY());
        notificarObservers();
    }

    @Override
    public void accept(Visitor v){
       v.visit(this);
    }

    public boolean muerto(){
        return vidas == 0;
    }

    public int getPosicionYAnterior() { 
        return posicionYAnterior; 
    }

    public void setEnSuelo(boolean enSuelo) {
        this.enSuelo = enSuelo;
    }

    public int getAlto() {
        return hitbox.getAlto();
    }
}