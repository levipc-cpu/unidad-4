package Unidad4;

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio20 {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        ArrayList<String> lista = cargarLista();

        System.out.println("\nLista de canciones:");
        mostrarLista(lista);
    }


    private static ArrayList<String> cargarLista() {

        ArrayList<String> canciones = new ArrayList<>();

        String cancion = "";

        while (!cancion.equalsIgnoreCase("fin")) {

            System.out.println("Ingrese una canción:");
            cancion = scanner.nextLine();

            canciones.add(cancion);
        }

       
        canciones.remove(canciones.size() - 1);

        return canciones;
    }


    private static void mostrarLista(ArrayList<String> lista) {

        for (int i = 0; i < lista.size(); i++) {

            System.out.println((i + 1) + ": " + lista.get(i));
        }
    }
}