package Unidad4;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Ejercicio24 {

	private static Scanner scanner;

	public static void main(String[] args) {

		Queue<String> cola = new LinkedList<>();

		cargarDocumentos(cola);
		imprimirDocumentos(cola);

	}

	public static void cargarDocumentos(Queue<String> cola) {

		scanner = new Scanner(System.in);
		String documento;

		System.out.println("Ingrese los documentos.");
		System.out.println("Escriba 'imprimir' para comenzar la impresión.");

		while (true) {

			System.out.print("Documento: ");
			documento = scanner.nextLine();

			if (documento.equalsIgnoreCase("imprimir")) {
				break;
			}

			cola.add(documento);

		}

	}

	public static void imprimirDocumentos(Queue<String> cola) {

		System.out.println("\nImprimiendo documentos...");

		while (!cola.isEmpty()) {

			System.out.println("Documento impreso: " + cola.poll());

		}

		System.out.println("No quedan documentos en la cola.");

	}

}