

public class Link_list_questions {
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

    public static Node mid(Node head)
    {
        Node slow = head;
        Node fast = head.next;
        while(slow.next!=null && fast.next!= null && fast.next.next != null)
        {
            slow = slow.next;
            fast=fast.next.next;

        }
        return slow;
    }
    public static Node merge(Node left,Node right)
    {
    if(right==null)
    {
        return left;
    }
    if(left==null)
    {
        return right;
    }

    Node ans = new Node(-1);
    Node temp = ans;

    while(left != null && right != null)
    {
        if(left.data < right.data)
        {
            temp.next = left;
            temp = left;
            left=left.next;
        }
        else {
            temp.next = right;
            temp = right;
            right = right.next;
        }
    }

    while(left!=null)
    {
        temp.next = left;
        temp = left;
        left=left.next;
    }

    while(right!= null)
    {
        temp.next = right;
        temp = right;
        right = right.next;
    }
       ans=ans.next;
       return ans;
    }

    public static Node mergeLinklists(Node head)
    {
        if(head==null||head.next==null)
        {
            return head;
        }

        Node mid = mid(head);
        Node left = head;
        Node right = mid.next;
        mid.next= null;

        mergeLinklists(right);
        mergeLinklists(left);
       Node ans  = merge(left,right);
       return ans;


    }



    public static void main(String[] args)
    {
    Node newnode = new Node(0);
    Node head = newnode;
   head= insertAtHead(head,9);
   head= insertAtHead(head,6);
   head= insertAtHead(head,2);
   head= insertAtHead(head,8);
   head= insertAtHead(head,5);
   head= insertAtHead(head,1);

   print(head);

   head = mergeLinklists(head);

   print(head);

    }
}
