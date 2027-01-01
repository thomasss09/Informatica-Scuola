import java.io.*;
import java.lang.classfile.instruction.SwitchCase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

// informazioni prese da un video "Java read CSV File" per capire come usare come input il csv.

public class AnalisiCSV {
    public static void main(String[] args) {
        Scanner SC = new Scanner(System.in);
        String file = "C:\\Users\\thoma\\Documents\\GitHub\\Informatica-Scuola\\4ICworks\\Gennaio\\CompitiPerLeVacanze\\genealogia.csv";
        BufferedReader reader = null;
        String line = "";

        try {
            reader = new BufferedReader(new FileReader(file));// serve per leggere il file
            List<String> lista = new ArrayList<>();
            while ((line = reader.readLine()) != null) {
                String[] row = line.split(",");
                String ultimoSplit = row[row.length - 1].trim(); // mi prende la parte della stringa contente 0, 1 , -1

                if (ultimoSplit.equals("-1")) {
                    lista.add(line);
                }
            }
            System.out.println("questi sono i capistipiti:");
            System.out.println(" ");
            for (String idx : lista) {
                System.out.println(idx);
            }
            System.out.println( "digita un numero di quelli a sinistra per vedere l'albero genealogico di questo capostipite");
            int numero = SC.nextInt();
            // ora devo stampare l'albero intero del nuemero che mi dice
            SC.close();

            if (numero > lista.size() - 1) { // size è uguale a length
                throw new IndexOutOfBoundsException("il numero da lei scelto non è presente nella lista ");
            }
            // inserisco il capostipite come radice del mio albero
            Albero<String> albero = new Albero<>();
            albero.inserisci(lista.get(numero), null);

            // in base all'ID vedo il figlio e tutto a destra vedo chi è il genitore
            // controllare tutti gli ID e con ricerca in bfs stampare nipoti e figli

            reader.close(); // sono arrivato alla fine del csv allora chiudo reader e ne creo uno nuovo per ripartire dall'inizio
            reader = new BufferedReader(new FileReader(file));
            if (numero > 0) {
                for (int i = 0; i < numero; i++) {
                    reader.readLine();
                }
            }
            line = reader.readLine();

            while ((line = reader.readLine()) != null) {

                String genitore = null;
                String[] row = line.split(",");
                String ultimoSplit = row[row.length - 1].trim();

                for (String str : albero.esportaAlbero(true)) {
                    String primoSplit = str.split(",")[0];
                    if (primoSplit.equals(ultimoSplit)) {
                        genitore = str;
                        break;
                    }
                }
                if (genitore != null) {
                    albero.inserisci(line, genitore, true);
                }
            }

            for (String r : albero.esportaAlbero(true)) {
                System.out.println(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    }

}
