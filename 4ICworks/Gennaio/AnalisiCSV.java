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
            List<String> s = new ArrayList<>();
            while ((line = reader.readLine()) != null) {
                String[] row = line.split(",");
                String ultimoSplit = row[row.length - 1].trim(); // mi prende la parte della stringa contente 0, 1 , -1

                if (ultimoSplit.equals("-1")) {
                    s.add(line);
                }
            }
            System.out.println("questi sono i capistipiti:");
            System.out.println(" ");
            for (String idx : s) {
                System.out.println(idx);
            }
            System.out.println("digita un numero di quelli che puoi trovare a sinistra per vedere i suoi successori");
            int numero = SC.nextInt();
            SC.close();
            if (numero > s.size() - 1) { // size è uguale a length
                System.out.println("numero non valido ");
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
