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
        if (visualizzazioni < 0 || click < 0 || conversioni < 0
                || conversioni > click || click > visualizzazioni) {
            throw new IllegalArgumentException("Metriche campagna non valide");
        }
        this.visualizzazioni = visualizzazioni;
        this.click = click;
        this.conversioni = conversioni;
        this.stato = stato;
    }

    public CopiaCampagna leggiStato() { // read lock

        lock.readLock().lock();

        // il try finally mi assicura che se nel try il codice viene eseguito
        // normalmente o causa un eccezione passserà
        // comunque ad eseguire il codice nel finally assicurandomi come in questo caso
        // di fare un unlock per gli altri thread
        try {
            return new CopiaCampagna(id, nome, budgetCentesimi, visualizzazioni, click, conversioni, stato);
        } finally {
            lock.readLock().unlock();
        }
    }

    public void registraVisualizzazioni(long n) { // write lock

        lock.writeLock().lock();

        try {
            if (stato != StatoCampagna.ATTIVA) {
                throw new IllegalStateException("Campagna non attiva");
            }
            if (n < 0) {
                throw new IllegalArgumentException("numero visualizzazioni non valido");
            }

            this.visualizzazioni += n;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public void registraClick(long n) { // write lock

        lock.writeLock().lock();

        try {
            if (stato != StatoCampagna.ATTIVA) {
                throw new IllegalStateException("Campagna non attiva");
            }

            if (n < 0 || n > visualizzazioni - click) {
                throw new IllegalArgumentException("numero click non valido");
            }
            this.click += n;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public void registraConversioni(long n) { // write lock

        lock.writeLock().lock();

        try {
            if (stato != StatoCampagna.ATTIVA) {
                throw new IllegalStateException("Campagna non attiva");
            }

            if (n < 0 || n > click - conversioni) { // conversioni ≤ click ≤ visualizzazioni sarebbe il funnel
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
            if (x < 0) {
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
            if (x < 0) { // controllo che l'importo da ricaricare sia maggiore di 0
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
            if (stato != StatoCampagna.ATTIVA) { // controllo che la campagna sia attiva
                throw new IllegalStateException("Campagna non attiva");
            }
            this.stato = s;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public long getBudgetCentesimi() {
        return budgetCentesimi;
    }

    public void setBudgetCentesimi(long budgetCentesimi) {
        this.budgetCentesimi = budgetCentesimi;
    }

    public long getVisualizzazioni() {
        return visualizzazioni;
    }

    public void setVisualizzazioni(long visualizzazioni) {
        this.visualizzazioni = visualizzazioni;
    }

    public long getClick() {
        return click;
    }

    public void setClick(long click) {
        this.click = click;
    }

    public long getConversioni() {
        return conversioni;
    }

    public void setConversioni(long conversioni) {
        this.conversioni = conversioni;
    }

    public StatoCampagna getStato() {
        return stato;
    }

    public ReentrantReadWriteLock getLock() {
        return lock;
    }

    public void setLock(ReentrantReadWriteLock lock) {
        this.lock = lock;
    }

}
