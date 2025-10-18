package Sonidos;
import java.util.HashMap;
import java.util.Map;



public class GestorSonidos {
    private static final Map<String, Sonido> sonidos = new HashMap<>();
    private static final String RUTA_BASE = "Sonido_Mp3\\";
   

    static {
        // Cargar sonidos al iniciar
        sonidos.put("salto", new SonidoGenerico(RUTA_BASE + "SnowBros_salto.wav"));
        sonidos.put("colision", new SonidoGenerico(RUTA_BASE + "Caida.wav"));
        sonidos.put("bola_nieve", new SonidoGenerico(RUTA_BASE + "BolaDeNieve.wav"));
        sonidos.put("Invencible", new SonidoGenerico(RUTA_BASE + "PowerUp.wav"));
        sonidos.put("nivel", new SonidoGenerico(RUTA_BASE + "SnowBros_sonidoFondo.wav"));
        sonidos.put("win", new SonidoGenerico(RUTA_BASE + "SnowBros_Win.wav"));
        sonidos.put("boton", new SonidoGenerico(RUTA_BASE + "boton.wav"));
    }

    public static void reproducir(String clave) {
        Sonido sonido = sonidos.get(clave);
        if (sonido != null) {
            sonido.reproducir();
        } else {
            System.err.println(" Sonido no encontrado: " + clave);
        }
    }

   /*public static void loop(String clave) {
        Sonido sonido = sonidos.get(clave);
        if (sonido != null) {
            sonido.loop();
        }
    }*/

    public static void stop(String clave) {
        Sonido sonido = sonidos.get(clave);
        if (sonido != null) {
            sonido.pausar();
        }
    }
}


