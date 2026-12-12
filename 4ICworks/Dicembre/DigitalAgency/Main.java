public class Main {
     static void main(String[] args) {
        Piattaforma piattaforma = new Piattaforma();
        
        RegistroOperazioni RG = new RegistroOperazioni();
        Thread[] attori = new Thread[85];
        int indice = 0;

        for (int i = 0; i <= 40; i++) {  // 40 account manager
            attori[indice++] = new AccountManager(i, piattaforma, RG);
        }
        
        for (int i = 0; i < 30; i++) { //  30 analisti
            attori[indice++] = new Analista(i, piattaforma, RG);
        }

        for (int i = 0; i < 15; i++) { // 15 responsabili marketing
            attori[indice++] = new ResponsabileMarketing(i, piattaforma, RG);
        }

        for (Thread thread : attori) {
            thread.start();
        }
        
        System.out.println(
                "Numero campagne: " + piattaforma.totale()
        );
    }
}
