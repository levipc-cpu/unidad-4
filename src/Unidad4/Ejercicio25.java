package Unidad4;

import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class Ejercicio25 {

    static Scanner entrada = new Scanner(System.in);
    static HashMap<String, Integer> stock = new HashMap<>();

    public static void main(String[] args) {
        menu(stock);
    }

    public static void agregarProducto(HashMap<String, Integer> stock) {

        System.out.println("Nombre del producto que deseas agregar:");
        String producto = entrada.nextLine();

        if (stock.containsKey(producto)) {
            System.out.println("El producto ya existe.");
        } else {

            System.out.println("Ingrese la cantidad:");
            int cantidad = entrada.nextInt();
            entrada.nextLine();

            stock.put(producto, cantidad);

            System.out.println("Producto agregado correctamente.");
        }
    }

    public static void actualizarStock(HashMap<String, Integer> stock) {

        System.out.println("Ingrese el nombre del producto:");
        String producto = entrada.nextLine();

        if (stock.containsKey(producto)) {

            System.out.println("Ingrese la nueva cantidad:");
            int cantidad = entrada.nextInt();
            entrada.nextLine();

            stock.put(producto, cantidad);

            System.out.println("Stock actualizado correctamente.");

        } else {
            System.out.println("Producto no existe.");
        }
    }

    public static void consultarStock(HashMap<String, Integer> stock) {

        System.out.println("Ingrese el nombre del producto:");
        String producto = entrada.nextLine();

        if (stock.containsKey(producto)) {
            System.out.println("Stock de " + producto + ": " + stock.get(producto));
        } else {
            System.out.println("Producto no existe.");
        }
    }

    public static void mostrarInventario(HashMap<String, Integer> stock) {

        System.out.println("----- INVENTARIO -----");

        if (stock.isEmpty()) {
            System.out.println("No hay productos cargados.");
        } else {

            for (Map.Entry<String, Integer> producto : stock.entrySet()) {
                System.out.println(producto.getKey() + " -> " + producto.getValue());
            }
        }
    }

    public static void menu(HashMap<String, Integer> stock) {

        int opcion;

        do {

            System.out.println("\n----- MENÚ -----");
            System.out.println("1. Agregar producto");
            System.out.println("2. Actualizar stock");
            System.out.println("3. Consultar stock");
            System.out.println("4. Mostrar inventario");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {

            case 1:
                agregarProducto(stock);
                break;

            case 2:
                actualizarStock(stock);
                break;

            case 3:
                consultarStock(stock);
                break;

            case 4:
                mostrarInventario(stock);
                break;

            case 5:
                System.out.println("Saliendo del sistema...");
                break;

            default:
                System.out.println("Opción inválida.");
            }

        } while (opcion != 5);
    }
}