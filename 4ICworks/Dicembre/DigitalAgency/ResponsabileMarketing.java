import java.util.Random;
 
public class ResponsabileMarketing extends Attore {
    protected void eseguiOperazione(Campagna c) {
        try {
            int e = (int) new Random(3);
            switch (e) {
                case 1:
                    c.spendi(10000);
                    break;
                case 2:
                    c.ricarica(20000);
                    break;
                default:
                    StatoCampagna newStato = StatoCampagna.SOSPESA;
                    c.setStato(newStato);
                    break;
            }

        } catch (BudgetInsufficienteException e) {
            System.out.println("errore");
        }

    }

    public ResponsabileMarketing(int id, Piattaforma piattaforma, RegistroOperazioni registro) {
        super(id, piattaforma, registro);
    }

}
