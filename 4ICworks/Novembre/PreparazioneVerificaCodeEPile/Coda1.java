public class Coda1<T> {
    private Lista1<T> coda;
    public Coda1(){
        this.coda = new Lista1<>();
    }
    // enqueue dequieue isempty

    public boolean isEmpty(){
        return this.coda.length() == 0;
    }

    public void enqueue(T e){
        if(e == null){
            throw new IllegalArgumentException("non puoi mettere questo elemento qui");
        }
        this.coda.add(e);
    }

    public T dequeue(){
        if(this.isEmpty()){
            return null;
        }
        T element = this.coda.get(0);
        this.coda.remove(0);
        return element;
    }
    public static void main(String[] args) {
        
    }
}