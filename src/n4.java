class Node {
    int value;
    Node next;
    Node(int v, Node n) { value = v; next = n; }
}

public class n4 {
    public static void main(String[] args) {

        Node node3 = new Node(3, null);
        Node node2 = new Node(2, node3);
        Node node1 = new Node(1, node2);
        Node head = new Node(0, node1);


        Node ref = head;
        while (ref != null) {
            System.out.print(ref.value + " ");
            ref = ref.next;
        }
    }

}