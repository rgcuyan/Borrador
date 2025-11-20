package manejodeempleados.parcial2;

import java.util.Scanner;

/**
 *
 * @author Gabriel
 */
public class ManejoDeEmpleadosParcial2 {
    static Scanner leer = new Scanner(System.in);
    static ArbolBinario arbolBinario = new ArbolBinario();

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        boolean repetir = true;
        do {
            System.out.println("1. Ingreso de EMPLEADOS");
            System.out.println("2. Ingreso de RECONOCIMIENTOS");
            System.out.println("3. Mostrar informacion almacenada");
            System.out.println("0. Salir");
            int opcion = leer.nextInt();
            leer.nextLine();
            switch (opcion) {
                case 1: {
                    ingresarEmpleado();
                    repetir = true;
                    break;
                }
                case 2: {
                    ingresarReconocimiento();
                    repetir = true;
                    break;
                }
                case 3: {
                    mostrarInformacionAlmacenada();
                    repetir = true;
                    break;
                }
                case 0:
                {
                    repetir = false;
                    break;
                }
                default: {
                    System.out.println("Opcion invalida");
                }
            }
        } while(repetir);
    }
    
    public static void ingresarEmpleado(){
        System.out.println();
        System.out.print("Ingrese el CODIGO del EMPLEADO");
        int codigoEmp = leer.nextInt();
        leer.nextLine();
        arbolBinario.setNuevoNodo(codigoEmp);
    }
    
    public static void ingresarReconocimiento(){
        boolean repetir = true;
        do {
            System.out.println();
            System.out.print("Ingrese el CODIGO del EMPLEADO:");
            int codigoEmp = leer.nextInt();
            arbolBinario.ingresarReconocimiento(codigoEmp);
        } while (repetir);
    }
    
    public static void mostrarInformacionAlmacenada(){
        arbolBinario.mostrarInformacion();
    }
}
