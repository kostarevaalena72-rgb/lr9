public class MyList {
    int value;
    MyList next;

    public MyList(int value, MyList next) {
        this.value = value;
        this.next = next;
    }

        public static MyList createHead(int... values) {
            MyList head = null;
            for (int i = values.length - 1; i >= 0; i--) {
                head = new MyList(values[i], head);
            }
            return head;
        }

        public static MyList createTail(int... values) {
            if (values.length == 0) return null;
            MyList head = new MyList(values[0], null);
            MyList tail = head;
            for (int i = 1; i < values.length; i++) {
                tail.next = new MyList(values[i], null);
                tail = tail.next;
            }
            return head;
        }

        public static String toString(MyList head) {
            StringBuilder sb = new StringBuilder();
            MyList cur = head;
            while (cur != null) {
                sb.append(cur.value).append(" ");
                cur = cur.next;
            }
            return sb.toString();
        }

        public static MyList addFirst(MyList head, int value) {
            return new MyList(value, head);
        }

        public static MyList addLast(MyList head, int value) {
            if (head == null) return new MyList(value, null);
            MyList cur = head;
            while (cur.next != null) cur = cur.next;
            cur.next = new MyList(value, null);
            return head;
        }

        public static MyList insert(MyList head, int index, int value) {
            if (index <= 0 || head == null) return addFirst(head, value);
            MyList cur = head;
            int i = 0;
            while (cur.next != null && i < index - 1) {
                cur = cur.next;
                i++;
            }
            cur.next = new MyList(value, cur.next);
            return head;
        }

        public static MyList removeFirst(MyList head) {
            return (head == null) ? null : head.next;
        }

        public static MyList removeLast(MyList head) {
            if (head == null || head.next == null) return null;
            MyList cur = head;
            while (cur.next.next != null) cur = cur.next;
            cur.next = null;
            return head;
        }

        public static MyList remove(MyList head, int index) {
            if (head == null) return null;
            if (index == 0) return head.next;
            MyList cur = head;
            int i = 0;
            while (cur.next != null && i < index - 1) {
                cur = cur.next;
                i++;
            }
            if (cur.next != null) cur.next = cur.next.next;
            return head;
        }

        public static MyList createHeadRec(int... values) {
            return createHeadRecHelper(values, 0);
        }

        private static MyList createHeadRecHelper(int[] arr, int pos) {
            if (pos >= arr.length) return null;
            MyList tail = createHeadRecHelper(arr, pos + 1);
            return new MyList(arr[pos], tail);
        }

        public static MyList createTailRec(int... values) {
            return createTailRecHelper(values, 0);
        }

        private static MyList createTailRecHelper(int[] arr, int pos) {
            if (pos >= arr.length) return null;
            MyList node = new MyList(arr[pos], null);
            node.next = createTailRecHelper(arr, pos + 1);
            return node;
        }

        public static String toStringRec(MyList head) {
            if (head == null) return "";
            return head.value + " " + toStringRec(head.next);
        }

        public static void main(String[] args) {

            MyList list1 = createHead(1, 2, 3, 4, 5);
            System.out.println("createHead: " + toString(list1));

            MyList list2 = createTail(1, 2, 3, 4, 5);
            System.out.println("createTail: " + toString(list2));

            list2 = addFirst(list2, 0);
            list2 = addLast(list2, 6);
            System.out.println("addFirst/Last: " + toString(list2));

            list2 = insert(list2, 3, 99);
            System.out.println("insert(3,99): " + toString(list2));

            list2 = removeFirst(list2);
            list2 = removeLast(list2);
            list2 = remove(list2, 1);
            System.out.println("после удалений: " + toString(list2));

            MyList list3 = createHeadRec(10, 20, 30);
            System.out.println("createHeadRec: " + toStringRec(list3));

            MyList list4 = createTailRec(10, 20, 30);
            System.out.println("createTailRec: " + toStringRec(list4));
        }
    }


