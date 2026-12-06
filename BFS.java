import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BFS {

    public static void traverse(
            ArrayList<ArrayList<Integer>> graph,
            int start) {

        boolean[] visited =
                new boolean[graph.size()];

        Queue<Integer> queue =
                new LinkedList<>();

        visited[start] = true;

        queue.add(start);

        System.out.println(
                "\n--- Breadth-First Search ---"
        );

        while (!queue.isEmpty()) {

            int current = queue.poll();

            System.out.print(
                    (char) ('A' + current)
                    + " "
            );

            for (int neighbour :
                    graph.get(current)) {

                if (!visited[neighbour]) {

                    visited[neighbour] = true;

                    queue.add(neighbour);
                }
            }
        }

        System.out.println();
    }
}