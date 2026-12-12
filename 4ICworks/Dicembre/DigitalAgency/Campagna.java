import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Campagna {
    private int id;
    private String nome;
    private long budgetCentesimi;
    private long visualizzazioni;
    private long click;
    private long conversioni;
    private StatoCampagna stato;
    private ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    public Campagna(int id, String nome, long budgetCentesimi, long visualizzazioni, long click, long conversioni,
            StatoCampagna stato) {
        this.id = id;
        this.nome = nome;
        this.budgetCentesimi = budgetCentesimi;
        this.visualizzazioni = visualizzazioni;
        this.click = click;
        this.conversioni = conversioni;
        this.stato = stato;
    }

    public CopiaCampagna leggiStato() { // read lock

        lock.readLock().lock();

        // il try finally mi assicura che se nel try il codice viene eseguito normalmente o causa un eccezione passserà
        // comunque ad eseguire il codice nel finally assicurandomi come in questo caso di fare un unlock per gli altri thread
        try {
            return new CopiaCampagna(this);

        } finally {
            lock.readLock().unlock();
        }
    }

    public void registraVisualizzazioni(int n) { // write lock
        
        lock.writeLock().lock();

        try{
            this.click += n;
        }finally{
            lock.writeLock().unlock();
        }
    }

    public void registraClick(int n) { // write lock
        
        lock.writeLock().lock();

        try{
            this.click += n;
        }finally{
            lock.writeLock().unlock();
        }
    }

    public void registraConversioni(int n) { // write lock

        lock.writeLock().lock();

        try{
            this.conversioni += n;
        }finally{
            lock.writeLock().unlock();
        }

    }

    public void spendi(long x) throws BudgetInsuffiecienteException {
        lock.writeLock().lock();

        try{
            if(this.budgetCentesimi > 0){
            this.budgetCentesimi -= n;
           }
           else{
            System.out.println("Non c'è il budget sufficiente");
            throw new BudgetNonSufficienteException();
           }
        }finally{
            lock.writeLock().unlock();
        }
    }

    public void ricarica(int x) {       //write lock
        lock.writeLock().lock();

        try{
            this.budgetCentesimi += n;
        }finally{
            lock.writeLock().unlock();
        }
    }

    public void setStato(StatoCampagna s) {

        lock.writeLock().lock();

        try{
            stato = s;
        }finally{
            lock.writeLock().unlock();
        }
    }
}
