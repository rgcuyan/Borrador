/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1predicados;
import java.util.ArrayList;
import java.util.function.Predicate;

/**
 *
 * @author KZeaR
 */
public class Ejercicio1Predicados {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        /*
        Predicate<String> nombre = s -> {
            return s.equals("Kenneth");
        };
        System.out.println("nombre: " + nombre.test("Kenneth"));
        System.out.println("nombre: " + nombre.test("Eduardo"));
        
        Empleado e = new Empleado("Kenneth",30);
        Empleado e1 = new Empleado("Eduardo",40);
        Empleado e2 = new Empleado("Kenneth",50);
        
        Predicate<Empleado> buscaEmpleado = emp -> {
            return emp.getNombre().equals("Kenneth");
        };
        System.out.println("buscaEmpleado: " + buscaEmpleado.test(e));
        System.out.println("buscaEmpleado: " + buscaEmpleado.test(e1));
        System.out.println("buscaEmpleado: " + buscaEmpleado.test(e2));

        */
        Empleado e = new Empleado("Kenneth",30);
        Empleado e1 = new Empleado("Eduardo",40);
        Empleado e2 = new Empleado("Kenneth",15);
        
        Predicate<Empleado> buscaEmpleado = emp -> {
            return emp.getNombre().equals("Kenneth");
        };
        Predicate<Empleado> edadEmpleado = emp -> {
            return emp.getEdad() > 18;
        };
        System.out.println("edadEmpleado: " + edadEmpleado.test(e));
        System.out.println("edadEmpleado: " + edadEmpleado.test(e1));
        System.out.println("edadEmpleado: " + edadEmpleado.test(e2));

        System.out.println("busca y edad Empleado: " + buscaEmpleado.and(edadEmpleado).test(e));
        System.out.println("busca y edad Empleado: " + buscaEmpleado.and(edadEmpleado).test(e1));
      
        ArrayList<Empleado> lEmpleado = new ArrayList();
        lEmpleado.add(e);
        lEmpleado.add(e1);
        
        lEmpleado.stream().filter(edadEmpleado).forEach(empleado -> System.out.println("filtro Edad: " + empleado.getEdad()));
        lEmpleado.stream().filter(buscaEmpleado).forEach(a -> System.out.println("filtro Nombre: " + a.getNombre()));

    }
    

}



