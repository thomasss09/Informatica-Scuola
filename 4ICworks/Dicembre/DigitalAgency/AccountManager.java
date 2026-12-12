import java.util.Random;

public class AccountManager extends Attore {
    

    

    public AccountManager(int id, Piattaforma piattaforma, RegistroOperazioni registro) {
        super(id, piattaforma, registro);
    }

    protected void eseguiOperazione(CopiaCampagna c){
        c.leggiStato();
        
        
    }

}
