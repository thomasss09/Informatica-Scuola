public class Fattorino extends Thread {

    private Bancone b;

    public Fattorino(String nome ,Bancone b) {
        super(nome);
        this.b = b;
    }
 
    @Override
    public void run() {
        try {
            for (int i = 0; i < 4; i++) {
                String pizza = b.Prendi();
                Thread.sleep(300);
                System.out.println(getName() + " consegna la " + pizza);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }
}
