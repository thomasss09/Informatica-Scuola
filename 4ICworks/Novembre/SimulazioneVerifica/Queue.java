public class Queue<T> { // pila ==> push - peek - pop
    private LinkedList<T> queue;

    public Queue() {
        this.queue = new LinkedList<>();
    }

    public T peek() {
        if (this.queue.length() != 0) {
            return this.queue.get(0);
        }
        return null;
    }

    public void push(T e) {
        if (e == null) {
            throw new IllegalArgumentException("non puoi inserire questo elemento");
        }
        this.queue.insert(e, 0);
    }

    public T pop() {

        if (this.peek() != null) {
            T element = this.queue.get(0);
            this.queue.remove(0);
            return element;
        }
        return null;
    }

    public static void main(String[] args) {

    }

}
