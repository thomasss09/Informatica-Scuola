
public class Listamia<T> {
    private class Nodo {
        final T dato;
        Nodo next;

        public Nodo(T dato) {
            this.dato = dato;
            this.next = null;
        }

        public Nodo(T dato, Nodo next) {
            this.dato = dato;
            this.next = next;
        }

        public T getDato() {
            return dato;
        }

        public Nodo getNext() {
            return next;
        }

        public void setNext(Nodo next) {
            this.next = next;
        }
    }

    protected Nodo head;

    public Listamia() {
        this.head = null;
    }

    public int length() {
        Nodo scan = this.head;
        int i = 0;
        while (scan != null) {
            i++;
            scan = scan.getNext();
        }
        return i;
    }

    public void insert(T element, int pos) {
        Nodo scan = this.head;
        int l = this.length();
        if (pos < 0 || pos > l) {
            throw new IndexOutOfBoundsException("posizione fuori dai limiti della lista");
        } else if (pos == 0) {
            this.head = new Nodo(element, this.head);
        } else {
            for (int i = 0; i < pos - 1; i++) {
                scan = scan.getNext();
            }
            Nodo nuovo = new Nodo(element, scan.getNext());
            scan.setNext(nuovo);
        }
    }

    public void add(T element) {
        this.insert(element, this.length());
    }

    public void remove(int pos) {
        if (pos < 0 || pos >= this.length()) {
            throw new IndexOutOfBoundsException("sei fuori dai limiti");
        } else if (pos == 0) {
            this.head = this.head.getNext();
        }
        Nodo scan = this.head;
        for (int i = 0; i < pos - 1; i++) {
            scan = scan.getNext();
        }
        scan.setNext(scan.getNext().getNext());
    }

    public void print() {
        Nodo scan = this.head;
        for (int i = 0; i < this.length(); i++) {
            System.out.println(scan.getDato());
            scan = scan.getNext();
        }
    }
}