import  java.util.Map;
import java.util.HashMap;
import java.util.Scanner;

public class LinkedListProblemsOne {

    public static Node removeloop(Node head)
    {
        if(head==null)
        {
            return null;
        }
        Node temp = checkloop1(head);
        Node temp1= temp;
        while(temp1.next!=temp)
        {
            temp1=temp1.next;
        }
        temp1.next = null;
        return head;
    }
    public static Boolean floyedloop(Node head)
    {
        if(head==null)
        {
            return false;
        }
        Node fast = head;
        Node slow = head;

        while(slow!= null && fast != null)
        {
            fast = fast.next;
            if(fast.next != null)
            {
                fast = fast.next;
            }
            slow = slow.next;

            if(slow == fast)
            {
                return true;
            }
        }
        return false;
    }

    public static Node checkloop1(Node head) {
        if (head == null) {
            return null;
        }
        Node temp = head;
        Map<Node, Boolean> visited = new HashMap<>();
        while (temp != null) {
            if (visited.containsKey(temp)) {
                return temp;
            }
            visited.put(temp, true);
            temp = temp.next;
        }
        return head;
    }


    public static Boolean checkloop(Node head) {
        if (head == null) {
            return false;
        }
        Node temp = head;
        Map<Node, Boolean> visited = new HashMap<>();
        while (temp != null) {
            if (visited.containsKey(temp)) {
                System.out.println("cycle is present at " + temp.data);
                return true;
            }
            visited.put(temp, true);
            temp = temp.next;
        }
        return false;
    }

    public static Boolean checkcircularornot(Node head) {
        if (head == null) {
            return false;
        }
        if (head.next == null) {
            return false;
        }
        Node temp = head.next;
        while (temp != null && temp != head) {
            temp = temp.next;
        }
        if (temp == head) {
            return true;
        }
        return false;
    }

    public static Node Reverse_K_elements_in_linked_list(Node head, int k) {
        if (head == null) {
            return null;
        }
        if (head.next == null) {
            return head;
        }
        Node prev = null;
        Node curr = head;
        Node next = null;
        int cnt = 0;
        while (curr.next != null && cnt < k) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
            cnt++;
        }
        head.next = Reverse_K_elements_in_linked_list(next, k);
        return prev;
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

    public static Node ConverCircular(Node head) {
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = head;
        return head;
    }

    public static Node insertloopinlinkedlist(Node head) {
        int cnt = 0;
        Node temp1 = head;
        Node temp2 = head;
        while (temp2.next != null) {
            temp2 = temp2.next;
        }
        while (cnt < 2) {
            temp1 = temp1.next;
            cnt++;
        }
        temp2.next = temp1;
        return head;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node N1 = new Node(0);
        Node head = N1;
        head = insertAtHead(head, 1);
        head = insertAtHead(head, 2);
        head = insertAtHead(head, 3);
        head = insertAtHead(head, 4);
        head = insertAtHead(head, 5);
        System.out.println("enter the choice");
        System.out.println("1. is for the reverse in k");
        System.out.println("2. check the link list is circle or not");
        System.out.println("3. check the link list has loop or not using map");
        System.out.println("4. check the link list has loop or not using floyed loop mathod");
        System.out.println("5. remove loop in linked list");
        int ch = sc.nextInt();
        switch (ch) {
            case 1: {
                System.out.println("here is your reversed linked list and enter the group size");
                int k = sc.nextInt();
                head = Reverse_K_elements_in_linked_list(head, k);
                print(head);

            }
            case 2:
            {head = ConverCircular(head);
                System.out.println("your linked is circular is " + checkcircularornot(head));}
            case 3: {
                head = insertloopinlinkedlist(head);
                System.out.println("your linked list has inner loop in for " + checkloop(head));
            }
            case 4: {
                head = insertloopinlinkedlist(head);
                System.out.println("your linked list has inner loop in for " + floyedloop(head));
            }
            case 5:
            {
                head = insertloopinlinkedlist(head);
                System.out.println(checkloop(head));
                head = removeloop(head);
                System.out.println("here is your removed loop"+checkloop(head));
                            }
        }
    }
}

