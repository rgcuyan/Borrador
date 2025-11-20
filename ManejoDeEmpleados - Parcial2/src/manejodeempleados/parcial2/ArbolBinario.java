package manejodeempleados.parcial2;
import java.util.Scanner;

/**
 *
 * @author Gabriel
 */
public class ArbolBinario {
    Scanner leer = new Scanner(System.in);
    NodoEmpleado raiz;
    

    public ArbolBinario() {
        raiz = null;
    }
    
    public void setNuevoNodo(int codigoEmp){
        raiz = ingresarNodoEmpleado(raiz, codigoEmp); 
        System.out.println("Empleado guardado exitosamente!");
    }
    
    private NodoEmpleado ingresarNodoEmpleado(NodoEmpleado nodo, int codigoEmp){
        if (nodo == null) {
            System.out.print("Ingrese el nombre del empleado: ");
            String nombre = leer.nextLine();
            System.out.print("Ingrese el correo electronico: ");
            String correo = leer.nextLine();
            return new NodoEmpleado(new Empleado(codigoEmp, nombre, correo));
        }
        if (nodo.empleado.codigoEmp < codigoEmp) { //izq
            nodo.izq = ingresarNodoEmpleado(nodo.izq, codigoEmp);
        }else if(nodo.empleado.codigoEmp > codigoEmp){ //der
            nodo.der = ingresarNodoEmpleado(nodo.der, codigoEmp);
        }
        return nodo;
    }
    
    public void ingresarReconocimiento(int codigoEmp){
        NodoEmpleado nodoEncntrado = buscarCodigo(raiz, codigoEmp);
        if(nodoEncntrado == null){
            System.out.println("No existe el empleado");
        } else{
            System.out.println("Ingrese el reconocimiento: ");
            String reco = leer.nextLine();
            nodoEncntrado.ingresarNuevoReconocimiento(reco);
            System.out.println("RECONOCIMIENTO guardado exitosamente!");
        }
    }
    
    public NodoEmpleado buscarCodigo(NodoEmpleado nodo, int codigoEmp){
        if(nodo == null){
            return null;
        }
        if (nodo.empleado.codigoEmp == codigoEmp) {
            return nodo;
        } else if(nodo.empleado.codigoEmp < codigoEmp){
            nodo.izq = buscarCodigo(nodo.izq, codigoEmp);
        } else if (nodo.empleado.codigoEmp > codigoEmp) {
            nodo.der = buscarCodigo(nodo.der, codigoEmp);
        }
        return nodo;
    }
    
    public void mostrarInformacion(){
        recorrer(raiz);
        System.out.println();
    }
    
    private void recorrer(NodoEmpleado nodo){
        if(nodo != null){
            nodo.mostrarInfo();
            recorrer(nodo.izq);
            recorrer(nodo.der);
        }
    }
}