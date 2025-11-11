package PowerUp;

import java.util.Random;

import Fabricas.FabricaEntidades;
import Fabricas.Sprites;
import Grafica.ConstantesVistas;
import Logica.*;
import Visitor.Visitor;


public abstract class PowerUp extends Entidad implements Visitor{

    protected int puntaje;
    protected static final int TIEMPO_EFECTO = 5;
    protected static final int TIEMPO_A_RECOJER = 7;
    protected Nivel nivel;
    protected static Random random = new Random();

    protected PowerUp(Sprites sprites, int posicionX, int posicionY) {
		super(sprites, posicionX, posicionY);
        hitbox = new HitBox(posicionX, posicionY, 34, 49); 
	}

    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public int getPuntaje(){
        return puntaje;
    }

    public Nivel getNivel() {
       return nivel;
    }

    public void actualizar(){
    
    }
     public static void generarPowerUpsAleatorios(Nivel nivel, FabricaEntidades fabricaEntidades, int cantidad) {
        if (nivel == null || fabricaEntidades == null) {
            
            return;
        }
        int[] alturasValidas = {1200, 1110, 1000, 900}; 

        for (int i = 0; i < cantidad; i++) {
           
            int posX = random.nextInt(650) + 50;
            int posY = alturasValidas[random.nextInt(alturasValidas.length)];
            posY += random.nextInt(30) - 15; 
            
            double probabilidad = random.nextDouble();
            PowerUp powerUp = null;
            
            if (probabilidad < 0.10) {
              
                
            } else if (probabilidad < 0.60) {
                
                powerUp = fabricaEntidades.getPocionVerde(posX, posY);
               
            } else if (probabilidad < 0.80) {
               
                powerUp = fabricaEntidades.getPocionAzul(posX, posY);
               
            } else if (probabilidad < 0.95) {
               
                powerUp = fabricaEntidades.getPocionRoja(posX, posY);
                
            } else {
                
                powerUp = fabricaEntidades.getVidaExtra(posX, posY);
                
            }

            if (powerUp != null) {
                powerUp.setNivel(nivel);
                nivel.agregarPowerUp(powerUp);
            }
        }
        
        System.out.println("[POWERUP] Total PowerUps realmente creados: " + nivel.getPowerUps().size());
        System.out.println("[POWERUP DEBUG] ===== FIN GENERACIÓN =====");
    }
    
    public static void generarPowerUpsConProbabilidad(Nivel nivel, FabricaEntidades fabricaEntidades, 
                                                      double probabilidadGeneracion, int cantidadMaxima) {
        if (random.nextDouble() < probabilidadGeneracion) {
            int cantidad = random.nextInt(cantidadMaxima)+1 ; // Al menos 1
            generarPowerUpsAleatorios(nivel, fabricaEntidades, cantidad);
        } else {
            System.out.println("[POWERUP] No se generaron PowerUps este nivel (probabilidad no alcanzada)");
        }
    }

}
