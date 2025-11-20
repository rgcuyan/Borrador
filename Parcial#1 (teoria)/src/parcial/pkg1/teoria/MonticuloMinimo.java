/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parcial.pkg1.teoria;

/**
 *
 * @author Gabriel
 */
public class MonticuloMinimo {

    private NodoMonticulo raiz;

    public MonticuloMinimo() {
    }

    
     public void insertar(Estudiante valor) {
        System.out.println("Ingresando " + valor);
        NodoMonticulo nuevo = new NodoMonticulo(valor);
        if (raiz == null) {
            raiz = nuevo;
            return;
        }
        NodoMonticulo padre = buscarPadre(raiz,valor);
        if (padre != null) {
            if (padre.getIzquierda() == null) {
                padre.setIzquierda(nuevo);
            } else {
                padre.setDerecha(nuevo);
            }
            nuevo.setPadre(padre);
            burbujaArriba(nuevo);
        }
    }

    private NodoMonticulo buscarPadre(NodoMonticulo actual, Estudiante valor) {
        if (actual == null) return null;
        if (actual.getIzquierda() == null || actual.getDerecha() == null) {
            return actual;
        }
        if(valor.getPromedio() > actual.getEst().getPromedio()){
            return buscarPadre(actual.getDerecha(), valor);
        }
        else{
            return buscarPadre(actual.getIzquierda(), valor);            
        }
    }

    private void burbujaArriba(NodoMonticulo nodo) {
        while (nodo.getPadre() != null && nodo.getEst().getPromedio() < nodo.getPadre().getEst().getPromedio()) {
            Estudiante temp = nodo.getEst();
            nodo.setEst(nodo.getPadre().getEst());
            nodo.getPadre().setEst(temp);
            nodo = nodo.getPadre();
        }
    }
    
    public void mostrarPOSTOrden() {
        System.out.println("Montículo (PostOrden): ");
        mostrarPostOrden(raiz,0);
        System.out.println();
    }
    
    private void mostrarPostOrden(NodoMonticulo nodo, int nivel) {
        if (nodo != null) {
            mostrarPostOrden(nodo.getIzquierda(), nivel + 1);
            mostrarPostOrden(nodo.getDerecha(), nivel + 1);
            System.out.println("Nivel (" + nivel + "):" + " Estudainte: " + nodo.getEst().getNombre() + " Promedio: " + nodo.getEst().getPromedio() + " ");
        }
    }
}
