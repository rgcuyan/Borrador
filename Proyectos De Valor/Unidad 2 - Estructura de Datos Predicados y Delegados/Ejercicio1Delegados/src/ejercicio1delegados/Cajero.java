/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1delegados;

/**
 *
 * @author KZeaR
 */
public class Cajero implements Trabajador{
    @Override
    public void realizarTarea(){
        System.out.println("Tarea de Cajero...");
    }
}
