import java.util.Random;

public class Analista extends Attore {


    public Analista(int id, Piattaforma piattaforma, RegistroOperazioni registro) {
        super(id, piattaforma, registro);
    }
 
    protected void eseguiOperazione(int n){
        registraVisualizzazioni(n);
        registraClick(n);
        registraConversioni(n);
    }
}