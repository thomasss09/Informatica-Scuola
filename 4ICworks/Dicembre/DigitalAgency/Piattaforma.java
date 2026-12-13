import java.util.ArrayList;
import java.util.List;

public class Piattaforma {
    private List<Campagna> campagne;
        
     
    public Piattaforma() {
       List<Campagna> temp = new ArrayList<>();
       long budget = 500000 + random.nextInt(99999); // crea un budget random
       for (int i = 0; i <= 50 ; i++) {
        temp.add(new Campagna(i, "camp", budget, 1, 1, 1, StatoCampagna.ATTIVA));
       }
    }

    public Campagna get(int Id) {
        for (Campagna c : campagne) { // for each che scorre la lista di campagne e se l'id della campagna è uguale a
                                      // quello passato come parametro allora ritorna la campagna altrimenti ritorna null
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public Campagna random(java.util.Random r) { // ritorna una campagna random dalla lista di campagne 
        int indice = r.nextInt(campagne.size());
        return campagne.get(indice);
    }

    public int totale() {
       return campagne.size();
    }
    
}
