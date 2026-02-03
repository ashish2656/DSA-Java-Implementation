

import java.util.Scanner;

public class reverse_Linklist {

    public static int len(Node head)
    {

        if(head==null)
        {
            return 0;
        }
        else if(head.next==null)
        {
            return 1;
        }

        int len=0;
        Node curr= head;
        while(curr!=null)
        {
            len++;
            curr=curr.next;
        }
        return len;
    }
    public static Node Middle(Node head)
    {
        int len=len(head);
        if(head==null ) {
            return null;
        }
        else if(head.next==null)
        {
            return head;
        }

    int  len1 = len(head)/2-1;
        int cnt=0;
        Node curr=head;
        while(len1>cnt)
        {

            curr=curr.next;
           cnt++;
        }
        return curr;
    }
    public static Node insertAtHead(Node head, int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        return newNode;
    }

    public static void print(Node head) {
        Node currentNode = head;
        while (currentNode != null) {
            System.out.print(currentNode.data + " ");
            currentNode = currentNode.next;
        }
        System.out.println();
    }

    public static Node reverse1(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node curr = head;
        Node prev = null;
        Node forward = null;
        while (curr != null) {
            forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;
        }
        return prev;
    }

    public static Node RR(Node curr, Node prev) {
        if (curr == null) {
            return prev;
        }
        Node forward = curr.next;
        Node newHead = RR(forward, curr);
        curr.next = prev;
        return newHead;
    }

    public static Node RR1(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node newnode = RR1(head.next);
        newnode.next = head;
        head.next = null;
        return newnode;
    }

    public static Node reverse3(Node head) {
        return RR1(head);
    }

    public static Node reverse2(Node head) {
        return RR(head, null);
    }

    public static void main(String[] args) {
        Node node1 = new Node(0);
        Node head = node1;
        head = insertAtHead(head, 1);
        head = insertAtHead(head, 2);
        head = insertAtHead(head, 3);
        head = insertAtHead(head, 4);
        head = insertAtHead(head, 5);

        print(head);
        System.out.println("enter the choice number");
        Scanner sc = new Scanner(System.in);
        int ch = sc.nextInt();
        switch (ch) {
            case 1: {
                System.out.println("Iterator way of reversing linked list");
                head = reverse1(head);
                print(head);
                break;
            }
            case 2: {
                System.out.println("Recursive way first method");
                head = reverse2(head);
                print(head);
                break;
            }
            case 3: {
                System.out.println("Recursive way Second method");
                head = reverse3(head);
                print(head);
                break;
            }
            case 4: {
                System.out.println("middle of linked list");
                System.out.println(len(head));
                Node middle = Middle(head);
                System.out.println(middle.data);
                print(head);
                break;
            }
        }
    }
}


