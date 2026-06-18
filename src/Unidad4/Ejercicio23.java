package Unidad4;

import java.util.Scanner;
import java.util.Stack;

public class Ejercicio23 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Stack<Character> pila = new Stack<>();
		
		System.out.println("------Bienvenido------");
		System.out.println("Ingrese una palabra");
		String PalabraIngresada = scanner.nextLine();
		
		cargarPalabra(PalabraIngresada, pila);

		String PalabraInvertir = invertirPalabra(pila);
		System.out.println("Palabra invertida: " + PalabraInvertir);
		
		scanner.close();
	}

	private static void cargarPalabra(String PalabraIngresada, Stack<Character> pila) {
		for (int i = 0; i < PalabraIngresada.length(); i++) {
			pila.push(PalabraIngresada.charAt(i));
		}
	}

	private static String invertirPalabra(Stack<Character> pila) {
		String PalabraInvertir = "";
		while (!pila.empty()) {
			PalabraInvertir += pila.pop();
		}
		return PalabraInvertir;
	}

}
