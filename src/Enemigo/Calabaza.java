package Enemigo;

import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;
import Visitor.Visitor;

public class Calabaza extends CongelableVisitable {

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

    @Override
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
            if(!jugador.esInvencible()){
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


