package Logica;

public class Usuario {

    private String nombreUsuario;
    private int puntaje;

    public Usuario(String nombreUsuario, int puntaje) {
        this.nombreUsuario = nombreUsuario;
        this.puntaje = puntaje;
    }

    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }
    
    public String getUsuario() {
        return nombreUsuario;
    }

    public int getPuntaje() {
        return puntaje;
    }

}
