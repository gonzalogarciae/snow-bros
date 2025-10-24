package Logica;

import java.util.*;
import java.io.*;

public class Top5Usuarios {

    private List<Usuario> puntajes;
    private static final String archivo = "Posiciones/Posiciones.txt";

    public Top5Usuarios() {
        puntajes = new ArrayList<>();
        cargarPuntajes();
    }

    public String getUsuarioPuesto(int puesto) {
        String usuario = "";
        if (puntajes.size() >= puesto) {
            usuario = puntajes.get(puesto - 1).getUsuario();
        }       
        return usuario;
    }

    public int getPuntajeUsuario(int puesto) {
        if (puntajes.size() >= puesto) {
            return puntajes.get(puesto - 1).getPuntaje();
        }   
        return 0;
    }

    public String getNombreUsuario(int puesto) {
        if (puntajes.size() >= puesto) {
            return puntajes.get(puesto - 1).getUsuario();
        }
        return "";
    }

    public void agregarUsuario(Usuario usuario) {
        puntajes.add(usuario);
        Collections.sort(puntajes);
        if(puntajes.size() > 5){
            puntajes = puntajes.subList(0, 5);
        }
        guardarPuntaje();
    }

    private void guardarPuntaje() {
        try(PrintWriter pw = new PrintWriter(new FileWriter(archivo,false))){
            for(Usuario e : puntajes){
                pw.println(e.toString());
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }

    public void cargarPuntajes() {
        puntajes.clear();
        File f = new File(archivo);
        if(!f.exists()) {
            return;
        }
        
        try(BufferedReader br = new BufferedReader(new FileReader(archivo))){
            String linea;
            int lineaNum = 0;
            while((linea = br.readLine()) != null){
                lineaNum++;
                
                String[] partes = linea.split(":");
                if(partes.length == 2){
                    String nombre = partes[0].trim();
                    int puntaje = Integer.parseInt(partes[1].trim());
                    puntajes.add(new Usuario(nombre, puntaje));
                } 
            }
        } catch(IOException | NumberFormatException e){
            e.printStackTrace();
        }
    }
}
