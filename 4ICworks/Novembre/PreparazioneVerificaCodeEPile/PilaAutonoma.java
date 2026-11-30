
public class PilaAutonoma {

    private class Nodo {
        String dato;
        Nodo next;

        public Nodo(String dato) {
            this.dato = dato;
            this.next = null;
        }
    }

    Nodo top;

    // Inserisce un elemento in cima
    public void push(String dato) {
        Nodo nuovo = new Nodo(dato);

        nuovo.next = top;
        top = nuovo;
    }

    // Rimuove l'elemento in cima
    public String pop() {
        if (top == null) {
            return null;
        }

        String dato = top.dato;
        top = top.next;

        return dato;
    }

    // Controlla se la pila è vuota
    public boolean isEmpty() {
        return top == null;
    }

    public static void main(String[] args) {

    }
}
