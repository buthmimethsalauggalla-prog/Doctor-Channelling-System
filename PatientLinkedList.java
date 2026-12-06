public class PatientLinkedList {

    // Node class
    private static class Node {

        Patient patient;
        Node next;

        Node(Patient patient) {
            this.patient = patient;
            this.next = null;
        }
    }

    private Node head;

    // Add patient to the end
    public void addPatient(Patient patient) {

        Node newNode = new Node(patient);

        if (head == null) {

            head = newNode;
            return;
        }

        Node current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    // Remove patient using mobile number
    public boolean removePatient(String mobileNumber) {

        if (head == null) {
            return false;
        }

        if (head.patient
                .getMobileNumber()
                .equals(mobileNumber)) {

            head = head.next;
            return true;
        }

        Node current = head;

        while (current.next != null) {

            if (current.next.patient
                    .getMobileNumber()
                    .equals(mobileNumber)) {

                current.next = current.next.next;
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // Display linked list
    public void displayPatients() {

        System.out.println(
                "\n--- Patient Linked List ---"
        );

        if (head == null) {

            System.out.println(
                    "Linked list is empty."
            );

            return;
        }

        Node current = head;

        while (current != null) {

            System.out.println(
                    current.patient
            );

            current = current.next;
        }
    }
}