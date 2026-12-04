
public class PilaAutonoma<T> {

    private class Nodo {
        T dato;
        Nodo next;

        public Nodo(T dato) {
            this.dato = dato;
            this.next = null;
        }

        public Nodo(T dato , Nodo next){
            this.dato = dato;
            this.next = next;
        }

        public T getDato() {
            return dato;
        }

        public void setDato(T dato) {
            this.dato = dato;
        }

        public Nodo getNext() {
            return next;
        }

        public void setNext(Nodo next) {
            this.next = next;
        }
        
    }

    Nodo head;

    // Inserisce un elemento in cima
    public void push(T dato ) throws IllegalAccessException {
        if(dato == null){
            throw new IllegalAccessException("CIAO");
        }
        Nodo nuovo = new Nodo(dato);
        nuovo.next = this.head;
        this.head = nuovo;
    }

    // Rimuove l'elemento in cima
    public T pop() {
        Nodo top = this.head;
        if (top == null) {
            return null;
        }

        T dato = top.dato;
        top = top.next;

        return dato;
    }

    // Controlla se la pila è vuota
    public boolean isEmpty() {
        return this.head == null;
    }

    public static void main(String[] args) {

    }
}
