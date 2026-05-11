package n5;

public class n2 {
    public static void main(String[] args) {
        Node head = null, tail = null;
        for (int i = 0; i <= 5; i++) {
            Node newNode = new Node(i, null);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        for (Node p = head; p != null; p = p.next)
            System.out.print(p.value + " ");
    }
}
