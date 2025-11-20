package tarea.pkg3.pilas;

/**
 *
 * @author Gabriel
 */
public class Tarea3Pilas {

    public static void main(String[] args) {
        Persona personaUno = new Persona("Gabriel", 20);
        Persona personaDos = new Persona("Tony", 19);
        Animal animalUno = new Animal("Perro", "Macho");
        Animal animalDos = new Animal("Gato", "Hembra");

        // Definiendo pila genérica correctamente
        PilaGenerica<Object> pila = new PilaGenerica<>(4);

        // Agregando elementos
        pila.set(personaUno);
        pila.set(personaDos);
        pila.set(animalUno);
        pila.set(animalDos);

        // Extrayendo elementos de la pila
        System.out.println("\nSacando elementos de la pila:");
        pila.get();
        pila.get();
        pila.get();
        pila.get();

        // Intentar extraer de una pila vacía
        System.out.println("\nIntentando extraer de una pila vacía:");
        pila.get();
    }
}

// Clase Persona
class Persona {

    String nombre;
    int edad;

    Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void imprimir() {
        System.out.println("----- Este es un objeto de tipo Persona -----");
        System.out.println("Nombre: " + nombre + "\nEdad: " + edad);
    }

    @Override
    public String toString() {
        return "Persona{Nombre='" + nombre + "', Edad=" + edad + "}";
    }
}

// Clase Animal
class Animal {

    String animal;
    String genero;

    Animal(String animal, String genero) {
        this.animal = animal;
        this.genero = genero;
    }

    public void imprimir() {
        System.out.println("----- Este es un objeto de tipo Animal -----");
        System.out.println("Animal: " + animal + "\nGenero: " + genero);
    }

    @Override
    public String toString() {
        return "Animal{Tipo='" + animal + "', Genero='" + genero + "'}";
    }
}

// Clase PilaGenérica corregida
class PilaGenerica<M> {

    private M arreglo[];
    private int indice = 0;

    @SuppressWarnings("unchecked")
    PilaGenerica(int n) {
        this.arreglo = (M[]) new Object[n];
    }

    public void set(M dato) {

        arreglo[indice] = dato;
        indice++;
    }

    public void get() {
        if (indice == 0) {
            System.out.println("La pila está vacía.");
            return;
        }

        // Reducimos el índice antes de acceder al arreglo
        indice--;
        M dato = arreglo[indice];
        arreglo[indice] = null;

        
        /*
        if (dato instanceof Persona) {
            ((Persona) dato).imprimir();
        } else if (dato instanceof Animal) {
            ((Animal) dato).imprimir();
        } else {
            System.out.println("Elemento sacado de la pila: " + dato);
        }*/
    }

    public int count() {
        return indice;
    }

    public void clear() {
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = null;
        }
        indice = 0;
    }
}
