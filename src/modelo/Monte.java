package modelo;

public class Monte {
	
	private String nombre;
	private String provincia;
	private int altura;
	private String coordenadas;
	private String macizo;
	private String ruta;
	
	public Monte(String nombre, String provincia, int altura, String coordenadas, String macizo, String ruta) {
		
		this.nombre = nombre;
		this.provincia = provincia;
		this.altura = altura;
		this.coordenadas = coordenadas;
		this.macizo = macizo;
		this.ruta = ruta;
		
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public int getAltura() {
		return altura;
	}

	public void setAltura(int altura) {
		this.altura = altura;
	}

	public String getCoordenadas() {
		return coordenadas;
	}

	public void setCoordenadas(String coordenadas) {
		this.coordenadas = coordenadas;
	}

	public String getMacizo() {
		return macizo;
	}

	public void setMacizo(String macizo) {
		this.macizo = macizo;
	}

	public String getRuta() {
		return ruta;
	}

	public void setRuta(String ruta) {
		this.ruta = ruta;
	}

	@Override
	public String toString() {
		return "Monte [nombre=" + nombre + ", provincia=" + provincia + ", altura=" + altura + ", coordenadas="
				+ coordenadas + ", macizo=" + macizo + ", ruta=" + ruta + "]";
	}
	
	
	
	
	
	
	
	
	

}
