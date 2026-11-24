import CodePile.Coda;
import CodePile.Pila;

public class Espressioni {
    Pila<Character> p;
    public Espressioni() {
        this.p = new Pila<>();
    }



    public boolean isRight(String s) {
        for (int i = 0; i < s.length() ; i++) {
            char si = s.charAt(i);
            if(si == '{' || si == '[' || si == '(') p.push(si);
            else if (si == '}' || si == ']' || si == ')') {
                Character c = p.pop();
                if (!((c == '{' && si == '}') || (c == '[' && si == ']') || (c == '(' && si == ')'))) return false;
            }
        }
        return true;
    }



    /*{[(  )]}*/
    public static void main(String[] args) throws Exception {
        Espressioni e = new Espressioni();
        System.out.println(e.isRight("{[()]}"));
    }
}
