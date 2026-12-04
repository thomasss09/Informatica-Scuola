public class LinkedList<T> {
    private class Nodo {
        private final T dato;
        private Nodo next;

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

    public Nodo head;

    public LinkedList() {
        this.head = null;
    }

    public int length() {
        int i = 0;
        Nodo scan = this.head;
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
            throw new IllegalArgumentException("posizione fuori dalla lista");
        } else if (pos == 0) {
            this.head = new Nodo(element, this.head);
            return; 
        }
        for (int i = 0; i < pos - 1; i++) {
            scan = scan.getNext();
        }
        Nodo nuovo = new Nodo(element, scan.getNext());
        scan.setNext(nuovo);
    }

    public void add(T element) {
        insert(element, this.length());
    }

    public void remove(int pos) {
        Nodo scan = this.head;
        int l = this.length();
        if (pos < 0 || pos >= l) {
            throw new IllegalArgumentException("posizione fuori dalla lista");
        } else if (pos == 0) {
            this.head = this.head.getNext();
            return;
        }
        for (int i = 0; i < pos - 1; i++) {
            scan = scan.getNext();
        }
        scan.setNext(scan.getNext().getNext());
    }

    public T get(int pos) {
        Nodo scan = this.head;
        int l = this.length();
        if (pos < 0 || pos >= l) {
            throw new IllegalArgumentException("posizione fuori dalla lista");
        } else {
            for (int i = 0; i < pos; i++) {
                scan = scan.getNext();
            }
            return scan.getDato();
        }
    }

    public void print() {
        Nodo scan = this.head;
        for (int i = 0; i < this.length(); i++) {
            System.out.println(scan.getDato());
            scan = scan.getNext();
        }
    }
}