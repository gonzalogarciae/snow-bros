package Logica;

import java.awt.Rectangle;

public class HitBox {
    protected Rectangle rect;

    public HitBox(int x, int y, int ancho, int alto) {
        rect = new Rectangle(x, y, ancho, alto);
    }

    public int getX() { 
        return rect.x; 
    }

    public int getY() { 
        return rect.y; 
    }

    public int getAncho() { 
        return rect.width; 
    }
    
    public int getAlto() { 
        return rect.height; 
    }

    public Rectangle getRectangulo() {
        return rect;
    }

    public int getIzquierda() {
        return rect.x - rect.width / 2;
    }

    public int getDerecha() {
        return rect.x + rect.width / 2;
    }

    public void actualizar(int x, int y) {
        rect.setLocation(x, y);
    }

    public void eliminar(){
        rect.setBounds(0, 0, 0, 0);
    }

    public boolean colisionaCon(HitBox otra) {
        return rect.intersects(otra.rect);
    }
}
