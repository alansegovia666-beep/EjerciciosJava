package ejerciciosBase;

import java.util.Scanner;

public class BuscarElemento {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String[] nombres = {"Elena", "Javier", "Mateo", "Carla", "Pablo"};
		boolean encontrado = false;
		
		System.out.print("Dame un nombre: ");
		String nombre = sc.nextLine().trim();
		
		for (int i = 0; i < nombres.length; i++) {
			if (nombres[i].equalsIgnoreCase(nombre)) {
				System.out.println(nombre + " está en la posición " + i + " del array");
				encontrado = true;
			}
		}
		
		if (!encontrado) {
			System.out.println(nombre + " no está en el array de nombres");
		}
		
		sc.close();
	}

}
