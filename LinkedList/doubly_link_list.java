import java.util.Scanner;

class node_ {
    public int data;
    public node_ prev;
    public node_ next;

    node_(int data) {
        this.data = data;
        next = null;
        prev = null;
    }
}


public class doubly_link_list {
    public static void print(node_ Head)
    {
        node_ displaynode = Head;
        while(displaynode != null)
        {
            System.out.print(displaynode.data + " ");
            displaynode=displaynode.next;
        }
    }
    public static int getlen(node_ head)
    {
        int len = 0;
        node_ lennode = head;

        while(lennode != null)
        {
            len++;
            lennode = lennode.next;
        }
        return len;
    }
    public static node_ insertathead(node_ head,int d)
    {
        node_ insertnode = new node_(d);
        insertnode.next=head;
        head.prev=insertnode;
        head = insertnode;
        return head;
    }

   public static node_ insertsttail(node_ tail,int d)
   {
       node_ tailnode = new node_(d);
       tail.next=tailnode;
       tailnode.prev=tail;
       tail=tailnode;
       return tail;

   }

    public static node_ instertatpos(node_ head, node_ tail, int pos, int d) {
        node_ posnode = new node_(d);
        if (pos == 1) {
            return insertathead(head, d);
        }
        node_ temp = head;
        int cnt = 1;
        while (cnt < pos - 1 && temp != null) {
            temp = temp.next;
            cnt++;
        }
        if (temp == null) {
            return head; // Position is out of bounds
        }
        posnode.next = temp.next;
        if (temp.next != null) {
            temp.next.prev = posnode; // Update previous of the node next to posnode
        }
        temp.next = posnode;
        posnode.prev = temp;

        // If posnode is inserted at the end, update tail
        if (posnode.next == null) {
            tail = posnode;
        }

        return head;
    }
    public static node_ deleteNode(int pos, node_ head) {
        if (pos == 1) {
            if (head == null) {
                System.out.println("List is empty");
                return null;
            }
            if (head.next == null) {
                return null;
            }
            node_ temp = head;
            head = head.next;
            head.prev = null;
            temp = null;
            return head;
        }
        node_ curr = head;
        node_ prev = null;
        int cnt = 1;
        while (curr != null && cnt < pos) {
            prev = curr;
            curr = curr.next;
            cnt++;
        }
        if (curr == null) {
            System.out.println("Position out of bounds");
            return head;
        }
        prev.next = curr.next;
        if (curr.next != null) {
            curr.next.prev = prev;
        }
        curr = null;
        return head;
    }

    public static void main(String[] args)
    {Scanner sc = new Scanner(System.in);
        node_ node1=new node_(0);
        node_ head=node1;
        node_ tail=node1;
        head=insertathead(head,1);
        head=insertathead(head,2);
        head=insertathead(head,3);
        head=insertathead(head,4);
        head=insertathead(head,5);

        tail=insertsttail(tail,-1);
        tail=insertsttail(tail,-2);
        head=instertatpos(head,tail,9,2);
        head=instertatpos(head,tail,10,2);
        print(head);
        System.out.println("here is your lenght "+ getlen(head));

        head=deleteNode(2,head);
        print(head); System.out.println("here is your lenght "+ getlen(head));

    }


}




