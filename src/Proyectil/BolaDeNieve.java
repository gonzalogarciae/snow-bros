package Proyectil;

import Enemigo.*;
import Fabricas.Sprites;
import Logica.HitBox;
import Logica.Jugador;
import Logica.Nivel;
import Plataforma.Plataforma;
import Obstaculo.Obstaculo;
import Sonido.GestorSonidos;

public class BolaDeNieve extends Proyectil{

    private static final int PEQUEÑA = 0;
    private static final int GRANDE = 1;
    
    private int estado;
    private int cantImpactosTotales = 0; 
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
        
        hitbox = new HitBox(posicionX, posicionY, 30, 30);
        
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
        cantImpactosTotales++;
        
        System.out.println("[BOLA] Estado: " + (estado == PEQUEÑA ? "PEQUEÑA" : "GRANDE") + " - Impacto #" + cantImpactosTotales);
        
        if (estado == PEQUEÑA && cantImpactosTotales >= 3) {
            transformarEnBolaGrande();
        } else if (estado == GRANDE) {
            System.out.println("[BOLA GRANDE] Congelando a: " + enemigo.getClass().getSimpleName());
             enemigo.detenerPor(5000);
        }
    }
    
    public void setDireccion(int direccion) {
        this.direccion = direccion;
    }
    
    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    private void transformarEnBolaGrande() {
        System.out.println("[TRANSFORMACIÓN] ¡Bola pequeña → Bola grande! (después de " + cantImpactosTotales + " impactos)");
        
        estado = GRANDE;
        velocidad = 10;
        
        misSprites.setEstadoActual(0);
        hitbox = new HitBox(posicionX, posicionY, 60, 60);
        
        try {
            GestorSonidos.getInstancia().reproducir("cambionv");
        } catch (Exception e) {
            System.out.println("[AUDIO] No se pudo reproducir sonido de transformación");
        }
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
        impactarEnemigo(r);
    }

    public void visit(TrollAmarillo t){
        impactarEnemigo(t);
    }

    public void visit(DemonioRojo d){
        impactarEnemigo(d);
    }

    public void visit(Calabaza c){
        impactarEnemigo(c);
    }

    public void visit(Moghera m){
        impactarEnemigo(m);
    }

    public void visit(Kamakichi k){
        impactarEnemigo(k);
    }

    @Override
    public void visit(Jugador j) {
        
    }

    @Override
    public void visit(Fantasma f) {
        impactarEnemigo(f);
    }

    @Override
    public void visit(BolaDeNieve b) {
        
    }
}