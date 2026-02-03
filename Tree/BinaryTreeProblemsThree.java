import java.util.LinkedList;
import java.util.Scanner;
import java.util.Queue;
import java.lang.Math;
import java.util.Vector;

public class BinaryTreeProblemsThree {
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
                public static int[] solve(Node root, int len, int sum, int[] maxInfo) {
        if (root == null) {
            if (len >= maxInfo[0]) {
                maxInfo[0] = len;
                maxInfo[1] = sum;
            } else if (len == maxInfo[0]) {
                maxInfo[1] = Math.max(maxInfo[1], sum);
            }
            return maxInfo;
        }
        sum += root.data;
        maxInfo = solve(root.left, len + 1, sum, maxInfo);
        maxInfo = solve(root.right, len + 1, sum, maxInfo);
        return maxInfo;
    }

    public static int Find_longest_bloodline_sum(Node root) {
        int[] maxInfo = new int[] {0, 0};
        solve(root, 0, 0, maxInfo);
        return maxInfo[1];
    }

 public static Node Lowest_Common_Ancestor(Node root,int n1 , int n2)
 {
     if(root == null)
     {
         return null;
     }
     if(root.data == n1 || root.data == n2)
     {
         return root;
     }

     Node left = Lowest_Common_Ancestor(root.left,n1,n2);
     Node right = Lowest_Common_Ancestor(root.right,n1,n2);

     if(left != null && right != null)
     {
         return root;
     }
     else if( left != null && right ==null)
     {
         return left;
     } else if (left == null && right != null) {

         return right;
     }
     else
     {
         return null;
     }


 }

    public static void sum(Node root, int k, Vector<Integer> paths, int[] count) {
        if (root == null) {
            int size = paths.size();
            int s = 0;
            for (int i = 0; i < size; i++) {
                s += paths.get(i);
                if (s == k) {
                    count[0]++;
                }
            }
            return;
        }
        paths.add(root.data);
        sum(root.left, k, paths, count);
        sum(root.right, k, paths, count);
        paths.remove(paths.size() - 1);
    }

    public static Integer Kth_sum_paths(Node root, int k) {
        Vector<Integer> vec = new Vector<>();
        int[] count = new int[1];
        sum(root, k, vec, count);
        return count[0];
    }
 public static Node Ancesotor(Node root , int[] k , int node )
 {
     if(root == null)
     {
         return null;
     }
     if(root.data == node)
     {
         return root;
     }

     Node left = Ancesotor(root.left,k,node);
     Node right = Ancesotor(root.right,k,node);

     if(left != null && right ==null)
     {
         k[0]--;
         if(k[0]<=0)
         {
         k[0] =Integer.MAX_VALUE;
         return root;
         }
         return left;
     }
     if(left == null && right !=null)
     {
         k[0]--;
         if(k[0]<=0)
         {
             k[0] =Integer.MAX_VALUE;
             return root;
         }
         return right;
     }
     return null;

 }

    public static Integer Kth_Lowest_Ancestor(Node root , int k,int Node)
    {
        int[] arr = new int[1];
        arr[0] = k;
        return Ancesotor(root,arr,Node).data;
    }
    public static Pair<Integer,Integer> Maximum_sum(Node root)
    {
        if(root == null)
        {
            Pair<Integer,Integer> P = new Pair<>(0,0);
            return P;
        }
        Pair<Integer,Integer> left = Maximum_sum(root.left);
        Pair<Integer,Integer> right = Maximum_sum(root.right);

        Pair<Integer,Integer> Res = new Pair<>();

        Res.first = root.data + left.second + right.second;
        Res.second = Math.max(left.first,left.second) + Math.max(right.second , right.first);
        return Res;
    }

    public static Node Build_tree(Scanner sc) {
        System.out.println("enter the node data");
        int n = sc.nextInt();
        if (n == -1) {
            return null;
        }
        Node root = new Node(n);
        System.out.println("Enter the left Node data");
        root.left = Build_tree(sc);
        System.out.println("Enter the right Node data");
        root.right = Build_tree(sc);
        return root;
    }

    public static void Level_order_traversal(Node root) {
        Queue<Node> Q = new LinkedList<>();
        Q.add(root);
        Q.add(null);
        while (!Q.isEmpty()) {
            Node front = Q.poll();
            if (front == null) {
                System.out.println();
                if (!Q.isEmpty()) {
                    Q.add(null);
                }
            } else {
                System.out.print(" " + front.data);
                if (front.left != null) {
                    Q.add(front.left);
                }
                if (front.right != null) {
                    Q.add(front.right);
                }
            }
        }
    }


    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

         Node root = null;
         root = Build_tree(sc);
         Level_order_traversal(root);
        System.out.println("Longest Bloodline Sum" + Find_longest_bloodline_sum(root));
        System.out.println("Loweat comman anceator" + Lowest_Common_Ancestor(root,2,3).data);
        System.out.println("Kth sum of paths in tree" + Kth_sum_paths(root,3));
        System.out.println("Kth Lowest Ancestor" + Kth_Lowest_Ancestor(root,1,2));
        System.out.println("sum of single Insdujcement" +  Math.max(Maximum_sum(root).first , Maximum_sum(root).second));

    }
}
