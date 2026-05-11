package n1;

public class n5 {
    static int depth = 0;

    static int fib(int n) {

        for (int i = 0; i < depth; i++) System.out.print("  ");
        System.out.println("fib(" + n + ")");
        depth++;

        int result;
        if (n == 0) result = 0;
        else if (n == 1) result = 1;
        else result = fib(n - 1) + fib(n - 2);

        depth--;

        for (int i = 0; i < depth; i++) System.out.print("  ");
        System.out.println("= " + result);
        return result;
    }

    public static void main(String[] args) {
        System.out.println("Результат: " + fib(5));
    }
}
