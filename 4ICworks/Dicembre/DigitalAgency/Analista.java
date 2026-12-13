
import java.util.Random;

public class Analista extends Attore {

    public Analista(int id, Piattaforma piattaforma, RegistroOperazioni registro) {
        super(id, piattaforma, registro);
    }

    @Override
    protected void eseguiOperazione(Campagna c) {

        long n = random.nextInt(10) + 1;

        c.registraVisualizzazioni(n);
        c.registraClick(n);
        c.registraConversioni(n);
    }
}
