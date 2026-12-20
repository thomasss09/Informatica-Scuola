import java.util.Random;

public abstract class Attore extends Thread {
    protected int id;
    protected Piattaforma piattaforma;
    protected RegistroOperazioni registro;
    protected Random random;

    public Attore(int id, Piattaforma piattaforma, RegistroOperazioni registro) {
        this.id = id;
        this.piattaforma = piattaforma;
        this.registro = registro;
        this.random = new Random();
    }

    public void run() {
        Campagna campagna = piattaforma.random(random); // si fa dare dal metodo random una campagna a caso dalla lista
        if (campagna == null || campagna.getStato() != StatoCampagna.ATTIVA) {
            return; // nessuna campagna disponibile su cui operare
        }

        eseguiOperazione(campagna);
        registro.registra();
    }

    protected abstract void eseguiOperazione(Campagna c);
}
