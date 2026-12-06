public class PatientPriority
        implements Comparable<PatientPriority> {

    private String name;
    private int priority;

    public PatientPriority(
            String name,
            int priority) {

        this.name = name;
        this.priority = priority;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public int compareTo(
            PatientPriority other) {

        return Integer.compare(
                this.priority,
                other.priority
        );
    }

    @Override
    public String toString() {

        return "Patient: "
                + name
                + " | Priority: "
                + priority;
    }
}
