import java.util.Arrays;

public class Pizzeria {
    public static void main(String[] args) {

        Bancone banc = new Bancone(new String[4]);
        Cuoco c1 = new Cuoco("cuoco1", banc);
        Cuoco c2 = new Cuoco("cuoco2", banc);

        Fattorino f1 = new Fattorino("Fattorino1", banc);
        Fattorino f3 = new Fattorino("Fattorino3", banc);
        Fattorino f2 = new Fattorino("Fattorino2", banc);
 
        c1.start();
        c2.start();
        f1.start();
        f2.start();
        f3.start();
        try {
            //System.out.println("Aspetto i thread...");

            c1.join();
            //System.out.println("Cuoco 1 terminato");

            c2.join();
           // System.out.println("Cuoco 2 terminato");

            f1.join();
           // System.out.println("Fattorino 1 terminato");

            f2.join();
           // System.out.println("Fattorino 2 terminato");

            f3.join();
            //System.out.println("Fattorino 3 terminato");

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("---------------SERVIZIO TERMINADO---------------");
        System.out.println("---------------SERVIZIO TERMINADO---------------");
        System.out.println("---------------SERVIZIO TERMINADO---------------");
        System.out.println("---------------SERVIZIO TERMINADO---------------");
        System.out.println("---------------SERVIZIO TERMINADO---------------");
        System.out.println("---------------SERVIZIO TERMINADO---------------");
        System.out.println("---------------SERVIZIO TERMINADO---------------");
        System.out.println("---------------SERVIZIO TERMINADO---------------");
        System.out.println("---------------SERVIZIO TERMINADO---------------");
        System.out.println("---------------SERVIZIO TERMINADO---------------");
        System.out.println("---------------SERVIZIO TERMINADO---------------");


    }
}
