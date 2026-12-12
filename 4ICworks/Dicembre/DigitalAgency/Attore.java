import java.util.Random;

public abstract class Attore extends Thread{ 
    protected int id;
    protected Piattaforma piattaforma;
    protected RegistroOperazioni registro;
    protected Random random;
    
    
    

    public Attore(int id, Piattaforma piattaforma, RegistroOperazioni registro, Random random) {
        this.id = id;
        this.piattaforma = piattaforma;
        this.registro = registro;
        this.random = random;
    }
    public void run(){
        Campagna c = piattaforma.random();

        if (c != null) {
            eseguiOperazione(c);
        }
    }
    protected abstract void eseguiOperazione(Campagna c);
}
