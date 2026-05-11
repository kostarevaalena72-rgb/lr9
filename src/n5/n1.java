package n5;

class Node {
    int value;
    Node next;
    Node(int v, Node n) { value = v; next = n; }
}

public class n1 {
    public static void main(String[] args) {
        Node head = null;
        for (int i = 5; i >= 0; i--) {
            head = new Node(i, head);
        }

        for (Node p = head; p != null; p = p.next)
            System.out.print(p.value + " ");
    }
}
