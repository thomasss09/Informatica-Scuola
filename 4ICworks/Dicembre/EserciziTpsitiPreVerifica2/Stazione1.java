public class Stazione1 {
    public static void main(String[] args) {
        Tabellone tab = new Tabellone("Nessun treno disponibile");
        Capostazione cp = new Capostazione("CAPOSTAZIONE1 ===> " , tab);
        Viaggiatore vg1 = new Viaggiatore("Viaggiatore1! ==> ", tab);
        Viaggiatore vg2 = new Viaggiatore("Viaggiatore2! ==> ", tab);
        Viaggiatore vg3 = new Viaggiatore("Viaggiatore3! ==> ", tab);
        Viaggiatore vg4 = new Viaggiatore("Viaggiatore4! ==> ", tab);
        Viaggiatore vg5 = new Viaggiatore("Viaggiatore5! ==> ", tab);

         
        vg1.start();
        vg2.start();
        cp.start();
        vg3.start();
        vg4.start();
        vg5.start();

        try {
            cp.join();
            vg1.join();
            vg2.join();
            vg3.join();
            vg4.join();
            vg5.join();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
            System.out.println("                                                     ");
            System.out.println("                                                     ");
            System.out.println("                                                     ");
            System.out.println("                                                     ");

            System.out.println("TUTTI HANNO FINITO DI LEGGERE E SCRIVERE SUL TABELLONE");
    }
}
