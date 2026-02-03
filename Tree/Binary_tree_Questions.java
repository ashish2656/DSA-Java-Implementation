import java.util.*;

public class Binary_tree_Questions {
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

    public static void Traverse_left(Node root, Vector<Integer> ans) {
        if (root == null || root.left == null && root.right == null) {
            return;
        }
        ans.add(root.data);
        if (root.left != null) {
            Traverse_left(root.left, ans);
        } else {
            Traverse_left(root.right, ans);
        }
    }

    public static void Traversal_leaf_nodes(Node root, Vector<Integer> ans) {
        if (root == null) {
            return;
        }
        if (root.left == null && root.right == null) {
            ans.add(root.data);
        }
        Traversal_leaf_nodes(root.left, ans);
        Traversal_leaf_nodes(root.right, ans);
    }

    public static void Traversal_of_right(Node root, Vector<Integer> ans) {
        if (root == null || root.left == null && root.right == null) {
            return;
        }

        if (root.right != null) {
            Traversal_of_right(root.right, ans);
        } else {
            Traversal_of_right(root.left, ans);
        }
        ans.add(root.data);
    }

    public static Vector<Integer> Boumdry_of_tree(Node root) {
        Vector<Integer> ans = new Vector<>();
        ans.add(root.data);
        Traverse_left(root.left, ans);
        Traversal_leaf_nodes(root.left, ans);
        Traversal_leaf_nodes(root.right, ans);
        Traversal_of_right(root.right, ans);
        return ans;
    }

    public static Vector<Integer> ZigZaagTraversal(Node root) {
        if (root == null) {
            return null;
        }
        Vector<Integer> result = new Vector<>();
        Queue<Node> Q = new LinkedList<>();
        Q.add(root);
        boolean leftToRight = true;
        while (!Q.isEmpty()) {
            Vector<Integer> Ans = new Vector<>();
            int size = Q.size();

            for (int i = 0; i < size; i++) {
                Node frontnode = Q.poll();
                if (leftToRight) {
                    Ans.add(frontnode.data);
                } else {
                    Ans.add(0, frontnode.data);
                }
                if (frontnode.left != null) {
                    Q.add(frontnode.left);
                }
                if (frontnode.right != null) {
                    Q.add(frontnode.right);
                }
            }

            result.addAll(Ans);
            leftToRight = !leftToRight; // Toggle the direction
        }
        return result;
    }

    public static Vector<Integer> Vertical_Order(Node root) {
        Map<Integer, Map<Integer, Vector<Integer>>> nodes = new HashMap<>();
        Queue<Pair<Node, Pair<Integer, Integer>>> Q = new LinkedList<>();
        Vector<Integer> ans = new Vector<>();

        if (root == null) {
            return null;
        }

        Q.add(new Pair(root, new Pair(0, 0)));

        while (!Q.isEmpty()) {
            Pair<Node, Pair<Integer, Integer>> temp = Q.poll();
            Node FrontNode = temp.first;
            int hd = temp.second.first;
            int lvl = temp.second.second;

            if (!nodes.containsKey(hd)) {
                nodes.put(hd, new HashMap<>());
            }
            if (!nodes.get(hd).containsKey(lvl)) {
                nodes.get(hd).put(lvl, new Vector<>());
            }
            nodes.get(hd).get(lvl).add(FrontNode.data);

            if (FrontNode.left != null) {
                Q.add(new Pair(FrontNode.left, new Pair(hd - 1, lvl + 1)));
            }
            if (FrontNode.right != null) {
                Q.add(new Pair(FrontNode.right, new Pair(hd + 1, lvl + 1)));
            }
        }

        for (Integer i : nodes.keySet()) {
            for (Integer j : nodes.get(i).keySet()) {
                for (Integer k : nodes.get(i).get(j)) {
                    ans.add(k);
                }
            }
        }
        return ans;
    }

    public static  void solve( Node root , Vector<Integer> ans , int lvl)
    {
        if(root == null)
        {
            return ;
        }

        if(lvl == ans.size())
        {
            ans.add(root.data);
        }
        solve(root.left , ans , lvl+1);
        solve(root.right, ans , lvl+1);
    }
    public static  void solve1( Node root , Vector<Integer> ans , int lvl)
    {
        if(root == null)
        {
            return ;
        }

        if(lvl == ans.size())
        {
            ans.add(root.data);
        }
        solve1(root.right , ans , lvl+1);
        solve1(root.left, ans , lvl+1);
    }

    public static Node Build_Tree(Scanner sc) {
        System.out.println("enter the Node data");
        int n = sc.nextInt();
        if (n == -1) {
            return null;
        }
        Node root = new Node(n);
        System.out.println("enter the left node data");
        root.left = Build_Tree(sc);
        System.out.println("enter the data of right node");
        root.right = Build_Tree(sc);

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
                System.out.print(front.data);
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
        Vector<Integer> vec = new Vector<>();
          Vector<Integer> vec1 = new Vector<>();
        Node root = null;
        Scanner sc = new Scanner(System.in);
        root = Build_Tree(sc);
        Traversal_of_tree(root);
        System.out.println("Zigzag Way of printing tree" + ZigZaagTraversal(root));
        System.out.println("Boundary of the tree" + Boumdry_of_tree(root));
        System.out.println("Vetical Nodes printing method" + Vertical_Order(root));
        System.out.println("Bottom View");
        solve(root,vec,0);
        System.out.println("Left Side view of the tree" + vec);
        solve1(root,vec1,0);
        System.out.println("Right side view of the tree" + vec1);
    }


}
