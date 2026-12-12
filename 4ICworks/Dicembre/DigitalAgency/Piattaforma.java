import java.util.List;

public class Piattaforma {
    private List<Campagna> campagne;

    public Campagna get(int Id) {
        for (Campagna c : campagne) { // for each che scorre la lista di campagne e se l'id della campagna è uguale a
                                      // quello passato come parametro allora ritorna la campagna altrimenti ritorna null
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public Campagna random(random r) { // ritorna una campagna random dalla lista di campagne 
        int indice = r.nextInt(campagne.size());
        return campagne.get(indice);
    }

    public int totale() {
        int tot = 0;
        for (Campagna c : campagne) {
            tot += c.getBudgetCentesimi();
        }
        return tot;
    }
}
