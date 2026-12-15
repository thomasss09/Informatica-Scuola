import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CifreMaggiori extends ArrayList<Integer> {

    private List<Integer> numeri;

    public CifreMaggiori() {
        this.numeri = new ArrayList<>();
    }

    private int cont = 0;
    public void caricaDaFile(String PuzzleInput) throws FileNotFoundException {
        try (Scanner scanner = new Scanner(new File(PuzzleInput))) {
            while (scanner.hasNext()) {
                if (scanner.hasNextInt()) {
                    numeri.add(scanner.nextInt());
                    cont++;
                } else {
                    scanner.next(); // salta eventuali token non interi
                }
            }
        }
    }

    public List<Integer> getNumeri() {
        return numeri;
    }

    public void TrovaElementi(){
            int n1 ;
            int n2 ;
            int n3 ;

        for (int i = 0; i < cont; i++) {
            if(numeri.get(i) > numeri.get(i+1)){
                n1 = numeri.get(i);
                n2 = numeri.get(i+1);
                n3 = numeri.get(i+2);

                System.out.println("I tre numeri maggiori sono: " + n1 + ", " + n2 + ", " + n3);
                break;
            }
        }
    }
    public static void main(String[] args) {
        CifreMaggiori cifreMaggiori = new CifreMaggiori();
        try {
            cifreMaggiori.caricaDaFile("PuzzleInput.txt");
            cifreMaggiori.TrovaElementi();
        } catch (FileNotFoundException e) {
            System.err.println("Errore: File non trovato.");
        }
    }
}
