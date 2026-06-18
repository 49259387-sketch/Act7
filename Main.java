package Actividad7_Lafuente;


public class Main {

	public static void main(String[] args) {
		
		Manga manga1 = new Manga ();
		
		manga1.setTitulo("Los 3 marcianos");
		manga1.setAutor("Akira yama");
		manga1.setIlustrador("Yamamuro");
		manga1.setEjemplares(1);
		manga1.setTomo(2);
		
		Manga manga2 = new Manga ();
		
		manga2.setTitulo("Rama 2/9");
		manga2.setAutor("kojimal");
		manga2.setIlustrador("kojibien");
		manga2.setEjemplares(4);
		manga2.setTomo(7);
		
		AudioLibro AudLib1 = new AudioLibro();

		AudLib1.setTitulo("Heroinas ganadoras");
		AudLib1.setAutor("Pickel");
		AudLib1.setEjemplares(8);
		AudLib1.setDuracion(60);
		AudLib1.setNarrador("Lavat");

		AudioLibro AudLib2 = new AudioLibro();

		AudLib2.setTitulo("Rent a cat");
		AudLib2.setAutor("Laionel");
		AudLib2.setEjemplares(3);
		AudLib2.setDuracion(60);
		AudLib2.setNarrador("Lalo Garzo");
		
		
		System.err.println("-----MANGA 1------\n");
		manga1.prestamo();
		manga1.MostrarDatos();
		manga1.Devolucion();
		manga1.prestamo();
		manga1.prestamo();
		manga1.MostrarDatos();
		
		System.err.println("-----MANGA 2------\n");
		manga2.prestamo();
		manga2.MostrarDatos();
		manga2.Devolucion();
		manga2.prestamo();
		manga2.prestamo();
		manga2.MostrarDatos();
		
		
		System.err.println("-----Audio Libro 1------\n");
		AudLib1.prestamo();
		AudLib1.prestamo();
		AudLib1.MostrarDatos();
		AudLib1.Devolucion();
		AudLib1.prestamo();
		AudLib1.prestamo();

		AudLib1.MostrarDatos();
		
		System.err.println("-----Audio Libro 2------\n");
		AudLib2.prestamo();
		AudLib2.MostrarDatos();
		AudLib2.Devolucion();
		AudLib2.prestamo();
		AudLib2.prestamo();
		AudLib2.MostrarDatos();
		
		

		
		

	
		
		
		
		
	}

}
