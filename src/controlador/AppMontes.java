
package controlador;

import java.util.ArrayList;
import modelo.Monte;
import vista.VistaMontes;
import recursos.FicherosMonte; 

public class AppMontes {

	private static ArrayList<Monte> listaMontes; // Declaramos la lista de montes

	public static void main(String[] args) {

		// Inicializamos la lista
		listaMontes = new ArrayList<Monte>();

		// Iniciamos el programa
		iniciar();

	}

	public static void iniciar() {

		int opcion;

		// Aquí irá la gestión del menú

		do {

			VistaMontes.mostrarMenu(); // Mostrar el menu

			opcion = VistaMontes.pedirOpcion();

			switch (opcion) {

			case 1:

				cargarMontesTXT();
				break;

			case 2:

				cargarMontesBD();
				break;

			case 3:

				anhadirMonte();
				break;

			case 4:

				mostrarMontes();
				break;

			case 5:

				buscarMonte();
				break;

			case 6:

				eliminarMonte();
				break;

			case 7:

				guardarMontesBD();
				break;

			case 0:

				System.out.println("Fin del programa.");
				break;

			default:

				System.out.println("Opcion incorrecta.");

			}
			
		} while (opcion != 0);
		
		

	}

	private static void cargarMontesTXT() {
		
		 listaMontes = FicherosMonte.cargarMontes();
		 System.out.println("Montes cargados correctamente.");
		
	}

	private static void cargarMontesBD() {
		// TODO Auto-generated method stub
		
	}

	private static void anhadirMonte() {
		
		Monte monte = VistaMontes.solicitarNuevoMonte();
		
		listaMontes.add(monte);
		
	}

	private static void mostrarMontes() {
		
		// 1. Comprobamos si la lista esta vacia
		
		if (listaMontes.isEmpty()) {
			System.out.println("No hay montes cargados.");
		} else {
			
			// 2. Recorremos la lista de montes y mostramos cada monte
			
			for (int i = 0; i < listaMontes.size(); i++) {
				
				VistaMontes.mostrarMonte(listaMontes.get(i));
				
			}
			
		}
		
		
	}

	private static void buscarMonte() {  //no entiendo una mierda 
		
		
		 String nombre = VistaMontes.pedirNombreBuscar();

		    for (int i = 0; i < listaMontes.size(); i++) {

		        if (listaMontes.get(i).getNombre().equals(nombre)) {

		            VistaMontes.mostrarMonte(listaMontes.get(i));
		            return;
		        }
		    }

		    System.out.println("No se ha encontrado el monte.");

		}
		
	

	private static void eliminarMonte() {
		
		String nombre = VistaMontes.pedirNombreEliminar();

	    for (int i = 0; i < listaMontes.size(); i++) {

	        if (listaMontes.get(i).getNombre().equals(nombre)) {

	            listaMontes.remove(i);
	            System.out.println("Monte eliminado correctamente.");
	            return;
	        }
	    }

	    System.out.println("No se ha encontrado el monte.");
		
	}
	
	
	

	private static void guardarMontesBD() {
		// TODO Auto-generated method stub
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}