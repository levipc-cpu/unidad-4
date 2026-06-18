package Unidad4;

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio21 {
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		ArrayList<String> lista = cargarLista();

		if (!lista.isEmpty()) {
			System.out.println("LISTA DE LOS NOMBRES");
			mostrarLista(lista);

			String ganador = sortearGanador(lista);
			System.out.println("El ganador del sorteo es :" + ganador);

		} else {
			System.out.println("No se ingresaron nombres para el sorteo.");
		}
	}

	private static ArrayList<String> cargarLista() {
		ArrayList<String> nombres = new ArrayList<>();

		String entrada = "";
		 
		System.out.println("Ingrese los nombres(para finalizar ponga (fin))");
		
		while (!entrada.equalsIgnoreCase("fin")) {
			System.out.println(">");
			entrada = scanner.nextLine();
			nombres.add(entrada);
		}
		nombres.remove(nombres.size() - 1);
		return nombres;
	}

	private static void mostrarLista(ArrayList<String> lista) {
		for (int i = 0; i < lista.size(); i++) {

			System.out.println((i + 1) + ": " + lista.get(i));
		}
		return;
	}

	private static String sortearGanador(ArrayList<String> lista) {
		int indiceGanador = (int) (Math.random() * lista.size());

		return lista.get(indiceGanador);
	}
}
