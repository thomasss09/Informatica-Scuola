import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Piattaforma {
    private List<Campagna> campagne;

    public Piattaforma() {
        List<Campagna> temp = new ArrayList<>();
        Random r = new Random();

        for (int i = 0; i < 50; i++) {

            long budget = (r.nextInt(15001) + 5000) * 100L;
            // creo le campagne
            temp.add(new Campagna(i + 1, "Campagna " + (i + 1), budget, 0, 0, 0, StatoCampagna.ATTIVA));
        }

        this.campagne = temp;
    }

    public Campagna get(int Id) {
        for (Campagna c : campagne) { // for each che scorre la lista di campagne e se l'id della campagna è uguale a
                                      // quello passato come parametro allora ritorna la campagna altrimenti ritorna
                                      // null
            if (c.getId() == Id) {
                return c;
            }
        }
        return null;
    }

    public List<Campagna> getCampagne() {
        return campagne;
    }

    public Campagna random(java.util.Random r) { // ritorna una campagna random dalla lista di campagne
        if (campagne.isEmpty()) {
            return null;
        }
        int index = r.nextInt(campagne.size());
        return campagne.get(index);
    }

    public int totale() {
        return campagne.size();
    }

}
