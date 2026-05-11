package n1;

public class n2 {
    public static void m(int x){
        if (x >= 20) return;
        m(2 * x + 1);
        System.out.println(x);
    }
    public static void main(String[] args){
        m(0);
    }
}
