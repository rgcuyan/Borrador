package evaluacioncorta;

import java.util.Scanner;

/**
 *
 * @author Gabriel
 */
public class EvaluacionCorta {

    private static void procesoNumeros(int a, int b, int arr[]) {
        //LLenado de la tabla
        System.out.println("Imprimiendo arreglo...");
        for (int i = 1; (i-1) < arr.length; i++) {
            arr[i-1] = i;
            System.out.println(arr[i-1]);
        }
        
        int i = 1;
        while(i <= a)
        {
            int j = 1;
            System.out.println("Tabla de multiplicar #" + i);
            do {                
                int res = i * j;
                System.out.println(i + " * " + j + " = " + res);
                j++;
            } while (j <= b);
            i++;
        }
        
        /*
        System.out.println("----------- For");
        for(int i = 1; i<=a; i++)
        {
            System.out.println("Tablas de multiplicar #" + i);
            for(int j = 1; j<=b; j++)
            {
                int resultado = i * j;
                System.out.println(i + "x");
            }
        }
        
        System.out.println("----------- While");
        
        
        System.out.println("----------- Do - While");
        */
        
    }

    public static void main(String[] args) {
        int numeroTablas = 0, numeroFilas = 0;
        Scanner leer = new Scanner(System.in);
        do {            
        System.out.print("Ingrese el numero de tablas a llegar: ");
        numeroTablas = leer.nextInt();

        System.out.print("Ingrese el numero de filas a llegar (Para todas las tablas): ");
        numeroFilas = leer.nextInt();
        } while (numeroTablas < 1 || numeroFilas < 1);
     
        int arr[] = new int[numeroTablas];

        procesoNumeros(numeroTablas, numeroFilas, arr);
    }

}
