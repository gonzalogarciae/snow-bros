package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;
import Visitor.Visitor;

public class Calabaza extends CongelableVisitable {

    protected int puntajeEmpujado = 200;
    protected int puntajeCongelado = 400;
    protected long tiempoUltimaColisionEnemigo = 0;
    protected long tiempoEntreColisionesEnemigos = 500;


    public Calabaza(Sprites sprites, int posicionX, int posicionY){
        super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX, posicionY, 50, 100); 
    }

    public int getPuntajeCongelado(){
        return puntajeCongelado;
    }

    public int getPuntajeEmpujado(){
        return puntajeEmpujado;
    }

    public void mover(){
        if (!detenido) {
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
    }

    public void congelar(int estado){
        if(estado == 1){
            detenerPor(2000);
        }else{
            detenerPor(4000);
        }
    }

    public void visit(Jugador jugador) {
        if(!detenido){
            if(!jugador.esInvencible()){
            jugador.setVidas(-1);
            jugador.respawn();
            }   
        }
        
    }

    public void visit(TrollAmarillo t){
        if (puedeColisionarConEnemigo()) {
            cambiarDireccion();
            t.cambiarDireccion();
            posicionX += 5;
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
    }

    public void visit(DemonioRojo d){
        if (puedeColisionarConEnemigo()) {
            cambiarDireccion();
            d.cambiarDireccion();
            posicionX += 5;
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
    }

    public void visit(Fantasma f){
        //hacer
    }

    public void visit(Calabaza c){
        System.out.println("DemonioRojo colisionó con RanaDeFuego");
        if (this == c) return; 
        if (this.posicionX <= c.posicionX && puedeColisionarConEnemigo()) {
            cambiarDireccion();
            c.cambiarDireccion();
            posicionX -= 3;
            c.posicionX += 3;
            tiempoUltimaColisionEnemigo = System.currentTimeMillis();
        }
    }

    public void visit(ProyectilDeNieve b){
        //hacer
    }

    public void visit(Moghera m) {
        // TODO 
    }

    public void visit(Kamakichi k) {
        // TODO 
    }

    public void lanzarHabilidad(){
        //hacer
    }
    
    @Override
    public void visit(RanaDeFuego r) {  
    }

    public void accept(Visitor c){
        c.visit(this);
    }

}


