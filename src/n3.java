import java.util.Scanner;
public class n3 {

        static void inputArray(int[] arr, int index) {
            if (index == arr.length) return;
            Scanner sc = new Scanner(System.in);
            System.out.print("Элемент [" + index + "]: ");
            arr[index] = sc.nextInt();
            inputArray(arr, index + 1);
        }


        static void printArray(int[] arr, int index) {
            if (index == arr.length) {
                System.out.println();
                return;
            }
            System.out.print(arr[index] + " ");
            printArray(arr, index + 1);
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Размер массива: ");
            int n = sc.nextInt();
            int[] mas = new int[n];
            inputArray(mas, 0);
            System.out.print("Массив: ");
            printArray(mas, 0);
        }
}
