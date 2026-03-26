package Actividad5Lafuente;



public class Libro {
	String titulo, autor;
	int ejemplares, ISBN;
	boolean devolucion , prestamo ;
	
	public Libro() {
		
	}
	
	

	

	public Libro(String titulo, String autor, int ISBN, int ejemplares, boolean devolucion, boolean prestamo) {
		this.titulo = titulo;
		this.autor = autor;
		this.ISBN = ISBN;
		this.ejemplares = ejemplares;
		this.devolucion = devolucion;
		this.prestamo = prestamo;
	}

		 


	public Libro(Libro p) {
		this.titulo = p.titulo;
		this.autor = p.autor;
		ISBN = p.ISBN;
		this.ejemplares = p.ejemplares;
		this.devolucion = p.devolucion;
		this.prestamo = p.prestamo;
	}





	public String getTitulo() {
		return titulo.toUpperCase();
	}


	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}


	public String getAutor() {
		return autor;
	}


	public void setAutor(String autor) {
		this.autor = autor;
	}


	public int getISBN() {
		return ISBN;
	}


	public void setISBN(int ISBN) {
		this.ISBN = ISBN;
	}


	public int getEjemplares() {
		return ejemplares;
	}


	public void setEjemplares(int ejemplares) {
		this.ejemplares = ejemplares;
	}

	public boolean isDevolucion() {
		return devolucion;
	}

	public void setDevolucion(boolean devolucion) {
		this.devolucion = devolucion;
	}

	public boolean isPrestamo() {
		return prestamo;
	}

	public void setPrestamo(boolean prestamo) {
		this.prestamo = prestamo;
	}

	
	
	
	
	public String datos() {
		
		
		return " [titulo=" + titulo.toUpperCase() + ", autor=" + autor + ", ISBN=" + ISBN + ", ejemplares=" + ejemplares
				+ ", devolucion=" + devolucion + ", prestamo=" + prestamo + "]";
	}
	

	public void mostrarDatos() {
		System.out.println(datos());
	}
	
	public int restaP() {
		 ejemplares = ejemplares - 1;
		 return ejemplares;
	}
		
	public int sumaD() {
		 ejemplares = ejemplares + 1;
		 return ejemplares;
	}
	
	public boolean devolucion() {
		System.out.println("Libro devuelto");
		devolucion = true;
		sumaD();
		return devolucion;
	}
	
	public boolean prestamo() {
		


	
	if (ejemplares >= 1) {
		System.out.println("Prestamo Realizado ");
		prestamo = true;
		restaP();                
	}
	else {
		System.err.println("No hay stockssss");
	}
	 return prestamo;
	}

}
