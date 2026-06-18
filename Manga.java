package Actividad7_Lafuente;

// Java no permite que una clase herede de dos clases
//	al mismo tiempo. Se aplica la regla de herencia simple,
//	donde una clase solo puede extender una única clase padre.
  

public class Manga extends Libro //,MaterialDigital 
	{
	 private String ilustrador;
	 private  int tomo;
	 public Manga() {
		super();
		// TODO Auto-generated constructor stub
	 }

	 public Manga(String titulo, String autor, int ejemplares, int prestados, String ilustrador, int tomo) {
		super(titulo, autor, ejemplares, prestados);
		this.ilustrador = ilustrador;
		this.tomo = tomo;
	 }

	 public String getIlustrador() {
		 return ilustrador;
	 }

	 public void setIlustrador(String ilustrador) {
		 this.ilustrador = ilustrador;
	 }

	 public int getTomo() {
		 return tomo;
	 }

	 public void setTomo(int tomo) {
		 this.tomo = tomo;
	 }

	 @Override
	 public String toString() {
		return "Manga [ilustrador=" + ilustrador + ", tomo=" + tomo + ", Autor=" + getAutor()
				+ ", Ejemplares=" + getEjemplares() + ", Prestados=" + getPrestados() + ", Titulo="
				+ getTitulo() ;
				
	 }
	 
	 
	 
	


	public void MostrarDatos() {
		System.out.println(toString());
	}
	
	
	
	
	

}




