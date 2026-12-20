public class AccountManager extends Attore {

    public AccountManager(int id, Piattaforma piattaforma, RegistroOperazioni registro) {
        super(id, piattaforma, registro);
    }

    @Override
    protected void eseguiOperazione(Campagna c) {

        CopiaCampagna copia = c.leggiStato();

    }
}
