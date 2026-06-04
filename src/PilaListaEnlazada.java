class PilaListaEnlazada {
    private Nodo tope;

    public PilaListaEnlazada() {
        this.tope = null;
    }

    // push
    public void apilar(int numero) {
        Nodo nuevoNodo = new Nodo(numero);
        nuevoNodo.siguiente = tope;
        tope = nuevoNodo;
        System.out.println("Apilado: " + numero);
    }

    // pop
    public int desapilar() {
        if (tope == null) {
            System.out.println("La pila está vacía");
            return -1;
        }
        int numero = tope.valor;
        tope = tope.siguiente;
        return numero;
    }

    // peek
    public int verTope() {
        if (tope == null) {
            System.out.println("La pila está vacía");
            return -1;
        }
        return tope.valor;
    }
}

class Nodo {
    int valor;
    Nodo siguiente;

    Nodo(int valor) {
        this.valor = valor;
        this.siguiente = null;
    }
}