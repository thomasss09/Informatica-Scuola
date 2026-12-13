import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Tabellone {
    
    private ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    private String avviso ;
    
    public Tabellone(String avviso ) {
    this.avviso = avviso;

    }

    public String leggi(String chi) {
    lock.readLock().lock();
    try {
        Thread.sleep(200);
        return avviso;
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        return null;
    } finally {
        lock.readLock().unlock();
    }
}
 
    public void scrivi(String nuovo){ // write lock 
        lock.writeLock().lock();

        try {
            Thread.sleep(300);
            avviso = nuovo;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }finally{
            lock.writeLock().unlock();

        }
    }
}
