public class Cuoco extends Thread {

    private Bancone b;

    
    public Cuoco(String nome ,Bancone b) {
        super(nome);
        this.b = b;
    }

 
     @Override
    public void run() {
        try {
            for (int i = 0; i < 6; i++) {
                Thread.sleep(100);
                 b.Metti("Margherita"); 
                 System.out.println(getName() + " sta mettendo la pizza ");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }
}
