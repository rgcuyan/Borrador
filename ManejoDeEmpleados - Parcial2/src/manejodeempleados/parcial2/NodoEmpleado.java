package manejodeempleados.parcial2;

/**
 *
 * @author Gabriel
 */
public class NodoEmpleado {
    Empleado empleado;
    String[] reconocimientos = new String[10];
    int contadorRec = 0;
    NodoEmpleado izq, der;
    
    public NodoEmpleado(Empleado emp) {
        empleado = emp;
        izq = null;
        der = null;
    }
    
    public void ingresarNuevoReconocimiento(String reconocimiento){
        reconocimientos[contadorRec] = reconocimiento;
        contadorRec++;
    }
    
    public void mostrarInfo(){
        System.out.print("Nombre: " + empleado.nombre);
        System.out.print("Codigo: " + empleado.codigoEmp);
        System.out.print("Correo: " + empleado.correoElectronico);
        System.out.println("Reconocimientos:");
        for(int i = 0; i < contadorRec; i++){
            System.out.println((i+1) + ". " + reconocimientos[i]);
        }
    }
}
