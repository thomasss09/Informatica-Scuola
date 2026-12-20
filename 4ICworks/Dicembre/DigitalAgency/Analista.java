
import java.util.Random;

public class Analista extends Attore {

    public Analista(int id, Piattaforma piattaforma, RegistroOperazioni registro) {
        super(id, piattaforma, registro);
    }

    @Override
    protected void eseguiOperazione(Campagna c) {

        long n = random.nextInt(1000) + 1; // creo un numero random da 0 a 999 e aggiungo 1 per spostare questo range da
                                           // 1 a 1000

        c.registraVisualizzazioni(n);
        c.registraClick(n);
        c.registraConversioni(n);
    }
}
