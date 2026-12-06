import java.util.ArrayList;

public class DFS {

    public static void traverse(
            ArrayList<ArrayList<Integer>> graph,
            int start) {

        boolean[] visited =
                new boolean[graph.size()];

        System.out.println(
                "\n--- Depth-First Search ---"
        );

        dfs(
                graph,
                start,
                visited
        );

        System.out.println();
    }

    private static void dfs(
            ArrayList<ArrayList<Integer>> graph,
            int current,
            boolean[] visited) {

        visited[current] = true;

        System.out.print(
                (char) ('A' + current)
                + " "
        );

        for (int neighbour :
                graph.get(current)) {

            if (!visited[neighbour]) {

                dfs(
                        graph,
                        neighbour,
                        visited
                );
            }
        }
    }
}
