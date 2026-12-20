import java.util.ConcurrentModificationException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

public class RegistroOperazioni {
    private AtomicLong contatotore = new AtomicLong(0); // contatore atomico per il numero totale di operazioni
                                                        // registrate
    private ConcurrentLinkedQueue<String> operazioniRegistrate = new ConcurrentLinkedQueue<>(); // lista thread-safe per
                                                                                                // le operazioni
                                                                                                // registrate

    public RegistroOperazioni() {

    }

    public synchronized void registra() {
        contatotore.incrementAndGet(); // incrementa il contatore in maniera atomica come richiesto dal file
        operazioniRegistrate.add("Operazione registrata"); // aggiunge una stringa alla lista in maniera thread-safe
                                                           // come richiesto dal file
    }

    public void StampaRiepilogo() {
        System.out.println("Numero totale di operazioni registrate: " + contatotore.get());
        System.out.println("Lista delle operazioni registrate: ");
        for (String operazione : operazioniRegistrate) { // for each che scorre la lista di operazione registrate e
                                                         // stampa a video ogni operazione
            System.out.println(operazione);
        }
    }
}
