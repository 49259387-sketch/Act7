package Actividad5Lafuente;



public class Main {

	public static void main(String[] args) {
		
		Libro libro1 = new Libro ();
		
		libro1.setTitulo("Los 3 marranos");
		libro1.setAutor("Chespirk");
		libro1.setISBN(348);
		libro1.setEjemplares(4);
		libro1.setPrestamo(false);
		libro1.setDevolucion(false);
		
		Libro libro2 = new Libro(libro1);
		libro2.setISBN(7899); 
		libro2.setEjemplares(2);
		
		Libro libro3 = new Libro ("La caperucita rosa", "Maria elena wolf", 786, 2, false, false);
		
		Libro libro4 = new Libro ("Picocho", "Coffler", 4532-12, 5, false, false);

		Libro libro5 = new Libro ("El pirata de los anillos", "Goku", 64523-2, 10, false, false);
		
		Libro libro6 = new Libro ("Scott pilgom", "Tsubasa", 878-2, 8, false, false);
		
		Libro libro7 = new Libro ("Sprayderman", "Wallace ", 889-4, 0, false, false);
		
		
		
		System.err.println("-----PERSONA 1------\n");
		libro1.prestamo();
		libro1.mostrarDatos();
		libro1.devolucion();
		libro1.mostrarDatos();
		
		
		
		System.err.println("\n-----PERSONA 2------\n");
		libro2.prestamo();
		libro2.mostrarDatos();
		libro2.devolucion();
		libro2.mostrarDatos();
		
		System.err.println("\n-----PERSONA 3------\n");
		libro3.prestamo();
		libro3.mostrarDatos();
		libro3.devolucion();
		libro3.mostrarDatos();
		
	
		System.err.println("\n-----PERSONA 4------\n");
		libro6.prestamo();
		libro6.mostrarDatos();
		libro6.devolucion();
		libro6.mostrarDatos();
		
		System.err.println("\n-----PERSONA 5------\n");
		libro7.prestamo();
		libro7.mostrarDatos();
		libro7.devolucion();
		libro7.mostrarDatos();
		
	}

}
