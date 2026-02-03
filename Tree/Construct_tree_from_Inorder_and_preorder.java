


import java.util.LinkedList;
import java.util.Queue;

public class Construct_tree_from_Inorder_and_preorder {
    static int findPosition(int in[], int element, int n) {
        for (int i = 0; i < n; i++) {
            if (in[i] == element) {
                return i;
            }
        }
        return -1;
    }

    static Node solve(int In[], int Pre[], int[] index, int InorderStart, int InorderEnd, int n) {
        if (index[0] >= n || InorderStart > InorderEnd) {
            return null;
        }
        int element = Pre[index[0]++];
        Node root = new Node(element);
        int pos = findPosition(In, element, n);
        root.left = solve(In, Pre, index, InorderStart, pos - 1, n);
        root.right = solve(In, Pre, index, pos + 1, InorderEnd, n);
        return root;
    }

    public static void Traversal_of_tree(Node root) {
        if (root == null) {
            return;
        }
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
        int[] InOrder = {3, 1, 4, 0, 5, 2};
        int[] PreOrder = {0, 1, 3, 4, 2, 5};
        int n = InOrder.length;
        int[] preOrderIndex = {0};
        Node ans = solve(InOrder, PreOrder, preOrderIndex, 0, n - 1, n);
        Traversal_of_tree(ans);
    }
}

