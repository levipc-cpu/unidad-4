package Unidad4;
import java.util.Scanner;
public class Ejercicio18 {

static Scanner entrada = new Scanner (System.in);
    
    public static void main(String[] args) {
        
        System.out.println("Ingrese la cantidad de temperaturas: ");
        int cantTemp = entrada.nextInt();
        
        double[] arrayTempIngr = cargarTemperaturas( cantTemp  );
        double[ ] arrayCalurosas = filtrarCalurosas(arrayTempIngr); 
        
        mostrarDatos (arrayCalurosas) ;
    }

    private static void mostrarDatos(double[] calurosas) {

        for (double c : calurosas) {
            System.out.println("Temp: "+c);
        }
        
    }

    private static  double[]  filtrarCalurosas(double[] tempIngresadas  ) {
        
        int cantCalurosas = 0;
        for (int i = 0; i < tempIngresadas.length; i++) {
            if (tempIngresadas[i] >30) {
                cantCalurosas++;
            }
        }
        double [] calurosas = new double[cantCalurosas];
        
        int j = 0;
        for (int i = 0; i < tempIngresadas.length; i++) {
            
            // 4 | 33 | 40
            
            //  33 | 40
            if ( tempIngresadas[i] >30) {
                calurosas[ j ] = tempIngresadas[i];
                j++;
            } 
            
        }
        
        return calurosas;
        
    }

    private static double[] cargarTemperaturas(int cantidad) {
        
        double[] tempIngresadas = new double [cantidad];
        
        for (int i = 0; i < tempIngresadas.length; i++) {
            System.out.println("Ingrese una temperatura: ");
            tempIngresadas[i] = entrada.nextDouble();
        }
        
        return tempIngresadas;
    


}
}

