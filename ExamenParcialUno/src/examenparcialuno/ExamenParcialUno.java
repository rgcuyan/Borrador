package examenparcialuno;

import java.util.Scanner;

public class ExamenParcialUno {

    public static void main(String[] args) {
        Estudiante[] arregloEstudiantes = new Estudiante[10];
        Scanner leer = new Scanner(System.in);

        for (int i = 0; i < 1; i++) {
            System.out.println("Informacion del estudiante con indice: " + i);
            System.out.print("Ingrese nombre del estudiante: ");
            String nombre = leer.nextLine();
            System.out.print("Ingrese correo electronico del estudiante: ");
            String correo = leer.nextLine();
            System.out.print("Ingrese carnet del estudiante: ");
            int carnet = leer.nextInt();
            leer.nextLine();

            arregloEstudiantes[i] = new Estudiante(nombre, correo, carnet);
        }

        int opcion = 1;
        do {
            System.out.println("AÑADIENDO NOTA!");
            System.out.println("Ingrese el indice del estudiante: ");
            int indice = leer.nextInt();
            leer.nextLine();
            if (indice <= 0 && indice >= 0) {
                System.out.println("Ingrese la nota del estudiante: ");
                int nota = leer.nextInt();
                leer.nextLine();

                arregloEstudiantes[indice].setNota(nota);
            } else {
                System.out.println("Indice Invalido!");
            }
            System.out.println("Desea ingresar nota a estudiante?\n1.Si\n0.No");
            opcion = leer.nextInt();
            leer.nextLine();
        } while (opcion == 1);

        for (int i = 0; i < arregloEstudiantes.length; i++) {
            arregloEstudiantes[i].mostrarInformacion();
        }
    }

}

class Estudiante {

    int carnet;
    String nombre, correo;
    ArbolNotas notasEstudiante = new ArbolNotas();

    Estudiante(String nombre, String correo, int carnet) {
        this.nombre = nombre;
        this.correo = correo;
        this.carnet = carnet;
    }

    public void setNota(int nota) {
        notasEstudiante.insertarNuevaNota(nota);
    }

    public void mostrarInformacion() {
        System.out.println("nombre: " + nombre + "\ncarnet: " + carnet + "\ncorreo: " + correo);
        System.out.println("Notas del estudiante: ");
        notasEstudiante.inOrden();
    }
}

class Nota {

    int nota;
    Nota izquierda, derecha;

    Nota(int numero) {
        nota = numero;
        izquierda = null;
        derecha = null;
    }
}

class ArbolNotas {

    Nota raiz;

    public ArbolNotas() {
        raiz = null;
    }

    public void insertarNuevaNota(int numero) {
        raiz = insertarRecursivo(raiz, numero);
    }

    public Nota insertarRecursivo(Nota nota, int numero) {
        if (nota == null) {
            return new Nota(numero);    
        }
        if (numero < nota.nota) {
            nota.izquierda = insertarRecursivo(nota.izquierda, numero);
        }
        if (numero > nota.nota) {
            nota.derecha = insertarRecursivo(nota.derecha, numero);
        }
        return nota;
    }

    public void recursivoInOrden(Nota nota) {
        if (nota != null) {
            recursivoInOrden(nota.izquierda);
            System.out.print(nota.nota + " ");
            recursivoInOrden(nota.derecha);
        }
    }

    public void inOrden() {
        recursivoInOrden(raiz);
        System.out.println();
    }
}
