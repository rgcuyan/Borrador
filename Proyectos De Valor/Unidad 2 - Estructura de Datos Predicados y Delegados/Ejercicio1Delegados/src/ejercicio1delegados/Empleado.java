/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1delegados;

/**
 *
 * @author KZeaR
 */
public class Empleado implements Trabajador{
    Trabajador t;

    public Empleado(Trabajador t) {
        this.t = t;
    }
    
    @Override
    public void realizarTarea(){
        this.t.realizarTarea();
    }
}
