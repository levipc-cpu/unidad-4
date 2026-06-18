package Unidad4;

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio22 {
	static Scanner entrada = new Scanner(System.in);
	static ArrayList<String> perfumes = new ArrayList<>();
	static ArrayList<Integer> stock = new ArrayList<>();

	public static void main(String[] args) {
      
        menu(perfumes, stock);
    }

 
    public static void agregarPerfume(ArrayList<String> perfumes, ArrayList<Integer> stock) {
        
        
        System.out.print("\nIngrese el nombre del perfume: ");
        String nombre = entrada.nextLine();
        
        System.out.print("Ingrese el stock inicial: ");
        int stockInicial = entrada.nextInt();

        perfumes.add(nombre);
        stock.add(stockInicial);
        System.out.println("¡Perfume agregado con éxito!");
    }


    public static void mostrarInventario(ArrayList<String> perfumes, ArrayList<Integer> stock) {
        System.out.println("\n--- INVENTARIO ACTUAL ---");
        if (perfumes.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }
        
        for (int i = 0; i < perfumes.size(); i++) {
            System.out.println("Perfume: " + perfumes.get(i) + " | Stock: " + stock.get(i));
        }
    }

 
    public static void modificarStock(ArrayList<String> perfumes, ArrayList<Integer> stock) {
    
        
        System.out.print("\nIngrese el nombre del perfume a modificar: ");
        String nombre = entrada.nextLine();

        int indice = perfumes.indexOf(nombre);

        if (indice != -1) {
            System.out.print("Perfume encontrado. Ingrese el nuevo stock: ");
            int nuevoStock = entrada.nextInt();
            
           
            stock.set(indice, nuevoStock);
            System.out.println("Stock actualizado correctamente.");
        } else {
            System.out.println("El perfume '" + nombre + "' no existe en el inventario.");
        }
    }


    public static void eliminarPerfume(ArrayList<String> perfumes, ArrayList<Integer> stock) {
        
        
        System.out.print("\nIngrese el nombre del perfume a eliminar: ");
        String nombre = entrada.nextLine();

        int indice = perfumes.indexOf(nombre);

        if (indice != -1) {
          
            perfumes.remove(indice);
            stock.remove(indice);
            System.out.println("Perfume eliminado del sistema.");
        } else {
            System.out.println("El perfume '" + nombre + "' no existe en el inventario.");
        }
    }

 
    public static void menu(ArrayList<String> perfumes, ArrayList<Integer> stock) {
    
        int opcion;

        do {
            System.out.println("\n==== GESTIÓN DE PERFUMERÍA ====");
            System.out.println("1. Agregar Perfume");
            System.out.println("2. Mostrar Inventario");
            System.out.println("3. Modificar Stock");
            System.out.println("4. Eliminar Perfume");
            System.out.println("5. Salir");
            System.out.print("Elija una opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    agregarPerfume(perfumes, stock);
                    break;
                case 2:
                    mostrarInventario(perfumes, stock);
                    break;
                case 3:
                    modificarStock(perfumes, stock);
                    break;
                case 4:
                    eliminarPerfume(perfumes, stock);
                    break;
                case 5:
                    System.out.println("Saliendo del sistema... ¡Muchas gracias!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 5);
    }
}