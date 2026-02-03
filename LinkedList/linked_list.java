class Node {
    public int data;
    public Node next;
    public Node random;

    Node left;
    Node right;

Node (){};
    Node(int data) {
        this.data = data;
        next = null;
        random = null;
        left = null;
        right = null;
    }
}

public class linked_list {

    public static Node insertAtHead(Node head, int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        return newNode;
    }

    public static Node insertAtTail(Node head, int data) {
        Node newNode = new Node(data);
        if (head == null) {
            return newNode;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        return head;
    }

    public static void print(Node head) {
        Node currentNode = head;
        while (currentNode != null) {
            System.out.print(currentNode.data + " ");
            currentNode = currentNode.next;
        }
        System.out.println();
    }


    public static void main(String[] args) {
        Node head = null;


        head = insertAtHead(head, 56);
        head = insertAtHead(head, 34);
        head = insertAtHead(head, 67);
        head = insertAtHead(head, 45);
        head = insertAtHead(head, 23);

        System.out.println("Linked List after insert at head:");
        print(head);


        head = insertAtTail(head, 34);
        head = insertAtTail(head, 54);

        System.out.println("Linked List after insert at tail:");
        print(head);
    }
}
