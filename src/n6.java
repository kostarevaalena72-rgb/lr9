import java.util.HashMap;
import java.util.Map;
public class n6 {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();

        for (int i = 0; i < 10; i++) {
            map.put(i, "Строка_" + i + "_длиной_больше_пяти");
        }

        System.out.println("Строки с ключом > 5:");
        for (Map.Entry<Integer, String> e : map.entrySet()) {
            if (e.getKey() > 5)
                System.out.println(e.getValue());
        }

        System.out.print("Строка при ключе 0: ");
        System.out.println(map.getOrDefault(0, ""));


        long product = 1;
        for (Map.Entry<Integer, String> e : map.entrySet()) {
            if (e.getValue().length() > 5) {
                product *= e.getKey();
            }
        }
        System.out.println("Произведение ключей с длиной строки > 5: " + product);
    }
}
