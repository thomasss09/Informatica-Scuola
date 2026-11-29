

public class Coda1<T> {
    private Lista1<T> coda;

    public Coda1() {
        this.coda = new Lista1<>();
    }

    public boolean isEmpty() {
        if (this.coda.length() != 0) {
            return false;
        }
        return true;
    }

    public void enqueue(T e) {
        if (e == null) {
            throw new IllegalArgumentException(" questo elelemento non viene accettato nella coda");
        }
        this.coda.add(e);
    }

    public T dequeue() {
        if (isEmpty()) {
            return null;
        }
        T element = this.coda.get(0);
        this.coda.remove(0);
        return element;
    }

    public static void main(String[] args) throws Exception {
        System.out.println("ciao");
    }/* 
    public static void main() {

    } */
}