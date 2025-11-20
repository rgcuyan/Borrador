package examencorto.arbol;
import java.util.Scanner;

/**
 *
 * @author Gabriel
 */
public class ExamenCortoArbol {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        Arbol arbolBinario = new Arbol();
        int[] arreglo = new int[10];
        
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print("Ingrese numero (" + (i + 1) + "): ");
            arreglo[i] = leer.nextInt();
        }

        // Insertar valores en el árbol binario
        for (int i = 0; i < arreglo.length; i++) {
            arbolBinario.insertarNuevoNodo(arreglo[i]);
        }

        System.out.print("\nPreorden: ");
        arbolBinario.preorden();

        System.out.print("\nInorden: ");
        arbolBinario.inorden();

        System.out.print("\nPostorden: ");
        arbolBinario.postorden();
    }
}

class Nodo {
    int valor;
    Nodo izquierda, derecha;

    Nodo(int numero) {
        this.valor = numero;
        this.izquierda = null;
        this.derecha = null;
    }
}

class Arbol {
    Nodo raiz;

    Arbol() {
        this.raiz = null;
    }

    // Método para insertar un nuevo nodo en el árbol
    public void insertarNuevoNodo(int valor) {
        raiz = insertarRecursivo(raiz, valor);
    }

    private Nodo insertarRecursivo(Nodo nodo, int valor) {
        if (nodo == null) {
            return new Nodo(valor);
        }

        if (valor < nodo.valor) {
            nodo.izquierda = insertarRecursivo(nodo.izquierda, valor);
        } else if (valor > nodo.valor) {
            nodo.derecha = insertarRecursivo(nodo.derecha, valor);
        }

        return nodo;
    }


    //Preorden
    public void preorden() {
        preordenRec(raiz);
        System.out.println();
    }

    private void preordenRec(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.valor + " ");
            preordenRec(nodo.izquierda);
            preordenRec(nodo.derecha);
        }
    }

    //Inorden
    public void inorden() {
        inordenRec(raiz);
        System.out.println();
    }

    private void inordenRec(Nodo nodo) {
        if (nodo != null) {
            inordenRec(nodo.izquierda);
            System.out.print(nodo.valor + " ");
            inordenRec(nodo.derecha);
        }
    }

    //Postorden
    public void postorden() {
        postordenRec(raiz);
        System.out.println();
    }

    private void postordenRec(Nodo nodo) {
        if (nodo != null) {
            postordenRec(nodo.izquierda);
            postordenRec(nodo.derecha);
            System.out.print(nodo.valor + " ");
        }
    }
}
