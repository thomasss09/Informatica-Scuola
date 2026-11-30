public class Stack<T> { // coda ==> enqueue - dequeue - is empty
    private LinkedList<T> stack;

    public Stack() {
        this.stack = new LinkedList<>();
    }

    public void enqueue(T e) {
        if (e == 0) {
            throw new IllegalArgumentException("non puoi mettere questo elemento qua ");
        }
        this.stack.add(e);
    }

    public boolean isEmpty() {
        return this.stack.length() == 0;
    }

    public T dequeue() {
        if (isEmpty()) {
            return null;
        }
        T element = this.stack.get(0);
        this.stack.remove(0);
        return element;
    }
}
