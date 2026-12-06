import java.util.Arrays;

public class ShortestPath {

    // Dijkstra's algorithm
    public static void dijkstra(int[][] graph, int start) {

        int vertices = graph.length;

        int[] distance = new int[vertices];
        boolean[] visited = new boolean[vertices];

        Arrays.fill(distance, Integer.MAX_VALUE);

        distance[start] = 0;

        for (int count = 0; count < vertices - 1; count++) {

            int current = findMinimumDistance(
                    distance,
                    visited
            );

            if (current == -1) {
                break;
            }

            visited[current] = true;

            for (int next = 0; next < vertices; next++) {

                if (!visited[next]
                        && graph[current][next] != 0
                        && distance[current] != Integer.MAX_VALUE
                        && distance[current] + graph[current][next]
                        < distance[next]) {

                    distance[next] =
                            distance[current]
                            + graph[current][next];
                }
            }
        }

        System.out.println("\n--- Dijkstra's Algorithm ---");

        for (int i = 0; i < vertices; i++) {

            System.out.println(
                    "Distance from A to "
                    + (char) ('A' + i)
                    + " = "
                    + distance[i]
            );
        }
    }

    // Find the unvisited vertex with the smallest distance
    private static int findMinimumDistance(
            int[] distance,
            boolean[] visited) {

        int minimum = Integer.MAX_VALUE;
        int minimumIndex = -1;

        for (int i = 0; i < distance.length; i++) {

            if (!visited[i] && distance[i] < minimum) {

                minimum = distance[i];
                minimumIndex = i;
            }
        }

        return minimumIndex;
    }

    // Bellman-Ford algorithm
    public static void bellmanFord(
            int[][] edges,
            int vertices,
            int start) {

        int[] distance = new int[vertices];

        Arrays.fill(
                distance,
                Integer.MAX_VALUE
        );

        distance[start] = 0;

        // Relax all edges V-1 times
        for (int i = 1; i <= vertices - 1; i++) {

            for (int[] edge : edges) {

                int source = edge[0];
                int destination = edge[1];
                int weight = edge[2];

                if (distance[source] != Integer.MAX_VALUE
                        && distance[source] + weight
                        < distance[destination]) {

                    distance[destination] =
                            distance[source] + weight;
                }
            }
        }

        System.out.println("\n--- Bellman-Ford Algorithm ---");

        for (int i = 0; i < vertices; i++) {

            System.out.println(
                    "Distance from A to "
                    + (char) ('A' + i)
                    + " = "
                    + distance[i]
            );
        }
    }
}
