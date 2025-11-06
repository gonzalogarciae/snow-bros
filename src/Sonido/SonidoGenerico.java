package Sonido;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class SonidoGenerico implements Sonido {
  private Clip clip;

    public SonidoGenerico(String ruta)  {

     /*
   try {
           // ruta= "Sonido_Mp3\Jump.wav";
            java.net.URL url = getClass().getResource(ruta);
            if (url == null) {
                System.err.println("Archivo no encontrado: " + ruta);
                return;
            }

            AudioInputStream audioIn = AudioSystem.getAudioInputStream(url);
            clip = AudioSystem.getClip();
            clip.open(audioIn);

        } catch (Exception e) {
            System.err.println("Error al cargar sonido: " + ruta);
            e.printStackTrace();
        }*/
           try {
            String[] rutasAProbar = {
                ruta,
                ruta.substring(1),
                "/Sonido" + ruta,
                "Sonido" + ruta,
            };

            java.net.URL url = null;
            for (String rutaPrueba : rutasAProbar) {
                url = getClass().getResource(rutaPrueba);
                if (url != null) break;
            }

            if (url == null) {
                System.err.println("❌ Archivo no encontrado: " + ruta);
                return;
            }

            AudioInputStream audioIn = AudioSystem.getAudioInputStream(url);
            clip = AudioSystem.getClip();
            clip.open(audioIn);

        } catch (Exception e) {
            System.err.println("Error al cargar sonido: " + ruta);
            e.printStackTrace();
        }
    }



    public void reproducir() {
        if (clip != null) {
            clip.setFramePosition(0);
            clip.start();
        }
    }

    public void loop() {
        if (clip != null) {
            clip.setFramePosition(0);
            clip.loop(Clip.LOOP_CONTINUOUSLY); // Loop infinito
        }
    }

    public void pausar() {
        if (clip.isRunning()) {
            clip.stop();
        }
    }

    public void detener() {
        if (clip != null && clip.isRunning())
            clip.stop();

        if (clip != null)
            clip.setFramePosition(0);

    }
}
