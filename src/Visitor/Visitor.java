package Visitor;

import Enemigo.*;
import Logica.Jugador;
import Proyectil.ProyectilDeNieve;

public interface Visitor{
    public void visit(Jugador j);
    public void visit(RanaDeFuego r);
    public void visit(TrollAmarillo t);
    public void visit(DemonioRojo d);
    public void visit(Fantasma f);
    public void visit(Calabaza c);
    public void visit(Moghera m);
    public void visit(Kamakichi k);
    public void visit(ProyectilDeNieve b);
}