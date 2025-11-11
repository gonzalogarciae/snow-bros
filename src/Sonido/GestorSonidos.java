package Sonido;

import java.util.HashMap;
import java.util.Map;

public class GestorSonidos {
    private static GestorSonidos instancia;
    private final Map<String, Sonido> sonidos = new HashMap<>();
    private static final String RUTA_BASE = "SonidosOriginal/";

    private GestorSonidos() {
        cargarSonidos();
    }

    public static GestorSonidos getInstancia() {
        if (instancia == null) {
            instancia = new GestorSonidos();
        }
        return instancia;
    }

    private void cargarSonidos() {
        sonidos.put("salto", new SonidoGenerico(RUTA_BASE + "SnowBros_salto.wav"));
        sonidos.put("empujarBolaDeNieve", new SonidoGenerico(RUTA_BASE + "SnowBros_empujarBolaDeNieve.wav"));
        sonidos.put("bola_nieve", new SonidoGenerico(RUTA_BASE + "SnowBros_disparo.wav"));
        sonidos.put("nivel", new SonidoGenerico(RUTA_BASE + "SnowBros_SonidoFondo.wav"));
        sonidos.put("muerte", new SonidoGenerico(RUTA_BASE + "SnowBros_muerte.wav"));
        sonidos.put("powerUp", new SonidoGenerico(RUTA_BASE + "SnowBros_powerUp.wav"));
        sonidos.put("panelPantalla", new SonidoGenerico(RUTA_BASE + "SnowBros_SonidoPanelPantalla.wav"));
        sonidos.put("disparo", new SonidoGenerico(RUTA_BASE + "SnowBros_disparo.wav"));
        sonidos.put("vidaExtra", new SonidoGenerico(RUTA_BASE + "SnowBros_vidaExtra.wav"));
        sonidos.put("bolaDeFuego", new SonidoGenerico(RUTA_BASE + "RanaDeFuego_bolaDeFuego.wav"));
        sonidos.put("Boton", new SonidoGenerico(RUTA_BASE + "SnowBros_botones.wav"));
        sonidos.put("puntaje", new SonidoGenerico(RUTA_BASE + "SnowBros_puntaje.wav"));
        sonidos.put("spawn", new SonidoGenerico(RUTA_BASE + "SnowBros_spawn.wav"));
        sonidos.put("gameOver", new SonidoGenerico(RUTA_BASE + "SnowBros_gameOver.wav"));
        sonidos.put("win", new SonidoGenerico(RUTA_BASE + "SnowBros_win.wav"));
    }

    public void reproducir(String clave) {
        Sonido sonido = sonidos.get(clave);
        if (sonido != null) {
            sonido.reproducir();
        } else {
            System.err.println("Sonido no encontrado: " + clave);
        }
    }

   public void loop(String clave) {
        System.out.println("Looping sound: " + clave);
        Sonido sonido = sonidos.get(clave);
        if (sonido != null) {
            sonido.loop();
        } else {
            System.err.println("Sonido no encontrado: " + clave);
        }
    }

    public void detener(String clave) {
        Sonido sonido = sonidos.get(clave);
        if (sonido != null) {
            sonido.detener();
        }
    }

    public void detenerTodos() {
        for (Sonido sonido : sonidos.values()) {
            if (sonido != null) {
                sonido.detener();
            }
        }
    }
}
