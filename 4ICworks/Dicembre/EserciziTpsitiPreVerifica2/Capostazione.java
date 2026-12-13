import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Capostazione extends Thread {
    private ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    Tabellone tb;
    boolean i = false;

    public Capostazione(String nome , Tabellone tb) {
        super(nome);
        this.tb = tb;
 
    }

    @Override
    public void run() {
        
        try {
            Thread.sleep(250);
            tb.scrivi("TRENO NAZIONALE IN PARTENZA DA VENEZIA SANTA LUCIA PER LA SVIZZERA ALLE 8:45");
            System.out.println("CAMBIO AVVISI ESEGUITO !!!!");
            Thread.sleep(250);
            tb.scrivi("TRENO NAZIONALE IN PARTENZA DA MOLISE SANTA LUCIA PER LA SVIZZERA ALLE 19:45");
            System.out.println("CAMBIO AVVISI ESEGUITO !!!!");
            Thread.sleep(250);
            tb.scrivi("TRENO NAZIONALE IN PARTENZA DA CALABRIA SANTA LUCIA PER LA SVIZZERA ALLE 11:45");
            System.out.println("CAMBIO AVVISI ESEGUITO !!!!");
            //notifyAll();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }
}
