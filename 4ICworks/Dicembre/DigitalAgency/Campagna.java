import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Campagna {
    private int id;
    private String nome;
    private long budgetCentesimi;
    private long visualizzazioni;
    private long click;
    private long conversioni;
    private StatoCampagna stato;
    private ReentrantReadWriteLock lock = new ReentrantReadWriteLock(true);
 
    public Campagna(int id, String nome, long budgetCentesimi, long visualizzazioni, long click, long conversioni,
            StatoCampagna stato) {
        this.id = id;
        this.nome = nome;
        this.budgetCentesimi = budgetCentesimi;
        this.visualizzazioni = 0;
        this.click = 0;
        this.conversioni = 0;
        this.stato = StatoCampagna.ATTIVA;
    }

    public CopiaCampagna leggiStato() { // read lock

        lock.readLock().lock();

        // il try finally mi assicura che se nel try il codice viene eseguito
        // normalmente o causa un eccezione passserà
        // comunque ad eseguire il codice nel finally assicurandomi come in questo caso
        // di fare un unlock per gli altri thread
        try {
            return new CopiaCampagna(id, budgetCentesimi, visualizzazioni, click, conversioni, stato);

        } finally {
            lock.readLock().unlock();
        }
    }

    public void registraVisualizzazioni(int n) { // write lock

        lock.writeLock().lock();

        try {
            if (stato != StatoCampagna.ATTIVA) {
                throw new IllegalStateException("Campagna non attiva");
            }
            if (n < 0 || n < click) {
                throw new IllegalArgumentException("numero visualizzazioni non valido");
            }

            this.visualizzazioni += n;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public void registraClick(int n) { // write lock

        lock.writeLock().lock();

        try {
            if (stato != StatoCampagna.ATTIVA) {
                throw new IllegalStateException("Campagna non attiva");
            }

            if (n < 0 || n > visualizzazioni) {
                throw new IllegalArgumentException("numero click non valido");
            }
            this.click += n;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public void registraConversioni(int n) { // write lock

        lock.writeLock().lock();

        try {
            if (stato != StatoCampagna.ATTIVA) {
                throw new IllegalStateException("Campagna non attiva");
            }

            if (n < 0 || n < click) { // l'invariante del funnel ==> (0 ≤ conversioni ≤ click ≤ visualizzazioni)
                throw new IllegalArgumentException("numero conversioni non valido");
            }
            this.conversioni += n;
        } finally {
            lock.writeLock().unlock();
        }

    }

    public void spendi(long x) throws BudgetInsufficienteException {
        lock.writeLock().lock();

        try {
            if (stato != StatoCampagna.ATTIVA) {
                throw new IllegalStateException("Campagna non attiva");
            }
            if(x < 0){
                throw new IllegalArgumentException("importo negativo non disponibile");
            }
            if (this.budgetCentesimi >= 0) {
                this.budgetCentesimi -= x;
            } else {
                System.out.println("Non c'è il budget sufficiente");
                throw new BudgetInsufficienteException();
            }
        } finally {
            lock.writeLock().unlock();
        }
    }

    public void ricarica(int x) { // write lock
        lock.writeLock().lock();

        try {
            if (stato != StatoCampagna.ATTIVA) {
                throw new IllegalStateException("Campagna non attiva");
            }
            if(x < 0){
                throw new IllegalArgumentException("importo negativo non disponibile");
            }
            this.budgetCentesimi += x;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public void setStato(StatoCampagna s) {

        lock.writeLock().lock();

        try {
            if (stato != StatoCampagna.ATTIVA) {
                throw new IllegalStateException("Campagna non attiva");
            }
            this.stato = s;
        } finally {
            lock.writeLock().unlock();
        }
    }
}
