import java.util.LinkedList;
import java.util.Queue;

public class PatientQueue {

    private Queue<Patient> waitingPatients;

    public PatientQueue() {
        waitingPatients = new LinkedList<>();
    }

    // Add a patient to the waiting list
    public void enqueue(Patient patient) {

        waitingPatients.add(patient);

        System.out.println(
                patient.getName() +
                " has been added to the waiting list."
        );
    }

    // Remove and return the first patient
    public Patient dequeue() {

        if (waitingPatients.isEmpty()) {
            return null;
        }

        return waitingPatients.poll();
    }

    // View the first patient without removing them
    public Patient peek() {

        if (waitingPatients.isEmpty()) {
            return null;
        }

        return waitingPatients.peek();
    }

    // Check whether the queue is empty
    public boolean isEmpty() {

        return waitingPatients.isEmpty();
    }

    // Return number of patients waiting
    public int size() {

        return waitingPatients.size();
    }

    // Display all waiting patients
    public void displayQueue() {

        if (waitingPatients.isEmpty()) {

            System.out.println(
                    "No patients are currently waiting."
            );

            return;
        }

        System.out.println("\nWaiting Patients:");

        for (Patient patient : waitingPatients) {

            System.out.println(
                    "- " + patient.getName()
            );
        }
    }
}