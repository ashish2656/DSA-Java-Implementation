import java.util.HashMap;
import java.util.Map;


public class clone_a_link_list {

    public static Node insertAtTail(Node head, Node tail, int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        return tail; // Return the new tail
    }

    public static Node cloneNode(Node head) {
        Node cloneHead = null;
        Node cloneTail = null;
        Node temp = head;
        Map<Node, Node> oldToNewNode = new HashMap<>();

        // Create a copy of the linked list
        while (temp != null) {
            if (cloneHead == null) {
                cloneHead = new Node(temp.data);
                cloneTail = cloneHead;
            } else {
                cloneTail.next = new Node(temp.data);
                cloneTail = cloneTail.next;
            }
            oldToNewNode.put(temp, cloneTail);
            temp = temp.next;
        }

        // Copy the random pointers
        temp = head;
        Node cloneTemp = cloneHead;
        while (temp != null) {
            cloneTemp.random = oldToNewNode.get(temp.random);
            temp = temp.next;
            cloneTemp = cloneTemp.next;
        }

        return cloneHead;
    }

    public static void display(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.println("Data: " + temp.data + ", Random: " + (temp.random != null ? temp.random.data : "null"));
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        head.random = head.next.next;
        head.next.random = head.next.next.next;
        head.next.next.random = head;
        head.next.next.next.random = head.next.next.next.next;
        head.next.next.next.next.random = head.next;

        System.out.println("Original Linked List:");
        display(head);

        Node cloneHead = cloneNode(head);

        System.out.println("Cloned Linked List:");
        display(cloneHead);
    }
}
