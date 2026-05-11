
package n7;

public class ArrayList {
    public static void main(String[] args) {
        int N = 10;
        java.util.ArrayList<Integer> list = new java.util.ArrayList<>();
        for (int i = 1; i <= N; i++) list.add(i);

        int index = 0;
        while (list.size() > 1) {
            index = (index + 1) % list.size();
            list.remove(index);
        }
        System.out.println("Остался (ArrayList): " + list.get(0));
    }

}
