
public class CodaAutonoma {
    
    private class Nodo {
        String dato;
        Nodo next;

        public Nodo(String dato) {
            this.dato = dato;
            this.next = null;
        }
    }

    Nodo head;
    Nodo tail;

    // Inserisce un elemento in fondo
    public void enqueue(String dato) {
        Nodo nuovo = new Nodo(dato);
        if (head == null) {
            head = nuovo;
            tail = nuovo;
        } else {
            tail.next = nuovo;
            tail = nuovo;
        }
    }

    // Rimuove il primo elemento
    public String dequeue() {
        if (head == null) {
            return null;
        }

        String dato = head.dato;
        head = head.next;

        if (head == null) {
            tail = null;
        }

        return dato;
    }

    // Controlla se la coda è vuota
    public boolean isEmpty() {
        return head == null;
    }
    
    public static void main(String[] args) {

        Coda c = new Coda();

        c.enqueue("Marco");
        c.enqueue("Luca");
        c.enqueue("Anna");

        System.out.println(c.dequeue());
        System.out.println(c.dequeue());
        System.out.println(c.dequeue());
    }

}


