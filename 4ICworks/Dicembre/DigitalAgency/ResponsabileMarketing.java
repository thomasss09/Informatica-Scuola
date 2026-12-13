import java.util.Random;
 
public class ResponsabileMarketing extends Attore {
    protected void eseguiOperazione(Campagna c) {
        try {
            Random r = new Random();
            int e = r.nextInt(3) + 1; // genera un numero casuale tra 1 e 3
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
