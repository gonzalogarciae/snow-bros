package Fabricas;

import java.util.Map;

public class Sprites {
	
	protected Map<Integer,String> mapeoImagenEstado;
	protected int estadoActual;
	
	public Sprites (Map<Integer,String> mapeoEstadoImagen, int estadoActual) {
		this.mapeoImagenEstado = mapeoEstadoImagen;
		this.estadoActual = estadoActual;
	}
	
	public void set_estadoActual(int estadoActual){
		this.estadoActual = estadoActual;
	}

	public String get_ruta_imagen_actual() {
		return mapeoImagenEstado.get(estadoActual);
	}

}
