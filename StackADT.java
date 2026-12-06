import java.util.ArrayList;

public class StackADT {

    private ArrayList<Patient> stack;

    public StackADT() {
        stack = new ArrayList<>();
    }

    // Add a patient to the top of the stack
    public void push(Patient patient) {
        stack.add(patient);
    }

    // Remove and return the newest patient
    public Patient pop() {

        if (stack.isEmpty()) {
            return null;
        }

        return stack.remove(stack.size() - 1);
    }

    // View the newest patient without removing them
    public Patient peek() {

        if (stack.isEmpty()) {
            return null;
        }

        return stack.get(stack.size() - 1);
    }

    // Check whether the stack is empty
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    // Return number of patients in the stack
    public int size() {
        return stack.size();
    }

    // Display patients from newest to oldest
    public void displayNewestToOldest() {

        if (stack.isEmpty()) {
            System.out.println("No patients stored.");
            return;
        }

        System.out.println("\nPatients from Newest to Oldest:");

        for (int i = stack.size() - 1; i >= 0; i--) {
            System.out.println(stack.get(i).getName());
        }
    }
}

