package Fabricas;

import java.util.HashMap;
import java.util.Map;

public abstract class FabricaSprites {
    
    protected String rutaACarpeta;
        
    protected FabricaSprites(String rutaACarpeta) {
        this.rutaACarpeta = rutaACarpeta;
    }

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

        mapeoEstadoImagen.put(1, rutaACarpeta + "/jugador_parado_derecha.png");
        mapeoEstadoImagen.put(-1, rutaACarpeta + "/jugador_parado_izquierda.png");

        mapeoEstadoImagen.put(-2, rutaACarpeta + "/jugador_caminar_izquierda.gif");
        mapeoEstadoImagen.put(2, rutaACarpeta + "/jugador_caminar_derecha.gif");

        mapeoEstadoImagen.put(-4, rutaACarpeta + "/jugador_correr_izquierda.gif");
        mapeoEstadoImagen.put(4, rutaACarpeta + "/jugador_correr_derecha.gif");

        mapeoEstadoImagen.put(3, rutaACarpeta + "/jugador_saltar_derecha.png");
        mapeoEstadoImagen.put(-3, rutaACarpeta + "/jugador_saltar_izquierda.png");

        mapeoEstadoImagen.put(-5, rutaACarpeta + "/jugador_parado_izquierda_invencible.gif");
        mapeoEstadoImagen.put(5, rutaACarpeta + "/jugador_parado_derecha_invencible.gif");

        mapeoEstadoImagen.put(-6, rutaACarpeta + "/jugador_caminar_izquierda_invencible.gif");
        mapeoEstadoImagen.put(6, rutaACarpeta + "/jugador_caminar_derecha_invencible.gif");

        mapeoEstadoImagen.put(-7, rutaACarpeta + "/jugador_correr_izquierda_invencible.gif");
        mapeoEstadoImagen.put(7, rutaACarpeta + "/jugador_correr_derecha_invencible.gif");

        mapeoEstadoImagen.put(8, rutaACarpeta + "/jugador_saltar_derecha_invencible.gif");
        mapeoEstadoImagen.put(-8, rutaACarpeta + "/jugador_saltar_izquierda_invencible.gif");
        
        mapeoEstadoImagen.put(0,rutaACarpeta+"/jugador_morir.gif");

        mapeoEstadoImagen.put(10, rutaACarpeta + "/jugador_disparo_derecha.gif");
        mapeoEstadoImagen.put(-10, rutaACarpeta + "/jugador_disparo_izquierda.gif");

        mapeoEstadoImagen.put(-11, rutaACarpeta + "/jugador_empujando_izquierda.gif");
        mapeoEstadoImagen.put(11, rutaACarpeta + "/jugador_empujando_derecha.gif");

        mapeoEstadoImagen.put(-12, rutaACarpeta + "/jugador_empujando_izquierda_invencible.gif");
        mapeoEstadoImagen.put(12, rutaACarpeta + "/jugador_empujando_derecha_invencible.gif");

        mapeoEstadoImagen.put(91, rutaACarpeta + "/jugador_caido.png");
        mapeoEstadoImagen.put(89, rutaACarpeta + "/jugador_escalando.gif");
        mapeoEstadoImagen.put(31, rutaACarpeta + "/jugador_izquierda_invulnerable.gif");
        mapeoEstadoImagen.put(61, rutaACarpeta + "/jugador_derecha_invulnerable.gif");

        return new Sprites(mapeoEstadoImagen, 1);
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
        return new Sprites( getMapeoEstadoImagenHardcoding ("pocion_azul.gif"), 0);
    }
    
    public Sprites getPocionVerde() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("pocion_verde.gif"), 0);
    }
    
    public Sprites getPocionRoja() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("pocion_roja.gif"), 0);
    }
    
    public Sprites getVidaExtra() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("vida_extra.gif"), 0);
    }
    
    public Sprites getFruta() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("fruta.gif"), 25);
    }
    
    public Sprites getMoghera() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(-1, rutaACarpeta + "/moghera_izquierda.gif");
        mapeoEstadoImagen.put(1, rutaACarpeta + "/moghera_derecha.gif");
        return new Sprites( mapeoEstadoImagen, 1);
    }
    
    public Sprites getKamakichi() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("kamikachi.gif"), 0);
    }
    
    public Sprites getDemonioRojo() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(1, rutaACarpeta + "/demonio_rojo_derecha.gif");
        mapeoEstadoImagen.put(-1, rutaACarpeta + "/demonio_rojo_izquierda.gif");
        mapeoEstadoImagen.put(11, rutaACarpeta + "/demonio_rojo_atrapado1.gif");
        mapeoEstadoImagen.put(12, rutaACarpeta + "/demonio_rojo_atrapado2.gif");
        mapeoEstadoImagen.put(13, rutaACarpeta + "/demonio_rojo_atrapado3.gif");
        mapeoEstadoImagen.put(14, rutaACarpeta + "/bola_de_nieve.png");
        mapeoEstadoImagen.put(15, rutaACarpeta + "/bola_de_nieve_girar.gif");
        mapeoEstadoImagen.put(16, rutaACarpeta + "/fruta.gif");
         mapeoEstadoImagen.put(17, rutaACarpeta + "/pocion_verde.gif");
         mapeoEstadoImagen.put(18, rutaACarpeta + "/pocion_azul.gif");
         mapeoEstadoImagen.put(19, rutaACarpeta + "/pocion_azul.gif");

        
        return new Sprites(mapeoEstadoImagen, 1);
    }
    
    public Sprites getTrollAmarillo() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(-1, rutaACarpeta + "/troll_amarillo_izquierda.gif");
        mapeoEstadoImagen.put(1, rutaACarpeta + "/troll_amarillo_derecha.gif");
        mapeoEstadoImagen.put(11, rutaACarpeta + "/troll_amarillo_atrapado1.gif");
        mapeoEstadoImagen.put(12, rutaACarpeta + "/troll_amarillo_atrapado2.gif");
        mapeoEstadoImagen.put(13, rutaACarpeta + "/troll_amarillo_atrapado3.gif");
        mapeoEstadoImagen.put(14, rutaACarpeta + "/bola_de_nieve.png");
        mapeoEstadoImagen.put(16, rutaACarpeta + "/fruta.gif");
         mapeoEstadoImagen.put(17, rutaACarpeta + "/pocion_verde.gif");
         mapeoEstadoImagen.put(18, rutaACarpeta + "/pocion_azul.gif");
         mapeoEstadoImagen.put(19, rutaACarpeta + "/pocion_azul.gif");
        
        return new Sprites(mapeoEstadoImagen, 1);
    }

	 public Sprites getRanaDeFuego() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(-1, rutaACarpeta + "/rana_de_fuego_izquierda.gif");
        mapeoEstadoImagen.put(1, rutaACarpeta + "/rana_de_fuego_derecha.gif");
        mapeoEstadoImagen.put(11, rutaACarpeta + "/rana_de_fuego_atrapado1.gif");
        mapeoEstadoImagen.put(12, rutaACarpeta + "/rana_de_fuego_atrapado2.gif");
        mapeoEstadoImagen.put(13, rutaACarpeta + "/rana_de_fuego_atrapado3.gif");
        mapeoEstadoImagen.put(14, rutaACarpeta + "/bola_de_nieve.png");
        mapeoEstadoImagen.put(16, rutaACarpeta + "/fruta.gif");
        mapeoEstadoImagen.put(17, rutaACarpeta + "/pocion_verde.gif");
         mapeoEstadoImagen.put(18, rutaACarpeta + "/pocion_azul.gif");
         mapeoEstadoImagen.put(19, rutaACarpeta + "/pocion_azul.gif");

        return new Sprites(mapeoEstadoImagen, 1);
     }

     public Sprites getCalabaza() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(-1, rutaACarpeta + "/calabaza_izquierda.gif");
        mapeoEstadoImagen.put(1, rutaACarpeta + "/calabaza_derecha.gif");
        mapeoEstadoImagen.put(0, rutaACarpeta + "/bola_de_nieve.png");
        
        return new Sprites(mapeoEstadoImagen, 1);
    }

     public Sprites getFantasma() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(-1, rutaACarpeta + "/fantasma_izquierda.gif");
        mapeoEstadoImagen.put(1, rutaACarpeta + "/fantasma_derecha.gif");
        mapeoEstadoImagen.put(0, rutaACarpeta + "/bola_de_nieve.png");
        
        return new Sprites(mapeoEstadoImagen, 1);
    }

     public Sprites getPlataformaMovil() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("plataforma_movil.png"), 0);
    }

     public Sprites getPlataformaEstatica() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(0, rutaACarpeta + "/Plataformas/plat_start.png");
        return new Sprites(mapeoEstadoImagen, 0);
    }

    public Sprites getPlataformaEstaticaTipo(String tipo) {
        Map<Integer, String> mapeoEstadoImagen = new HashMap<>();
        String ruta = rutaACarpeta + "/Plataformas/";
        switch (tipo) {
            case "start":
                ruta += "plat_start.png";
                break;
            case "unit":
                ruta += "plat_unit.png";
                break;
            case "end":
                ruta += "plat_end.png";
                break;
            default:
                ruta += "plat_unit.png"; 
        }

        mapeoEstadoImagen.put(0, ruta);
        return new Sprites(mapeoEstadoImagen, 0);
    }

     public Sprites getPlataformaQuebradiza() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("plataforma_quebradiza.jpeg"), 0);
    }

     public Sprites getProyectilDeNieve() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(-1, rutaACarpeta + "/disparo_normal_izquierda.gif");
        mapeoEstadoImagen.put(1, rutaACarpeta + "/disparo_normal_derecha.gif");

        mapeoEstadoImagen.put(-2, rutaACarpeta + "/disparo_grande_izquierda.gif");
        mapeoEstadoImagen.put(2, rutaACarpeta + "/disparo_grande_derecha.gif");
        
        return new Sprites(mapeoEstadoImagen, 1);

    }

     public Sprites getBolaDeFuego() {
        Map<Integer,String> mapeoEstadoImagen = new HashMap<Integer,String>();
        mapeoEstadoImagen.put(-1, rutaACarpeta + "/bola_de_fuego_izquierda.gif");
        mapeoEstadoImagen.put(1, rutaACarpeta + "/bola_de_fuego_derecha.gif");
        
        return new Sprites(mapeoEstadoImagen, 1);
     }

     public Sprites getBomba() {
        return new Sprites( getMapeoEstadoImagenHardcoding ("bomba.gif"), 0);
    }
}
