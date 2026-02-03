
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Binary_tree_question {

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

    public static Pair<Boolean, Integer> is_SumTreeFast(Node root) {
        if (root == null) {
            Pair<Boolean, Integer> p = new Pair(true, 0);
            return p;
        }
        if (root.left == null && root.right == null) {
            Pair<Boolean, Integer> p = new Pair<>(true, root.data);
            return p;
        }
        Pair<Boolean, Integer> leftAns = is_SumTreeFast(root.left);
        Pair<Boolean, Integer> rightAns = is_SumTreeFast(root.right);
        boolean left = leftAns.first;
        boolean right = rightAns.first;
        boolean condmn = root.data == leftAns.second + rightAns.second;
        Pair<Boolean, Integer> ans = new Pair<>();
        if (left && right && condmn) {
            ans.first = true;
            ans.second = root.data + leftAns.second + rightAns.second;

        } else {
            ans.first = false;
        }
        return ans;

    }

    public static Boolean Sum_of_tree(Node root) {
        return is_SumTreeFast(root).first;

    }

    public static int Height_of_the_tree(Node root) throws StackOverflowError {
        if (root == null) {
            return 0;
        }
        int left = Height_of_the_tree(root.left);
        int right = Height_of_the_tree(root.right);

        int ans = Math.max(left, right) + 1;
        return ans;
    }

    public static int Width_of_tree_1(Node root) {
        if (root == null) {
            return 0;
        }
        int left = Width_of_tree_1(root.left);
        int right = Width_of_tree_1(root.right);
        int ans = Height_of_the_tree(root.left) + Height_of_the_tree(root.right) + 1;
        return Math.max(left, Math.max(right, ans));
    }

    public static Pair<Integer, Integer> Width_of_the_tree_2(Node root) {
        if (root == null) {
            Pair<Integer, Integer> p = new Pair<>(0, 0);
            return p;
        }

        Pair<Integer, Integer> left = Width_of_the_tree_2(root.left);
        Pair<Integer, Integer> right = Width_of_the_tree_2(root.right);
        int op1 = left.first;
        int op2 = right.first;
        int op3 = left.second + right.second + 1;

        Pair<Integer, Integer> ans = new Pair<>();
        ans.first = Math.max(op1, Math.max(op2, op3));
        ans.second = Math.max(left.second, right.second) + 1;
        return ans;
    }

    public static int Width_2(Node root) {
        return Width_of_the_tree_2(root).first;
    }

    public static boolean Check_Tree_Balanced(Node root) {
        if (root == null) {
            return true;
        }

        boolean left = Check_Tree_Balanced(root.left);
        boolean right = Check_Tree_Balanced(root.right);

        boolean diff = Math.abs(Height_of_the_tree(root.left) - Height_of_the_tree(root.right)) <= 1;

        if (left && right && diff) {
            return true;
        } else {
            return true;
        }
    }

    public static Boolean isIdentical(Node root1, Node root2) {
        if (root1 == null && root2 == null) {
            return true;
        }
        if (root1 != null && root2 == null) {
            return false;
        }
        if (root1 == null && root2 != null) {
            return false;
        }

        boolean left = isIdentical(root1.left, root2.left);
        boolean right = isIdentical(root1.right, root2.right);
        boolean diff = root1.data == root2.data;
        if (left && right && diff) {
            return true;
        } else {
            return false;
        }

    }

    public static Node Build_tree(Scanner sc) {

        System.out.println("enter the data of Node ");
        int n = sc.nextInt();
        if (n == -1) {
            return null;
        }

        Node root = new Node(n);
        System.out.println("enter the data in left node");
        root.left = Build_tree(sc);
        System.out.println("enter the data in right node");
        root.right = Build_tree(sc);

        return root;
    }

    public static void Traversal_of_Tree(Node root) {
        if (root == null) {
            return;
        }
        Queue<Node> Q = new LinkedList<>();
        Q.add(root);
        Q.add(null);
        while (!Q.isEmpty()) {
            Node temp = Q.poll();
            if (temp == null) {
                System.out.println();
                if (!Q.isEmpty()) {
                    Q.add(null);
                }
            } else {
                System.out.print(temp.data + " ");
                if (temp.left != null) {
                    Q.add(temp.left);
                }
                if (temp.right != null) {
                    Q.add(temp.right);
                }
            }
        }
    }

    public static void main(String[] args) throws StackOverflowError {
        Scanner sc = new Scanner(System.in);
        Node root = null;
        Node root1 = null;
        root = Build_tree(sc);
        // root1 = Build_tree(sc);
        Traversal_of_Tree(root);
        System.out.println("height of the tree is " + Height_of_the_tree(root));
        System.out.println("1 method of getting hight of tree " + Width_of_tree_1(root));
        System.out.println("2 method of getting hight of tree " + Width_2(root));
        System.out.println("check thre is balcnced or not = " + Check_Tree_Balanced(root));
        // System.out.println("Your tree is identical for " + isIdentical(root,root1));
        System.out.println("Sum of the both side tree if is  eqval to root node " + Sum_of_tree(root));

    }

}
/*

 */