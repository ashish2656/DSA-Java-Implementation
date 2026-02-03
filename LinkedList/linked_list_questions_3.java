import java.util.Scanner;

public class linked_list_questions_3 {
    public static Node solve(Node first, Node second) {
        Node dummy = new Node(0); // dummy node to simplify handling the head
        Node curr = dummy; // pointer to traverse and build the merged list

        // Pointers to traverse the two lists to be merged
        Node curr1 = first;
        Node curr2 = second;

        // Traverse both lists and merge them
        while (curr1 != null && curr2 != null) {
            if (curr1.data <= curr2.data) {
                curr.next = curr1;
                curr1 = curr1.next;
            } else {
                curr.next = curr2;
                curr2 = curr2.next;
            }
            curr = curr.next;
        }

        // If any elements remain in the first list, append them
        if (curr1 != null) {
            curr.next = curr1;
        }

        // If any elements remain in the second list, append them
        if (curr2 != null) {
            curr.next = curr2;
        }

        // Return the merged list starting from the next of the dummy node
        return dummy.next;
    }


    public static Node merge(Node head1, Node head2) {
        if (head1 == null) {
            return head2;
        }
        if (head2 == null) {
            return head1;
        }
        return solve(head1, head2);
    }




    public static Node sortlist(Node head) {
        int zero = 0;
        int one = 0;
        int two = 0;
        Node temp = head;
        while (temp != null) {
            if (temp.data == 0) {
                zero++;
            } else if (temp.data == 1) {
                one++;
            } else if (temp.data == 2) {
                two++;
            }
            temp = temp.next;
        }
        temp = head;
        while (temp != null) {
            if (zero != 0) {
                temp.data = 0;
                zero--;
            } else if (one != 0) {
                temp.data = 1;
                one--;
            } else if (two != 0) {
                temp.data = 2;
                two--;
            }
            temp = temp.next;
        }
        return head;
    }

    public static Node insertattail(Node tail,Node curr)
    {
        tail.next=curr;
        tail=curr;
        return tail;
    }

    public static Node sortlisone(Node head)
    {
        Node zero = new Node(-1);
        Node zerotail = zero;
        Node one = new Node(-1);
        Node onetail = one;
        Node two = new Node(-1);
        Node twotail = two;

        Node curr = head;
        while (curr != null)
        {
            int value = curr.data;
            if(value==0)
            {
             zerotail =    insertattail(zerotail,curr);
            }
            else if(value==1)
            {
             onetail=    insertattail(onetail,curr);
            }
            else if (value == 2)
            {
             twotail = insertattail(twotail,curr);
            }
            curr = curr.next;
        }
        zerotail.next = one.next;
        onetail.next = two.next;
        twotail.next =null;

        head = zero.next;
        return head;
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
public static void main(String[] args)
{Scanner sc = new Scanner(System.in);
    Node node1 = new Node(0);
    Node head = node1;
    head = insertAtHead(head, 2);
    head = insertAtHead(head, 4);

    print(head);
    System.out.println("enter the choice");
    System.out.println("1. sort 0 and 1 and 2");
    System.out.println("2. second way sort 0 and 1 and 2");
    System.out.println("3.sort and merge 2 linked list");
   int ch= sc.nextInt();
    switch (ch)
    {
        case 1:
        {
            System.out.println("here is your sorted list");
            head=sortlist(head);
            print(head);
        }
        case 2:
        {
            System.out.println("here is second your sorted list");
            head=sortlisone(head);
            print(head);
        }
        case 3:
        {
            System.out.println("merge two sorted arrays");
            Node N1= new Node(1);
             Node head1 = N1;
            head1 = insertAtHead(head1, 3);
            head1 = insertAtHead(head1, 5);
            Node Nhead = merge(head,head1);
            System.out.println("here is your list");
            print(Nhead);
        }
    }

}
}
