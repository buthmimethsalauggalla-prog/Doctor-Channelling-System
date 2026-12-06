import java.util.PriorityQueue;

public class PriorityPatientQueue {

    private PriorityQueue<PatientPriority> queue;

    public PriorityPatientQueue() {
        queue = new PriorityQueue<>();
    }

    // Add patient according to priority
    public void addPatient(
            String name,
            int priority) {

        PatientPriority patient =
                new PatientPriority(name, priority);

        queue.add(patient);

        System.out.println(
                "Patient added successfully."
        );
    }

    // Remove highest-priority patient
    public void servePatient() {

        if (queue.isEmpty()) {

            System.out.println(
                    "No patients in priority queue."
            );

            return;
        }

        PatientPriority patient =
                queue.poll();

        System.out.println(
                "Serving patient: "
                + patient.getName()
        );
    }

    // Display queue
    public void displayQueue() {

        if (queue.isEmpty()) {

            System.out.println(
                    "Priority queue is empty."
            );

            return;
        }

        System.out.println(
                "\n--- Priority Patient Queue ---"
        );

        for (PatientPriority patient : queue) {

            System.out.println(
                    patient
            );
        }
    }
}
