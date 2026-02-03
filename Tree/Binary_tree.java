import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Binary_tree {

    public static class Node {
        int data;
        Node left, right;

        public Node(int item) {
            data = item;
            left = right = null;
        }
    }

    // Method to build the binary tree
    public static Node buildTree(Scanner sc) {
        System.out.println("Enter the data (-1 for no node):");
        int n = sc.nextInt();
        if (n == -1) {
            return null;
        }
        Node root = new Node(n);
        System.out.println("Enter data for left node:");
        root.left = buildTree(sc);
        System.out.println("Enter data for right node:");
        root.right = buildTree(sc);
        return root;
    }

    // Method to perform level-order traversal
    public static void levelOrderTraversal(Node root) {
        if (root == null) {
            return;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        queue.add(null); // Marker for the end of the current level

        while (!queue.isEmpty()) {
            Node node = queue.poll();

            if (node == null) {
                System.out.println(); // End of the current level
                if (!queue.isEmpty()) {
                    queue.add(null); // Marker for the next level
                }
            } else {
                System.out.print(node.data + " ");
                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }
        }
    }

    public static void inorder_traversal(Node root)
    {
        if(root == null)
        {
            return;
        }

        inorder_traversal(root.left);
        System.out.println(root.data);
        inorder_traversal(root.right);
    }

    public static void post_order(Node root)
    {
        if(root == null)
        {
            return;
        }

        post_order(root.right);
        System.out.println(root.data);
        post_order(root.left);

    }

    public static void pre_order(Node root)
    {
        if(root == null)
        {
            return ;
        }

     
        pre_order(root.left);
        pre_order(root.right);
        System.out.println(root.data);
    }
    public static Node level_of_ordrr_input(Node root)
     {
         Queue<Node> Q = new LinkedList<>();
         Scanner sc = new Scanner(System.in);
        System.out.println("enter the the data from root node");
        int n = sc.nextInt();
         root = new Node(n);
         Q.add(root);

         while(Q.isEmpty() != true)
         {    Node temp = Q.poll();
             System.out.println("enter the data of left Node " + temp.data);
             int LeftData = sc.nextInt();
             if(LeftData != -1)
             {
                 temp.left = new Node(LeftData);
                 Q.add(temp.left);
             }
             System.out.println("enter the data of right Node " + temp.data);
             int RightData = sc.nextInt();
             if(RightData != -1)
             {
                 temp.right = new Node(RightData);
                 Q.add(temp.right);
             }

         }
  return root;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       Node Root = null;
       Root = level_of_ordrr_input(Root);
       levelOrderTraversal(Root);





        // Node root = buildTree(sc);
        //sc.close(); // Close Scanner to prevent resource leak



//        levelOrderTraversal(root);
//        System.out.println("inorder");
//        inorder_traversal(root);
//        System.out.println("postorder");
//        post_order(root);
//        System.out.println("preorder");
//        pre_order(root);

    }
}
