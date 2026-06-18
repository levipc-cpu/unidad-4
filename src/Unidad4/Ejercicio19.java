package Unidad4;

public class Ejercicio19 {

	public static void main(String[] args) {
		int[][] tablero = MostrarTablero();

		ContarMinas(tablero);
	}

	private static int[][] ContarMinas(int[][] tablero) {
		
		int contador = 0;
		for (int i = 0; i < tablero.length; i++) {
			for (int j = 0; j < tablero[1].length; j++) {
				if (tablero[i][j] == 1) {
					contador++;
				}
				} 
			}
		System.out.println("Cantidad de minas :" + contador);
		return tablero;
		
	}

	public static int[][]  MostrarTablero() {
		System.out.println("TABLERO:");
		int[][] tablero = {
				{ 0, 0, 1 },
				{ 0, 0, 1 },
				{ 1, 0, 0 }
		};
		
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(tablero[i][j] + " ");
				}
			System.out.println();
			}
		
		return tablero;
	}

}
