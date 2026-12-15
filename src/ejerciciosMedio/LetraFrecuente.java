package ejerciciosMedio;

import java.util.Scanner;

public class LetraFrecuente {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Dame un texto: ");
		String texto = sc.nextLine();
		
		int[] contadores = contarLetras(texto);
		mostrarResultados(contadores);
		
		sc.close();
	}
	
	public static int[] contarLetras(String texto) {
		int[] contadores = new int[26];
		String textoLimpio = texto.trim().toLowerCase();
		
		for (int i = 0; i < texto.length(); i++) {
			char c = textoLimpio.charAt(i);
			
			if (c >= 'a' && c <= 'z') {
				contadores[c - 'a']++;
			}
		}
		
		return contadores;
	}
	
	public static void mostrarResultados (int[] contadores) {
		int maxApariciones = 0;
		char letraMasFrecuente = ' ';
		
		for (int i = 0; i < contadores.length; i++) {
			if (contadores[i] > 0) {
				char c = (char) ('a' + i);
				String textoVeces = (contadores[i] == 1) ? " vez" : " veces";
				System.out.println("La letra " + c + " aparece " + contadores[i] + textoVeces);
				
				if (contadores[i] > maxApariciones) {
					maxApariciones = contadores[i];
					letraMasFrecuente = c;
				}
			} 
		}
		
		if (maxApariciones > 0) {
			String textoVecesMax = (maxApariciones == 1) ? " vez" : " veces";
			System.out.println("La letra más frecuente es la " + letraMasFrecuente + ", que sale " + maxApariciones + textoVecesMax);
		} else {
			System.out.println("No se ha encontrado ninguna letra en el texto");
		}
	}

}
