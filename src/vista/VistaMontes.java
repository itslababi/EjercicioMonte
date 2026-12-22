
package vista;

import java.util.Scanner;
import modelo.Monte;


public class VistaMontes {
	
	public static Scanner teklado = new Scanner(System.in);

    public static void mostrarMenu() {

        System.out.println("MENU PRINCIPAL");
        System.out.println("1.- Cargar montes (txt)");
        System.out.println("2.- Cargar montes (bd)");
        System.out.println("3.- Añadir monte");
        System.out.println("4.- Mostrar montes");
        System.out.println("5.- Mostrar monte por nombre");
        System.out.println("6.- Eliminar monte");
        System.out.println("7.- Guardar montes (bd)");
        System.out.println("0.- Fin");

    }

    public static int pedirOpcion() {

        Scanner teklado = new Scanner(System.in);

        System.out.print("Introduce una opción: ");
        int opcion = teklado.nextInt();

        return opcion;

    }
    
    
    // Creamos un metodo que simplemente muestre los montes, y lo llamaremos en el metodo mostrarMontes de la APPMONTES
    
    

		public static void mostrarMonte(Monte monte) {
			
			System.out.println("===== LISTADO DE MONTES =====");
			System.out.println("Nombre       Provincia      Altura     Coor    Macizo     Ruta  ");
			System.out.println(monte);
			
		}
    
    
    // crearemos un metodo para añadir un monte nuevo
		
		
		
		
		public static Monte solicitarNuevoMonte() {
			
			
			// 1. Recoger los 6 datos
			
				System.out.println("Introduce el nombre del monte:");
			    String nombre = teklado.nextLine();

			    System.out.println("Introduce la provincia:");
			    String provincia = teklado.nextLine();

			    System.out.println("Introduce la altura:");
			    int altura = teklado.nextInt();
			    teklado.nextLine();

			    System.out.println("Introduce las coordenadas:");
			    String coordenadas = teklado.nextLine();

			    System.out.println("Introduce el macizo:");
			    String macizo = teklado.nextLine();

			    System.out.println("Introduce la ruta:");
			    String ruta = teklado.nextLine();
			    
			    // 2. Crear el objeto Monte
			    
			    Monte monte = new Monte(nombre, provincia, altura, coordenadas, macizo, ruta);
			    
			    // 3. Devolver el objeto
			    
			    return monte; 
			
			
		}

		
		// creamos un metodo para buscar el monte 
		
		public static String pedirNombreBuscar() {
			
			System.out.println("Introduce el nombre del monte:");
		    String nombre = teklado.nextLine();

		    return nombre;
	}
		
		
		// creamos un metodo que pregunte que monte quiere eliminar
		
		public static String pedirNombreEliminar() {

		    System.out.println("Introduce el nombre del monte:");
		    String nombre = teklado.nextLine();

		    return nombre;
		}
		
		
		
		
		
		
		
		
		
		
		
		
    

}