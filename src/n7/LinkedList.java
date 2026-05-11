
package n7;

public class LinkedList {
    public static void main(String[] args) {
        int N = 10;
        java.util.LinkedList<Integer> list = new java.util.LinkedList<>();
        for (int i = 1; i <= N; i++) list.add(i);

        int index = 0;
        while (list.size() > 1) {
            index = (index + 1) % list.size();
            list.remove(index);
        }
        System.out.println("Остался (LinkedList): " + list.get(0));
    }
}
