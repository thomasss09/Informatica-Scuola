public class Bancone {
    private String[] arr = new String[4];
    private int testa = 0;
    private int coda = 0;
    private int contatore = 0;

    public Bancone(String[] arr) {
        this.arr = arr;
    }
 
    public synchronized void Metti(String pizza) throws InterruptedException {

        while (contatore == 4) {

            wait();

        }
        arr[coda] = pizza;
        coda = (coda + 1) % 4;
        contatore++;
        notifyAll();
    }

    public synchronized String Prendi() throws InterruptedException {

        while (contatore == 0) {
            wait();
        }
        String pizza = arr[testa];
        arr[testa] = null;
        testa = (testa + 1) % 4;
        contatore--;
        notifyAll();
        return pizza;

    }
}