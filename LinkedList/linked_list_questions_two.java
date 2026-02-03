import java.util.Scanner;

public class linked_list_questions_two {
    public static Node RemoveDuplicates(Node head) {
        if (head == null) {
            return null;
        }
        Node curr = head;
        while (curr != null && curr.next != null){
            if (curr.data == curr.next.data && curr.next != null) {
                Node next_next = curr.next.next;
                curr.next = next_next;
            } else {
                curr = curr.next;
            }
    }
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

    public static Node insertAtHead(Node head, int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        return newNode;
    }
    public static void main(String[] args)
    {
        Node newnode = new Node(0);
        Node head = newnode;
        head = insertAtHead(head, 1);
        head = insertAtHead(head, 5);
        head = insertAtHead(head, 3);
        head = insertAtHead(head, 1);
        head = insertAtHead(head, 8);
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the choice");
        System.out.println("1.Remover duplicae in sorted list");
        int ch = sc.nextInt();

        switch (ch)
        {
            case 1:
            { print(head);
                System.out.println("here is your duplicate removed list" );
                head=RemoveDuplicates(head);
                print(head);
            }
        }
    }
}
