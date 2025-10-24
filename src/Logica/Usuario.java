package Logica;

public class Usuario implements Comparable<Usuario>{

    private String nombreUsuario;
    private int puntaje;

    public Usuario(String nombreUsuario, int puntaje) {
        this.nombreUsuario = nombreUsuario;
        this.puntaje = puntaje;
    }

    public String getUsuario() {
        return nombreUsuario;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public int compareTo(Usuario otro) {
        return Integer.compare(otro.getPuntaje(), this.puntaje);
    }

    public String toString() {
        return nombreUsuario + ":" + puntaje;
    }
}
