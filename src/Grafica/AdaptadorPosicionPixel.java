package Grafica;

public class AdaptadorPosicionPixel {
	
	public static int transformarX(int x) {
		return x;
	}

	public static int transformarY(int y) {
		return ConstantesVistas.LONGITUD_JUEGO - y;
	}
    
}
