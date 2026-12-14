package ejerciciosMedio;

import java.util.Random;

public class FrecuenciaDados {

	public static void main(String[] args) {
		int[] contadores = new int[13];

		simularLanzamientos(contadores, 10000);
		mostrarHistograma(contadores);
	}

	public static void simularLanzamientos(int[] contadores, int lanzamientos) {
		Random rand = new Random();

		for (int i = 0; i < lanzamientos; i++) {
			int dado1 = rand.nextInt(6) + 1;
			int dado2 = rand.nextInt(6) + 1;
			int suma = dado1 + dado2;
			contadores[suma]++;
		}
	}

	public static void mostrarHistograma(int[] contadores) {
		for (int i = 2; i <= 12; i++) {
			int numAsteriscos = contadores[i] / 100;
			System.out.printf("Suma %2d (%4d): ", i, contadores[i]);

			for (int j = 0; j < numAsteriscos; j++) {
				System.out.print("*");
			}

			System.out.println();
		}
	}
}
