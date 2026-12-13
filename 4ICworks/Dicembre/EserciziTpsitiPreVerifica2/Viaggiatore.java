import java.util.Random;

public class Viaggiatore extends Thread {

    private Tabellone tb;
    int i = 0;
    Random r = new Random();
    long n = r.nextInt(401);

    public Viaggiatore(String nome, Tabellone tb) {
        super(nome);
        this.tb = tb;
    }

    @Override
    public void run() {
        while (i != 3) {
            i++;
            String messaggio = tb.leggi(getName());
            System.out.println(getName() + " legge: " + messaggio);

            try {
                Thread.sleep(n);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            //System.out.println("pausa random per " + n + " ms");
 
        }
    }
}
