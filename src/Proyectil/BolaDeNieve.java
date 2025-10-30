package Proyectil;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Logica.Nivel;
import Obstaculo.Obstaculo;
import Plataforma.Plataforma;

public class BolaDeNieve extends Proyectil{

    private static final int PEQUEÑA = 0;
    private static final int GRANDE = 1;
    
    private int estado;
    private Nivel nivel;
    private boolean activa = true;
    private static final int VELOCIDAD_HORIZONTAL = 8;

    private Enemigo ultimoEnemigoGolpeado = null;
    
    public BolaDeNieve(Sprites sprites, int posicionX, int posicionY) {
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
        } else {
            misSprites.setEstadoActual(0); 
        }
        
        hitbox.actualizar(posicionX, posicionY);
        
        if (posicionX < limiteIzquierdo - 50 || posicionX > limiteDerecho + 50) {
            activa = false;
            System.out.println("[BOLA] Salió de pantalla en X=" + posicionX + ", ELIMINADA");
        }

        notificarObservers();
    }
    
    public void impactarEnemigo(Enemigo enemigo) {
        
    }
    
    public void setDireccion(int direccion) {
        this.direccion = direccion;
    }
    
    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }
    
    @Override
    public void prepararNuevoFrame() {
        ultimoEnemigoGolpeado = null;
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
        r.congelar();
        nivel.eliminarProyectil(this);
    }

    public void visit(TrollAmarillo t){
        t.congelar();
        nivel.eliminarProyectil(this);
    }

    public void visit(DemonioRojo d){
        d.congelar();
        nivel.eliminarProyectil(this);
    }

    public void visit(Calabaza c){
        c.congelar();
        nivel.eliminarProyectil(this);
    }

    public void visit(Moghera m){
        m.congelar();;
        nivel.eliminarProyectil(this);
    }

    public void visit(Kamakichi k){
        k.congelar();
        nivel.eliminarProyectil(this);
    }

    @Override
    public void visit(Jugador j) {
        
    }

    @Override
    public void visit(Fantasma f) {
        f.congelar();
        nivel.eliminarProyectil(this);
    }

    @Override
    public void visit(BolaDeNieve b) {
        
    }
}