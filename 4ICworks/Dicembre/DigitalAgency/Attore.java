public abstract class Attore extends Thread { 
    protected int id;
    protected Piattaforma piattaforma;
    protected RegistroOperazioni registro;
    

    public Attore(int id, Piattaforma piattaforma, RegistroOperazioni registro) {
        this.id = id;
        this.piattaforma = piattaforma;
        this.registro = registro;
    }

    public void run(){
        Campagna campagna = piattaforma.random();
        if (campagna == null) {
            return; // nessuna campagna disponibile su cui operare
        }

        eseguiOperazione(campagna);
        registro.registra();
    }

    protected abstract void eseguiOperazione(Campagna c);
}
