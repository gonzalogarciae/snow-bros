package Proyectil;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Logica.Nivel;
import Obstaculo.Obstaculo;
import Plataforma.Plataforma;

public class ProyectilDeNieve extends Proyectil{

    private static final int PEQUENIA = 1;
    private static final int GRANDE = 2;
    private static final int VELOCIDAD_HORIZONTAL = 8;
    private int estado;
    
    public ProyectilDeNieve(Sprites sprites, int posicionX, int posicionY) {
        super(sprites, posicionX, posicionY);
        this.estado = PEQUENIA;
        this.direccion = 1; 
        this.velocidad = VELOCIDAD_HORIZONTAL;
        this.nivel = null; 
        hitbox = new HitBox(posicionX, posicionY, 21, 30);
    }
    
    @Override
    public void setDireccion(int direccion) {
        this.direccion = direccion;
    }
    
    @Override
    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public void setEstado(int estado) {
        this.estado = estado;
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

        if (estado == PEQUENIA) {
            misSprites.setEstadoActual(direccion);
        }

        if (estado == GRANDE) {
            misSprites.setEstadoActual(direccion*2);
        }
        hitbox.actualizar(posicionX, posicionY);
        desactivarProyectilSobreLimites();
        notificarObservers();
    }
    
    public void visit(Obstaculo o) {
        nivel.eliminarProyectil(this);
    }
    
    public void visit(Plataforma p) {
    }
    
    @Override
    public void visit(RanaDeFuego r){
        r.congelar(estado);
        if(r.getDisparosRecibidos() == 4 && !r.getCongelado()){
            r.setCongelado(true);
        }
        nivel.eliminarProyectil(this);
    }

    @Override
    public void visit(TrollAmarillo t){
        t.congelar(estado);
        if(t.getDisparosRecibidos() == 4 && !t.getCongelado()){
            t.setCongelado(true);
        }
        nivel.eliminarProyectil(this);
    }

    @Override
    public void visit(DemonioRojo d){
        d.congelar(estado);
        if(d.getDisparosRecibidos() >= 4 && !d.getCongelado()){
            d.setCongelado(true);
        }
        nivel.eliminarProyectil(this);
    }

    @Override
    public void visit(Calabaza c){
        c.congelar(estado);
        nivel.eliminarProyectil(this);
    }

    @Override
    public void visit(Moghera m){
        m.congelar(estado);
        if(m.getDisparosRecibidos() >= 7 && !m.getCongelado()){
            nivel.eliminarEnemigo(m);
            nivel.eliminarCongelableVisitable(m);
        }
        nivel.eliminarProyectil(this);
    }

    @Override
    public void visit(Kamakichi k){
        k.congelar(estado);
        if(k.getDisparosRecibidos() >= 7 && !k.getCongelado()){
            nivel.eliminarEnemigo(k);
            nivel.eliminarCongelableVisitable(k);
        }
        nivel.eliminarProyectil(this);
    }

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