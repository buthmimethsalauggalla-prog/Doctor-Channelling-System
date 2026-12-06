import java.util.ArrayList;

public class Graph {

    private int vertices;
    private ArrayList<ArrayList<Integer>> adjacencyList;

    public Graph(int vertices) {

        this.vertices = vertices;

        adjacencyList =
                new ArrayList<>();

        for (int i = 0; i < vertices; i++) {

            adjacencyList.add(
                    new ArrayList<>()
            );
        }
    }

    // Add an undirected edge
    public void addEdge(
            int source,
            int destination) {

        adjacencyList
                .get(source)
                .add(destination);

        adjacencyList
                .get(destination)
                .add(source);
    }

    // Display graph
    public void displayGraph() {

        System.out.println(
                "\n--- Graph Representation ---"
        );

        for (int i = 0; i < vertices; i++) {

            System.out.print(
                    (char) ('A' + i)
                    + " -> "
            );

            for (int connected :
                    adjacencyList.get(i)) {

                System.out.print(
                        (char) ('A' + connected)
                        + " "
                );
            }

            System.out.println();
        }
    }
}
