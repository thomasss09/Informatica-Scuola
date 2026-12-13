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

    public void run(){
        Campagna campagna = new Campagna(id, getName(), 10000, 1, 1, 1, StatoCampagna.ATTIVA);
        if (campagna.getStato() == StatoCampagna.TERMINATA) {
            return; // nessuna campagna disponibile su cui operare
        }

        eseguiOperazione(campagna);
        registro.registra();
    }

    protected abstract void eseguiOperazione(Campagna c);
}
