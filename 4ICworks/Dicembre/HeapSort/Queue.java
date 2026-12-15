 public class Queue<T> {
    private List<T> queue;
        public Queue(){
            this.queue = new List<>();
        }
        public void enqueue(T element){

            this.queue.add(element);
        }
        public boolean isEmpty(){
            if(this.queue.length() == 0){
                return true;
            }
            return false;
        }
        public T dequeue(){
            if(this.isEmpty()){
                return null;
            }
            T aux = this.queue.get(0);
            this.queue.remove(0);
            return aux; 
        }
    }

