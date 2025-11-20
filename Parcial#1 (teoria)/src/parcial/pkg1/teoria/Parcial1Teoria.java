/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parcial.pkg1.teoria;

import java.util.Scanner;

/**
 *
 * @author Gabriel
 */
public class Parcial1Teoria {

    static Scanner leer = new Scanner(System.in);
    static MonticuloMinimo monticulo = new MonticuloMinimo();

    public static void main(String[] args) {
        int opcion = 0;
        do {
            System.out.println("Ingrese una opcion valida");
            System.out.println("1. Ingresar estudiante al monticulo");
            System.out.println("2. Mostrar informacion");
            System.out.println("3. Salir");
            opcion = leer.nextInt();
            leer.nextLine();
            switch (opcion) {
                case 1 ->
                    ingresarEstudianteAMonticulo();
                case 2 ->
                    monticulo.mostrarPOSTOrden();
                case 3 ->
                    System.out.println("Saliendo...");
                default ->
                    System.out.println("Opcion invalida");
            }
        } while (opcion != 3);
    }

    public static void ingresarEstudianteAMonticulo() {
        System.out.print("Ingrese nombre: ");
        String nombre = leer.nextLine();
        System.out.print("Ingrese promedio del estudiante: ");
        int promedio = leer.nextInt();
        leer.nextLine();
        monticulo.insertar(new Estudiante(nombre, promedio));
        System.out.println("Agregado correctamente");
    }
}
