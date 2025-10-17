package Fabricas;

import java.util.HashMap;
import java.util.Map;

public abstract class FabricaSpritesAlternativo {
    
    protected String rutaACarpeta;
        
    protected FabricaSpritesAlternativo(String rutaACarpeta) {
        this.rutaACarpeta = rutaACarpeta;
    }

    // Operación de HARCODING
    // To DO: especificar el mapeo estado-imagen para cada entidad, en cada uno de los métodos getXxx
    // Por ejemplo, getSilueta deberá genera un mapeo de un único estado-imagen
    // Por ejemplo, getVehiculoJugador generará un mapeo con un estado-imagen por cada posible imagen
    // que represente un sprite diferente para dicha entidad.

    private Map<Integer,String> getMapeoEstadoImagenHardcoding(String imagenUnica){
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        String rutaAImagenUnica = rutaACarpeta + "/" + imagenUnica;
        mapeoEstadoImagen.put(0, rutaAImagenUnica);
        return mapeoEstadoImagen;
    }
    
    public Sprites getSilueta(int numero) {
        return new Sprites( getMapeoEstadoImagenHardcoding ("ruta-"+numero+".png"), 0);    
    }
    
    public Sprites getJugador() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(30, rutaACarpeta + "/bart_izquierda.gif");
        mapeoEstadoImagen.put(60, rutaACarpeta + "/bart_derecha.gif");
        mapeoEstadoImagen.put(91, rutaACarpeta + "/bart_caido.png");
        mapeoEstadoImagen.put(89, rutaACarpeta + "/bart_escalando.png");
        mapeoEstadoImagen.put(31, rutaACarpeta + "/bart_izquierda_invulnerable.gif");
        mapeoEstadoImagen.put(61, rutaACarpeta + "/bart_derecha_invulnerable.gif");

        return new Sprites(mapeoEstadoImagen, 90);
    }
    
    
    public Sprites getEscalera() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("escalera.png"), 0);
    }
    
    public Sprites getPared() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("pared.png"), 0);
    }

    public Sprites getParedDestructible() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("pared_destructible.png"), 0);
    }
    
    public Sprites getSueloResbaladizo () {
        return new Sprites( getMapeoEstadoImagenHardcoding ("suelo_resbaladizo.png"), 0);
    }
    
    public Sprites getTrampa() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("trampa.png"), 0);
    }
    
    public Sprites getPocionAzul() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("pocion_azul.png"), 0);
    }
    
    public Sprites getPocionVerde() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("pocion_verde.png"), 0);
    }
    
    public Sprites getPocionRoja() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("pocion_roja.png"), 0);
    }
    
    public Sprites getVidaExtra() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("vida_extra.png"), 0);
    }
    
    public Sprites getFruta() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("dona.png"), 0);
    }
    
    public Sprites getMoghera() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("dragon.png"), 0);
    }
    
    public Sprites getKamakichi() {
       return new Sprites( getMapeoEstadoImagenHardcoding ("sr_bers.gif"), 0);
    }
    
    public Sprites getDemonioRojo() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(30, rutaACarpeta + "/krusty_izquierda.gif");
        mapeoEstadoImagen.put(60, rutaACarpeta + "/krusty_derecha.gif");
       
        
        return new Sprites(mapeoEstadoImagen, 90);
    }
    
    public Sprites getTrollAmarillo() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(30, rutaACarpeta + "/lisa_izquierda.gif");
        mapeoEstadoImagen.put(60, rutaACarpeta + "/lisa_derecha.gif");
       
        
        return new Sprites(mapeoEstadoImagen, 90);
    }

	 public Sprites getRanaDeFuego() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(30, rutaACarpeta + "/homero_izquierda.gif");
        mapeoEstadoImagen.put(60, rutaACarpeta + "/homero_derecha.gif");
       
        return new Sprites(mapeoEstadoImagen, 90);
     }

     public Sprites getCalabaza() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(30, rutaACarpeta + "/zombie_izquierda.gif");
        mapeoEstadoImagen.put(60, rutaACarpeta + "/zombie_derecha.gif");
       
        
        return new Sprites(mapeoEstadoImagen, 90);
    }

     public Sprites getFantasma() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(30, rutaACarpeta + "/nelson_izquierda.png");
        mapeoEstadoImagen.put(60, rutaACarpeta + "/nelson_derecha.png");
       
        
        return new Sprites(mapeoEstadoImagen, 90);
    }

     public Sprites getPlataformaMovil() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("plataforma_movil.png"), 0);
    }

     public Sprites getPlataformaEstatica() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("plataforma_estatica.png"), 0);
    }

     public Sprites getPlataformaQuebradiza() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("plataforma_quebradiza.png"), 0);
    }

     public Sprites getBolaDeNieve() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("piedra.png"), 0);
    }

     public Sprites getBolaDeFuego() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("cerveza.png"), 0);
    }

     public Sprites getBomba() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("bomba.png"), 0);
    }
}
