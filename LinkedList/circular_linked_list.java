
class NODE1
{
    public int data;
    NODE1 next;

    NODE1(int data)
    {
     this.data=data;
     next=null;
    }

}





public class circular_linked_list {
    public static NODE1 addelementtoCLL(NODE1 tail,int element,int d)
    {
        if(tail==null)
        {
            NODE1 newnode= new NODE1(d);
            tail=newnode;
            newnode.next=newnode;
        }
        else {
            NODE1 curr = tail;
            while(curr.data!=element)
            {
                curr=curr.next;
            }
            NODE1 nNODE = new NODE1(d);
            nNODE.next = curr.next;
            curr.next=nNODE;

        }
        return tail; }

    public static void display(NODE1 tail)
    {
        NODE1 temp=tail;
        do {
            System.out.println(tail.data+" ");
            tail=tail.next;
        }while(temp!=tail);
    }
    public static NODE1 deleteFromCLL(NODE1 tail, int element) {
        if (tail == null) {
            System.out.println("List is empty");
            return null;
        }
        if (tail.data == element) {
            if (tail.next == tail) {
                tail = null;
                return tail;
            } else {
                NODE1 curr = tail;
                while (curr.next != tail) {
                    curr = curr.next;
                }
                curr.next = tail.next;
                tail = tail.next;
                return tail;
            }
        } else {
            NODE1 curr = tail;
            while (curr.next != tail && curr.next.data != element) {
                curr = curr.next;
            }
            if (curr.next == tail) {
                System.out.println("Element not found in the list");
                return tail;
            } else {
                curr.next = curr.next.next;
                return tail;
            }
        }
    }

    public static void main(String[] args)
{
   NODE1 node1 = new NODE1(1);
   NODE1 tail=node1;
   node1.next=tail;
    tail=addelementtoCLL(tail,1,2);
    tail=addelementtoCLL(tail,2,3);
    tail=addelementtoCLL(tail,3,4);
   display(tail);
   tail=deleteFromCLL(tail,2);
   display(tail);
}
}
