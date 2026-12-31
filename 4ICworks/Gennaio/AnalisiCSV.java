import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// informazioni da un video "Java read CSV File";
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
            System.out.println("digita un numero di quelli a sinistra per vedere l'albero genealogico di questo capostipite");
            int numero = SC.nextInt();
            System.out.println("number received successfully"); // ora devo stampare l'albero intero del nuemero che mi
                                                                // chiede
            SC.close();

            if (numero > lista.size() - 1) { // size è uguale a length
                System.out.println("numero non valido ");
            }
            // inserisco il capostipite come radice del mio albero
            Albero<String> albero = new Albero<>();
            albero.inserisci(lista.get(numero), null);
            // in base all'ID vedo il figlio e tutto a destra vedo chi è il genitore
            // controllare tutti gli ID e dividerli in 5 liste di adiacenza fatto ciò in
            // base alla richiesta printo l'albero
            int cont = -1;
            reader.close();
            reader = new BufferedReader(new FileReader(file));
            line = reader.readLine();
            String[] sp = line.split(",");
            String primoSplit = sp[0].trim();
            lista.clear();
            while ((line=reader.readLine()) != null) {
                String[] row = line.split(",");
                String ultimoSplit = row[row.length - 1].trim();
                cont++;
                System.out.println(cont);
                System.out.println("non sono entrato");
                if (primoSplit.equals(ultimoSplit)) {
                    primoSplit = row[0].trim();
                    lista.add(line);
                    System.out.println("sono entrato");
                }
            }
            for (String idx : lista) {
                System.out.println(idx);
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
