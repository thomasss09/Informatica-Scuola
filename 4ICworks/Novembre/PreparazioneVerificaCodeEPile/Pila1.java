public class Pila1<T> {
    private Lista1<T> pila;
    public Pila1(){
        this.pila = new Lista1<>();
    }
    // peek pop push

    public void push(T e){
        if ( e == null){
            throw new IllegalArgumentException("you can't put the element in here sorry ");
        }
        this.pila.insert(e, 0);
    }
    public T peek(){
        if(this.pila.length() != 0){
          return this.pila.get(0);
        }
        return null;
    }

    public T pop(){
        if(this.peek() != null){
            T element = this.pila.get(0);
            this.pila.remove(0);
            return element;
        }
        return null;
    }
}