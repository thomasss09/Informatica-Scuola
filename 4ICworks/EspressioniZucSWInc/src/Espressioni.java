import CodePile.Coda;
import CodePile.Pila;

public class Espressioni {
    
    public boolean isRight(String s) {
        Pila<Character> p = new Pila<>();
        Coda<Character> c = new Coda<>();

       for (int i = 0; i < s.length() ; i++) {
        char si = s.charAt(i);
        if(si == '{' || si == '[' || si == '('){

        }
       }
       return true;
    }



    /*{[(  )]}*/
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
    }
}
