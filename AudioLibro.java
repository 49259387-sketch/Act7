package Actividad7_Lafuente;

public final class AudioLibro extends Libro {
	 private float duracion;
	 private String Narrador;
	
	
	public AudioLibro(String titulo, String autor, int ejemplares, int prestados, float duracion, String narrador) {
		super(titulo, autor, ejemplares, prestados);
		this.duracion = duracion;
		Narrador = narrador;
	}
	
	public AudioLibro() {
		super();
		// TODO Auto-generated constructor stub
	 }


	public float getDuracion() {
		return duracion;
	}


	public void setDuracion(float duracion) {
		this.duracion = duracion;
	}


	public String getNarrador() {
		return Narrador;
	}


	public void setNarrador(String narrador) {
		Narrador = narrador;
	}

	@Override
	public String toString() {
		return "AudioLibro [duracion=" + duracion + ", Narrador=" + Narrador + ", getAutor()=" + getAutor()
				+ ", getEjemplares()=" + getEjemplares() + ", getPrestados()=" + getPrestados() + ", getTitulo()="
				+ getTitulo() + ", prestamo()=" + prestamo(); }
		
		public void MostrarDatos() {
			System.out.println(toString());
		}
		
	
	
	
	
	
	
}
