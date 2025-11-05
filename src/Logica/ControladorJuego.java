package Logica;

public interface ControladorJuego {
    public void iniciar();
    public void cambiarModoJuego(int modo);
    public void cambiarDireccionJugador(int direccion);
    public void lanzarProyectilDeNieve();
    public void saltarJugador();
    public void setDatosJugador(String nombre, Top5Usuarios ranking);
    //public void subirEscalera();
    //public void bajarEscalera();
    //public void detenerMovimientoVertical();
    public void jugadorArriba();
    public void jugadorAbajo();
    public void cambiarEstiloJuego(int estilo);

}


