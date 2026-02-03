



import java.util.*;

class Rat {
    public static boolean issafe(int x, int y, int n, Vector<Vector<Integer>> visited, Vector<Vector<Integer>> m) {
        return (x >= 0 && x < n && y >= 0 && y < n && visited.get(x).get(y) == 0 && m.get(x).get(y) == 1);
    }

    public static void solve(Vector<Vector<Integer>> m, int n, Vector<String> ans, int x, int y, Vector<Vector<Integer>> visited, String path) {
        if (x == n - 1 && y == n - 1) {
            ans.add(path);
            return;
        }

        visited.get(x).set(y, 1);

        // Move Down
        if (issafe(x + 1, y, n, visited, m)) {
            solve(m, n, ans, x + 1, y, visited, path + 'D');
        }

        // Move Left
        if (issafe(x, y - 1, n, visited, m)) {
            solve(m, n, ans, x, y - 1, visited, path + 'L');
        }

        // Move Right
        if (issafe(x, y + 1, n, visited, m)) {
            solve(m, n, ans, x, y + 1, visited, path + 'R');
        }

        // Move Up
        if (issafe(x - 1, y, n, visited, m)) {
            solve(m, n, ans, x - 1, y, visited, path + 'U');
        }

        visited.get(x).set(y, 0); // Backtrack
    }

    public static Vector<String> findpath(Vector<Vector<Integer>> Maze, int row, int col) {
        Vector<String> ans = new Vector<>();

        if (Maze == null || Maze.size() == 0 || Maze.get(0).get(0) == 0 || Maze.get(row - 1).get(col - 1) == 0) {
            Vector<String> emptyAns = new Vector<>();
            return emptyAns;
        }

        int srcx = 0;
        int srcy = 0;
        Vector<Vector<Integer>> visited = new Vector<>();

        for (int i = 0; i < row; i++) {
            Vector<Integer> r = new Vector<>();
            for (int j = 0; j < col; j++) {
                r.add(0);
            }
            visited.add(r);
        }

        solve(Maze, row, ans, srcx, srcy, visited, "");

        Collections.sort(ans); // Sort the paths

        return ans;
    }
}

public class Eighteen_Rat_in_maze {
    public static void main(String[] args) {
        int row = 5;
        int col = 5;

        // Define the maze statically
        Vector<Vector<Integer>> Maze = new Vector<>();
        Maze.add(new Vector<>(Arrays.asList(1, 0, 1, 1, 1)));
        Maze.add(new Vector<>(Arrays.asList(1, 0, 1, 0, 1)));
        Maze.add(new Vector<>(Arrays.asList(1, 0, 1, 0, 1)));
        Maze.add(new Vector<>(Arrays.asList(1, 0, 1, 0, 1)));
        Maze.add(new Vector<>(Arrays.asList(1, 1, 1, 0, 1)));

        System.out.println("Maze input:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(Maze.get(i).get(j) + " ");
            }
            System.out.println();
        }

        Vector<String> paths = Rat.findpath(Maze, row, col);
        System.out.println("All possible paths:");
        for (String path : paths) {
            System.out.println(path);
        }
    }
}


