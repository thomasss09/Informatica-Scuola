public class Pila1<T> {
    private Lista1<T> pila;

    public Pila1() {
        this.pila = new Lista1<>();
    }

    public T peek() {
        if (this.pila.length() == 0) {
            return null;
        }
        return this.pila.get(0);
    }

    public void push(T e) {
        if (e == null) {
            throw new IllegalArgumentException("non è possinile inserire nella lista");
        }
        this.pila.insert(e, 0);
    }

    public T pop() {
        T aux = this.peek();
        if (aux != null) {
            this.pila.remove(0);
        }
        return aux;
    }
}
