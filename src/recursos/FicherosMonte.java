package recursos;

import java.util.ArrayList;
import java.io.File; // representa el archivo
import java.io.FileReader; // abre el archivo para la lectura
import java.io.BufferedReader; // lee el contenido linea por linea
import java.io.IOException; // controla errores de lectura
import modelo.Monte; // permite crear objetos monte

public class FicherosMonte {

  private static final String SEPARADOR = ";";
	

	public static ArrayList<Monte> cargarMontes() {

		// 1. Crear e inicializar un ArrayList de objetos Monte.
		
		ArrayList<Monte> montes = new ArrayList<Monte>();

		// 2. Crear un objeto File indicando la ruta del archivo Mendiak.txt.

		File archivo = new File("src/recursos/Mendiak.txt");
		

		// 3. Abrir el archivo para su lectura utilizando FileReader
		// y BufferedReader. (uno lo abre y lee caracteres el otro linea por linea).
		
		FileReader caracter = null;
		BufferedReader bufy = null;
		
		try {
			
			 caracter = new FileReader(archivo);
			 bufy = new BufferedReader(caracter);
			
		} catch (IOException e) {
			
			System.out.println("Hay un error de lectura de fichero.");
			e.printStackTrace();
		}
		
		

		// 5. Leer el archivo línea por línea mediante readLine().
		
		String linea;
		
		
		try {
			
			while ((linea = bufy.readLine()) != null) {
				
				
				String[] datos = linea.split(SEPARADOR);   // 6. Separar los datos de cada línea utilizando split()
				
				 int altura = Integer.parseInt(datos[2]); 		// 7. Convertir los datos al tipo correspondiente

				 Monte monte = new Monte(      // 8. Crear un objeto Monte con los datos obtenidos.
					        datos[0],
					        datos[1],
					        altura,
					        datos[3],
					        datos[4],
					        datos[5]
					    ); 
				 
				 montes.add(monte);   // 9. Añadir cada objeto Monte al ArrayList.
					
			}
			
		} catch (IOException e) {
			System.out.println("Hay un problema para leer linea a linea su fichero, revise el buferedReader.");
			e.printStackTrace();
	}
		
	
		
		// 10. Cerrar el archivo y controlar posibles errores.
		
		try {
			
			bufy.close();
			caracter.close();
			
		} catch (IOException e) {
			System.out.println("Error al cerrar los ficheros.");
			e.printStackTrace();
		}
		

		// 11. Devolver el ArrayList con todos los montes.

		return montes;

	}

}
