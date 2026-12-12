public class Analista extends Attore {


    protected void eseguiOperazione(int n){
        registraVisualizzazioni(n);
        registraClick(n);
        registraConversioni(n);
    }
}