/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1delegados;

/**
 *
 * @author KZeaR
 */
public class Ejercicio1Delegados {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Administrador a = new Administrador();
        Empleado e = new Empleado(a);
        e.realizarTarea();
        
        Cajero c = new Cajero();
        Empleado e1 = new Empleado(c);
        e1.realizarTarea();

    }
    
}
