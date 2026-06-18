package Unidad4;
import java.util.Scanner;

public class Ejercicio17 {
    static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        int[] notas = IngresarDatos();
        double promedio = CalcularPromedio(notas);
        int mayor = BuscarMayor(notas);
        int menor = BuscarMenor(notas);
        
        MostrarResultados(promedio, mayor, menor);
        
    }

    public static int[] IngresarDatos() {
        int[] notas = new int[5];
        for (int i = 0; i < notas.length; i++) {
            do {
                System.out.println("Ingresar la nota " + (i + 1) + ":");
                notas[i] = entrada.nextInt();
                if (notas[i] <= 0) {
                    System.err.println("Error: la nota debe ser mayor a 0");
                }
            } while (notas[i] <= 0);
        }
        return notas;
    }


    public static double CalcularPromedio(int[] notas) {
        int suma = 0;
        for (int nota : notas) suma += nota;
        return (double) suma / notas.length;
    }

    
    public static int BuscarMayor(int[] notas) {
        int mayor = notas[0];
        for (int nota : notas) {
            if (nota > mayor) mayor = nota;
        }
        return mayor;
    }

   
    public static int BuscarMenor(int[] notas) {
        int menor = notas[0];
        for (int nota : notas) {
            if (nota < menor) menor = nota;
        }
        return menor;
    }

    public static void MostrarResultados(double promedio, int mayor, int menor) {
        System.out.println("\n--- Resultados ---");
        System.out.println("Promedio: " + promedio);
        System.out.println("Nota mayor: " + mayor);
        System.out.println("Nota menor: " + menor);
    }
}
