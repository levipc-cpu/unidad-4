package Unidad4;

import java.util.Scanner;

public class Ejercicio16 {
	static Scanner entrada = new Scanner (System.in);
	public static void main(String[] args) {
	

	String [] Jugadores = MostrarJugadores();
		Mostrarlista(Jugadores);
		}

	private static String[] MostrarJugadores() {
		String[] nombres = {
	            "Lionel Messi", "Pelé", "Cristiano Ronaldo", "Diego Maradona", 
	            "Johan Cruyff", "Ronaldo Nazário", "Zinedine Zidane", "Franz Beckenbauer"
	        };
	
		
		return nombres;
	}

	private static void Mostrarlista(String[] Lista) {
System.out.println("Lista de jugadores: ");		
	for (int i = 0; i < Lista.length; i++) {
		System.out.println("Nombre: "+(i+1)+"."+ Lista[i]);
		
	}
	}
	}
	
	