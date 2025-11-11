package Enemigo;

import Fabricas.FabricaEntidades;
import Fabricas.FabricaSprites;
import Fabricas.Sprites;
import Grafica.Observer;
import Logica.HitBox;
import Logica.Juego;
import Logica.Jugador;
import Logica.Nivel;
import Proyectil.ProyectilDeNieve;
import Visitor.Visitor;

public class Calabaza extends CongelableVisitable {

    
    protected int puntajeEmpujado = 200;
    protected int puntajeCongelado = 400;
    protected long tiempoUltimaColisionEnemigo = 0;
    protected long tiempoEntreColisionesEnemigos = 500;
    protected boolean pausado = true;
    protected long tiempoAparicion = 10000; // milisegundos
    protected long tiempoCreacion;
    protected boolean aparecio = false;
    protected Nivel nivel;
    private boolean fantasmaGenerado = false;
    
    public Calabaza(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX, posicionY, 50, 100);
        this.tiempoCreacion = System.currentTimeMillis();
    }

    public int getPuntajeCongelado(){
        return puntajeCongelado;
    }

    public int getPuntajeEmpujado(){
        return puntajeEmpujado;
    }

    protected void verificarAparicion() {
        if (!aparecio && System.currentTimeMillis() - tiempoCreacion >= tiempoAparicion) {
                aparecio = true;
                pausado = false;
        }
    }

    @Override
    public void verificarDisparo(Juego juego) {
        if (aparecio && !fantasmaGenerado && !detenido) {
            juego.generarFantasma(this, direccionEnX);
            fantasmaGenerado = true;
            System.out.println("[CALABAZA] Generando fantasma");
        }
    }

   
   @Override
    public void mover(){
        verificarAparicion();
        if (!aparecio || detenido) return;

        contadorCambioDireccion++;

        if (contadorCambioDireccion >= intervaloAleatorio) {
            if (random.nextDouble() < 0.3) {
                cambiarDireccion(); 
            }
            contadorCambioDireccion = 0;
            intervaloAleatorio = random.nextInt(200) + 100;
        }

        moverHorizontalmente();
        moverVerticalmente();

        if (direccionEnX != direccionAnterior) {
            direccionAnterior = direccionEnX;
        }

        this.misSprites.setEstadoActual(direccionEnX);
        hitbox.actualizar(getPosicionX(), getPosicionY());
        notificarObservers();
    }

    public boolean debeDibujarse() {
        return aparecio;
    }

    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }



    @Override
    public void congelar(int estado){
        if(estado == 1){
            detenerPor(2000);
        }else{
            detenerPor(4000);
        }
    }

    @Override
    public void visit(Jugador jugador) {
        if(!detenido){
            if(!pausado &&!jugador.esInvencible()){
            jugador.setVidas(-1);
            jugador.respawn();
            }   
        }
        
    }

    @Override
    public void visit(TrollAmarillo t){
        if (puedeColisionarConEnemigo()) {
            cambiarDireccion();
            t.cambiarDireccion();
            posicionX += 5;
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
    }

    @Override
    public void visit(DemonioRojo d){
        if (puedeColisionarConEnemigo()) {
            cambiarDireccion();
            d.cambiarDireccion();
            posicionX += 5;
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
    }

    @Override
    public void visit(Fantasma f){
        
    }

    @Override
    public void visit(Calabaza c){
        if (this == c) return; 

        if (this.posicionX <= c.posicionX && puedeColisionarConEnemigo()) {
            cambiarDireccion();
            c.cambiarDireccion();
            posicionX -= 3;
            c.posicionX += 3;
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
    }

    @Override
    public void visit(ProyectilDeNieve b){
        
    }

    @Override
    public void visit(Moghera m) {
        
    }

    @Override
    public void visit(Kamakichi k) {
        
    }

    public void lanzarHabilidad(){
        
    }
    
    @Override
    public void visit(RanaDeFuego r) {  
    }

    @Override
    public void accept(Visitor c){
        c.visit(this);
    }

}


