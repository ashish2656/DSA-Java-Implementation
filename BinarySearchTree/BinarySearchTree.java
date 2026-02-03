import java.util.LinkedList;
import java.util.Queue;

public class BinarySearchTree {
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

    public static Boolean BST_Recursvie(Node root,int element)
    {
        if(root == null)
        {
            return false;
        }
        if(root.data == element)
        {
            return true;
        }
        if(root.data < element)
        {
           return BST_Recursvie(root.right,element);
        }
        else
        {
            return BST_Recursvie(root.left,element);
        }

    }
    public static Boolean BST_Iteratively(Node root , int element)
    {
        Node temp = root;

        while(temp!= null)
        {
            if(temp.data == element)
            {
                return true;
            }
            if(temp.data < element)
            {
                temp = temp.right;
            }
            else
            {
                temp = temp.left;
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

    public static void main(String[] args)
    {
        int[] input = {10,8,21,7,27,5,4,3,-1};
        Node root = null;
        root = insert_At_Binary_serch_tree(root , input);
        level_order_traversal(root);
        System.out.println("for element 8 in Bst "+ BST_Recursvie(root , 90));
        System.out.println("for element 8 int BST itrativel "+ BST_Iteratively(root,9));
    }
}
