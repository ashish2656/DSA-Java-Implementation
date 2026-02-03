import java.util.LinkedList;
import java.util.Queue;

public class BST_Question_one {
    static class Pair<F, S> {
        F first;
        S second;

        Pair() {
        }

        public Pair(F first, S second) {
            this.first = first;
            this.second = second;
        }

        @Override
        public String toString() {
            return "(" + first + ", " + second + ")";
        }

    }
    public static Node LCABst(Node root , Node p , Node q)
    {
        while(root != null)
        {
            if(root.data < p.data && root.data < q.data)
            {
                root = root.right;
            }
            else if(root.data>p.data && root.data > q.data)
            {
                root = root.left;
            }
            else
            {
                return root;
            }
        }
        return root;
    }

    public static Pair<Integer,Integer> Predecessor_Successor(Node root,int key)
    {
            Node temp = root;
            int pred = -1;
            int succ = -1;

            while(temp.data!= key)
            {
                if(root.data > key)
                {
                    succ= root.data;
                    temp = temp.left;
                }
                else
                {
                    pred = root.data;
                    temp = temp.right;
                }
            }
     Node leftTree = temp.left;
            while(leftTree != null)
            {
                pred = leftTree.data;
                leftTree = leftTree.right;
            }
        Node rightTree = temp.right;
        while(rightTree != null)
        {
            pred = rightTree.data;
            rightTree = rightTree.left;
        }
        Pair<Integer,Integer> P = new Pair<>(pred,succ);
        return  P;
    }
    public static Integer Kth_smallest_element(Node root,int[] i , int k)
    {
        if(root == null)
        {
            return -1;
        }

        int left = Kth_smallest_element(root.left , i , k);
        if(left != -1)
        {
            return left;
        }
        i[0]++;
        if(i[0]==k)
        {
            return root.data;
        }
        return Kth_smallest_element(root.right,i,k);
    }

    public static Boolean Validate_Tree(Node root , int max , int min)
    {
        if(root==null)
        {
            return true;
        }

        if(root.data < max && root.data > min)
        {
            boolean left = Validate_Tree(root.left ,  root.data , min);
            boolean right = Validate_Tree(root.right,max,root.data);
            return left && right;
        }
        else {
            return false;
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
        int[] arr = {10,8,21,7,27,5,4,3,-1};
        Node root = null;
        int arr1[] = {0};
        root= insert_At_Binary_serch_tree(root,arr);
        System.out.println("your tree is binary serch tree for " + Validate_Tree(root,Integer.MAX_VALUE,Integer.MIN_VALUE));
        System.out.println("Kth smallest element " + Kth_smallest_element(root , arr1,3));
        System.out.println("Here is your predessero and successor" + Predecessor_Successor(root,8));
        System.out.println("Here is your Lca of the tree" + LCABst(root,root.left,root.right).data);
    }

}
