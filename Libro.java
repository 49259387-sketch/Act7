package Actividad7_Lafuente;



public class Libro {
    private String titulo;
    private String autor;
    private int ejemplares;
    private int prestados;

    //constructor por defecto
    public Libro() {
    }

    //constructor con parámetros
    public Libro(String titulo, String autor, int ejemplares, int prestados) {                                    
        this.titulo = titulo;
        this.autor = autor;
        this.ejemplares = ejemplares;
        this.prestados = prestados;
    }

    //getters y setters
    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getEjemplares() {
        return ejemplares;
    }

    public void setEjemplares(int ejemplares) {
        this.ejemplares = ejemplares;
    }

    public int getPrestados() {
        return prestados;
    }

    public void setPrestados(int prestados) {
        this.prestados = prestados;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    //método para realizar el prestamo de un libro
    public boolean prestamo() {
    	if (ejemplares >= 1) {

			ejemplares = ejemplares -= 1;

			System.out.println("Prestamo aceptado.....");

			return true;

		} else {



			System.out.println("Llegaste al limite....");

			System.out.println("-----------------");

			System.out.println("No se puede entregar");



			return false;

		}



	}



    //método para realizar la devolución de un libro
    public void Devolucion() {



		ejemplares = ejemplares += 1;

		System.out.println("Se a devuelto un ejemplar.   ");

	}

    //método toString sobrescrito para mostrar los datos de la clase Libro
    @Override
    public String toString() {
        return "titulo: " + titulo + "\nautor: " + autor +
                  "\nejemplares: " + ejemplares + "\nprestados: " + prestados;                                    
    }
   
}//Fin de la clase Fraccion