/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parcial.pkg1.teoria;

/**
 *
 * @author Gabriel
 */
public class NodoMonticulo {
    private Estudiante est;
    private NodoMonticulo izquierda, derecha, padre;

    NodoMonticulo(Estudiante est) 
    {
        this.est = est;
        this.izquierda = null;
        this.derecha = null;
        this.padre = null;
    }

    public Estudiante getEst() {
        return est;
    }

    public void setEst(Estudiante est) {
        this.est = est;
    }

    public NodoMonticulo getIzquierda() {
        return izquierda;
    }

    public void setIzquierda(NodoMonticulo izquierda) {
        this.izquierda = izquierda;
    }

    public NodoMonticulo getDerecha() {
        return derecha;
    }

    public void setDerecha(NodoMonticulo derecha) {
        this.derecha = derecha;
    }

    public NodoMonticulo getPadre() {
        return padre;
    }

    public void setPadre(NodoMonticulo padre) {
        this.padre = padre;
    }
}
