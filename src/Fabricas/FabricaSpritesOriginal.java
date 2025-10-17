package Fabricas;

import java.util.HashMap;
import java.util.Map;

import PowerUp.PowerUp;

public abstract class FabricaSpritesOriginal {
    
    protected String rutaACarpeta;
        
    protected FabricaSpritesOriginal(String rutaACarpeta) {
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
        mapeoEstadoImagen.put(30, rutaACarpeta + "/jugador_izquierda.gif");
        mapeoEstadoImagen.put(60, rutaACarpeta + "/jugador_derecha.gif");
        mapeoEstadoImagen.put(90, rutaACarpeta + "/jugador_saltando.png");
        mapeoEstadoImagen.put(91, rutaACarpeta + "/jugador_caido.png");
        mapeoEstadoImagen.put(89, rutaACarpeta + "/jugador_escalando.png");
        mapeoEstadoImagen.put(31, rutaACarpeta + "/jugador_izquierdaInvulnerable.gif");
        mapeoEstadoImagen.put(61, rutaACarpeta + "/jugador_derecha_invulnerable.gif");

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
        return new Sprites( getMapeoEstadoImagenHardcoding ("fruta.png"), 0);
    }
    
    public Sprites getMoghera() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("moghera.png"), 0);
    }
    
    public Sprites getKamakichi() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(80, rutaACarpeta + "/kamakichi_ojos_cerrados.png");
        mapeoEstadoImagen.put(89, rutaACarpeta + "/kamakichi_abriendo_ojos.png");
        mapeoEstadoImagen.put(90, rutaACarpeta + "/Kamakichi_ojos_abiertos.png");
        mapeoEstadoImagen.put(91, rutaACarpeta + "/Kamakichi_ataca.png");
        mapeoEstadoImagen.put(92, rutaACarpeta + "/kamakichi_atacado.png");
       
        
        return new Sprites(mapeoEstadoImagen, 90);
    }
    
    public Sprites getDemonioRojo() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(30, rutaACarpeta + "/demonio_rojo_izquierda.gif");
        mapeoEstadoImagen.put(60, rutaACarpeta + "/demonio_rojo_derecha.gif");
       
        
        return new Sprites(mapeoEstadoImagen, 90);
    }
    
    public Sprites getTrollAmarillo() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(30, rutaACarpeta + "/troll_amarillo_izquierda.png");
        mapeoEstadoImagen.put(60, rutaACarpeta + "/troll_amarillo_derecha.png");
       
        
        return new Sprites(mapeoEstadoImagen, 90);
    }

	 public Sprites getRanaDeFuego() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(30, rutaACarpeta + "/rana_de_fuego_izquierda.png");
        mapeoEstadoImagen.put(60, rutaACarpeta + "/rana_de_fuego_derecha.png");
       
        return new Sprites(mapeoEstadoImagen, 90);
     }

     public Sprites getCalabaza() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(30, rutaACarpeta + "/calabaza_izquierda.png");
        mapeoEstadoImagen.put(60, rutaACarpeta + "/calabaza_derecha.png");
       
        
        return new Sprites(mapeoEstadoImagen, 90);
    }

     public Sprites getFantasma() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(30, rutaACarpeta + "/fantasma_izquierda.png");
        mapeoEstadoImagen.put(60, rutaACarpeta + "/fantasma_derecha.png");
       
        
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
        return new Sprites( getMapeoEstadoImagenHardcoding ("bola_de_nieve.png"), 0);
    }

     public Sprites getBolaDeFuego() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("bola_de_fuego.png"), 0);
    }

     public Sprites getBomba() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("bomba.png"), 0);
    }
}
