public class Stazione {
    static void main(String[] args) {

        Piattaforma piattaforma = new Piattaforma();
        RegistroOperazioni RG = new RegistroOperazioni();

        Thread[] attori = new Thread[85];
        int indice = 0;

        for (int i = 0; i < 40; i++) { // 40 account manager
            attori[indice++] = new AccountManager(i, piattaforma, RG);
        }

        for (int i = 0; i < 30; i++) { // 30 analisti
            attori[indice++] = new Analista(i, piattaforma, RG);
        }

        for (int i = 0; i < 15; i++) { // 15 responsabili marketing
            attori[indice++] = new ResponsabileMarketing(i, piattaforma, RG);
        }

        for (Thread thread : attori) {
            thread.start();
        }

        for (Thread t : attori) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("========== RIEPILOGO FINALE ==========");
        System.out.println("Numero campagne: " + piattaforma.getCampagne().size());
        System.out.println("Numero Analisti: 30");
        System.out.println("Numero Responsabili Marketing: 15");
        System.out.println("Numero Account Manager: 40");
        System.out.println("\n========== STATISTICHE CAMPAGNE ==========");
        // \n va a capo di una riga
        for (Campagna c : piattaforma.getCampagne()) {

            CopiaCampagna copia = c.leggiStato();

            System.out.println("\nCampagna ID: " + copia.getId());
            System.out.println("Budget: " + copia.getBudgetCentesimi() / 100.0 + " euro");
            System.out.println("Visualizzazioni: " + copia.getVisualizzazioni());
            System.out.println("Click: " + copia.getClick());
            System.out.println("Conversioni: " + copia.getConversioni());
            System.out.println("Stato: " + copia.getStato());
        }

        System.out.println("\n========== FINE SIMULAZIONE ==========");
    }
}
