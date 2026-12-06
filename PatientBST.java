public class PatientBST {

    private class Node {

        String name;
        Node left;
        Node right;

        Node(String name) {
            this.name = name;
        }
    }

    private Node root;

    // Insert a patient name
    public void insert(String name) {

        root = insertRecursive(root, name);
    }

    private Node insertRecursive(
            Node current,
            String name) {

        if (current == null) {
            return new Node(name);
        }

        if (name.compareToIgnoreCase(
                current.name) < 0) {

            current.left =
                    insertRecursive(
                            current.left,
                            name
                    );

        } else if (name.compareToIgnoreCase(
                current.name) > 0) {

            current.right =
                    insertRecursive(
                            current.right,
                            name
                    );
        }

        return current;
    }

    // Search for a patient
    public boolean search(String name) {

        return searchRecursive(
                root,
                name
        );
    }

    private boolean searchRecursive(
            Node current,
            String name) {

        if (current == null) {
            return false;
        }

        if (name.equalsIgnoreCase(
                current.name)) {

            return true;
        }

        if (name.compareToIgnoreCase(
                current.name) < 0) {

            return searchRecursive(
                    current.left,
                    name
            );

        } else {

            return searchRecursive(
                    current.right,
                    name
            );
        }
    }

    // In-order traversal
    public void displayInOrder() {

        System.out.println(
                "\n--- BST In-Order Traversal ---"
        );

        inOrder(root);

        System.out.println();
    }

    private void inOrder(Node current) {

        if (current != null) {

            inOrder(current.left);

            System.out.print(
                    current.name + " | "
            );

            inOrder(current.right);
        }
    }
}
