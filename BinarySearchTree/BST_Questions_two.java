import java.util.LinkedList;
import java.util.Queue;
import java.util.Vector;

public class BST_Questions_two {


    public static void Inorder(Node root , Vector V)
    {
        if(root == null)
        {
            return;
        }
        Inorder(root.left,V);
        V.add(root.data);
        Inorder(root.right,V);
    }


    public static Node inorderTobst(int s , int e , Vector<Integer> V)
    {
        if(s>e)
        {
            return null;
        }
        int mid = (s+e)/2;
        Node root = new Node(V.get(mid));
        root.left = inorderTobst(s,mid-1,V);
        root.right = inorderTobst(mid+1,e,V);
        return root;
    }

    public static  Node BlancedBst(Node root) {
        Vector<Integer> Vec = new Vector<>();
        Inorder(root, Vec);
        return inorderTobst(0,Vec.size()-1,Vec);
    }
    public static   Node Flatten(Node root) {
        Vector<Integer> Vec = new Vector<>();
        Inorder(root , Vec);
        int n = Vec.size();

        Node newRoot = new  Node(Vec.get(0));
        Node curr = newRoot;

        for (int i = 1; i < n; i++) {
            Node temp = new Node(Vec.get(i));

            curr.left = null;
            curr.right = temp;
            curr = temp;
        }

        curr.left = null;
        curr.right = null;

        return newRoot;


        }

  public static   boolean TwoSumInBst(Node root,int target) {
        Vector<Integer> Vec = new Vector<>();
       Inorder(root , Vec);

        int i = 0;
        int j = Vec.size() - 1;
        while (i < j)
        {
            int sum = Vec.get(i) + Vec.get(j);
                 if(sum == target)
                 {
                     return true;
                 }
                 else if(sum>target)
                 {
                     j--;
                 }
                 else
                 {
                     i++;
                 }
         }
        return false;
    }




    public static void level_order_traversal(Node root)
    {
        Queue<Node> Q = new LinkedList<>();
        Q.add(root);
        Q.add(null);

        while(!Q.isEmpty())
        {
            Node front = Q.poll();
            if(front == null)
            {
                System.out.println();
                if(!Q.isEmpty())
                {
                    Q.add(null);
                }
            }
            else {

                System.out.print(" " + front.data);
                if(front.left != null)
                {
                    Q.add(front.left);
                }
                if(front.right != null)
                {
                    Q.add(front.right);
                }

            }
        }

    }
    public static Node BST_Insertion(Node root,int d)
    {
        if(root == null)
        {
            root = new Node(d);
            return root;
        }

        if(d > root.data)
        {
            root.right = BST_Insertion(root.right , d);
        }
        else {
            root.left = BST_Insertion(root.left , d);
        }
        return root;
    }

    public static Node insert_At_Binary_serch_tree(Node root, int[] arr)
    {
        for (int i = 0; i < arr.length ; i++)
        {
            int n = arr[i];

            if(n == -1)
            {
                break;
            }
            root = BST_Insertion(root,n);
        }
        return root;
    }


    public static void main(String[] args) {
        int[] arr = {10,8,21,7,27,5,4,3,-1};
        Node root = null;
        int arr1[] = {0};
        root= insert_At_Binary_serch_tree(root,arr);
        System.out.println("Two sum in Binary serch tree " + TwoSumInBst(root,9));
        System.out.println("Flatten BST in to linked list" + Flatten(root).data);
        System.out.println("Balanced Inorder Bst" + BlancedBst(root).data);
    }


}
