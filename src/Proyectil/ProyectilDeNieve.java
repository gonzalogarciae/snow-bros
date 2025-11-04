package Proyectil;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Logica.Nivel;
import Obstaculo.Obstaculo;
import Plataforma.Plataforma;

public class ProyectilDeNieve extends Proyectil{

    private static final int PEQUEÑA = 1;
    private static final int GRANDE = 2;
    
    private int estado;
    private Nivel nivel;
    private boolean activa = true;
    private static final int VELOCIDAD_HORIZONTAL = 8;
    private boolean empujado= false;

    private Enemigo ultimoEnemigoGolpeado = null;
    
    public ProyectilDeNieve(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
        
        this.estado = PEQUEÑA;
        this.direccion = 1; 
        this.velocidad = VELOCIDAD_HORIZONTAL;
        this.nivel = null; 
        
        hitbox = new HitBox(posicionX, posicionY, 21, 30);
        
        System.out.println("[BOLA CREADA] Posición inicial: (" + posicionX + ", " + posicionY + ")");
    }
    
    public boolean isActiva() {
        return activa;
    }
    
    @Override
    public boolean debeEliminarse() {
        return !activa;
    }

    @Override
    public void mover() {
        if (!activa) {
            return; 
        }
        posicionX += velocidad * direccion;

        if (estado == PEQUEÑA) {
            misSprites.setEstadoActual(direccion);
        }

        if (estado == GRANDE) {
            misSprites.setEstadoActual(direccion*2);
        }
        
        hitbox.actualizar(posicionX, posicionY);
        
        if (posicionX < limiteIzquierdo - 50 || posicionX > limiteDerecho + 100) {
            activa = false;
            System.out.println("[BOLA] Salió de pantalla en X=" + posicionX + ", ELIMINADA");
        }

        notificarObservers();
    }
    
    public void setDireccion(int direccion) {
        this.direccion = direccion;
    }
    
    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    
    @Override
    public void prepararNuevoFrame() {
        ultimoEnemigoGolpeado = null;
        empujado = false;
    }

    public void visit(Obstaculo o) {
        System.out.println("[BOLA] Chocó con obstáculo, ELIMINADA");
        activa = false;
    }
    
    public void visit(Plataforma p) {
        System.out.println("[BOLA] Atravesó plataforma");
    }
    
    public void resetearColision() {
        ultimoEnemigoGolpeado = null;
    }
    
    public void visit(RanaDeFuego r){
        r.congelar(estado);
        if(r.getDisparosRecibidos() == 4 && !r.getCongelado()){
            nivel.getJugador().setPuntaje(r.getPuntajeCongelado());
            r.setCongelado(true);

            r.convertirABolaDeNieve();
            nivel.eliminarEnemigo(r);
        }
        nivel.eliminarProyectil(this);
    }

    public void visit(TrollAmarillo t){
        t.congelar(estado);
        if(t.getDisparosRecibidos() == 4 && !t.getCongelado()){
            nivel.getJugador().setPuntaje(t.getPuntajeCongelado());
            t.setCongelado(true);

            t.convertirABolaDeNieve();
            nivel.eliminarEnemigo(t);
        }
        nivel.eliminarProyectil(this);
    }

    public void visit(DemonioRojo d){
        d.congelar(estado);
        if(d.getDisparosRecibidos() >= 4 && !d.getCongelado()){
            nivel.getJugador().setPuntaje(d.getPuntajeCongelado());
            d.setCongelado(true);
 
            d.convertirABolaDeNieve();
            nivel.eliminarEnemigo(d);
        }
        nivel.eliminarProyectil(this);
    }

    public void visit(Calabaza c){
        
        nivel.eliminarProyectil(this);
    }

    public void visit(Moghera m){
        m.congelar(estado);
        if(m.getDisparosRecibidos() == 7 && !m.getCongelado()){
            nivel.getJugador().setPuntaje(m.getPuntajeCongelado());
            m.setCongelado(true);

            nivel.eliminarEnemigo(m);
        }
        nivel.eliminarProyectil(this);
    }

    public void visit(Kamakichi k){
        k.congelar(estado);
        if(k.getDisparosRecibidos() == 7 && !k.getCongelado()){
            nivel.getJugador().setPuntaje(k.getPuntajeCongelado());
            k.setCongelado(true);

            nivel.eliminarEnemigo(k);
        }
        nivel.eliminarProyectil(this);
    }

    /*@Override
    public void visit(Jugador j) {
        if (!empujado)
            this.empujar(j.getDireccionDerecha());

    }*/

    @Override
    public void visit(Jugador j) {
        
    }

    @Override
    public void visit(Fantasma f) {
        
        nivel.eliminarProyectil(this);
    }

    @Override
    public void visit(ProyectilDeNieve b) {
        
    }
    
}