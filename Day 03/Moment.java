import java.util.Scanner;

class Node {
    int mass, velocity;
    Node next;

    Node(int m, int v) {
        mass = m;
        velocity = v;
        next = null;
    }
}

class Moment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node temp = null;

        for (int i = 0; i < n; i++) {
            int m = sc.nextInt();
            int v = sc.nextInt();

            Node newNode = new Node(m, v);

            if (head == null) {
                head = newNode;
                temp = newNode;
            } else {
                temp.next = newNode;
                temp = newNode;
            }
        }

        int total = 0;

        temp = head;

        while (temp != null) {
            total += temp.mass * temp.velocity;
            temp = temp.next;
        }

        System.out.println(total);
    }
}
