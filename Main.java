import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // Lists for storing patients, doctors and appointments
    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Doctor> doctors = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();

    // Queue for patients waiting for an appointment
    static PatientQueue waitingQueue = new PatientQueue();
    static StackADT patientStack = new StackADT();
    static PriorityPatientQueue priorityQueue =
        new PriorityPatientQueue();
    static PatientLinkedList patientLinkedList =
        new PatientLinkedList();
    static Graph locationGraph =
        new Graph(4);
    static PatientBST patientBST =
        new PatientBST();

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Add sample data
        addSampleData();

        boolean running = true;

        while (running) {

            displayMenu();

            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    registerPatient();
                    break;

                case "2":
                    registerDoctor();
                    break;

                case "3":
                    displayDoctors();
                    break;

                case "4":
                    bookAppointment();
                    break;

                case "5":
                    cancelAppointment();
                    break;

                case "6":
                    displayAppointments();
                    break;

                case "7":
                    waitingQueue.displayQueue();
                    break;

                case "8":
                    displayPatientsNewestToOldest();
                    break;
                
                case "9":
                    addToWaitingList();
                    break;
                
                case "10":
                    searchAppointment();
                    break;
                
                case "11":
                    runShortestPath();
                    break;
                
                case "12":
                    testSearchingSorting();
                    break;
                
                case "13":
                    testPriorityQueue();
                    break;
                
                case "14":
                    testLinkedList();
                    break;
                
                case "15":
                    testGraph();
                    break;

                case "16":
                    testGraphTraversal();
                    break;

                case "17":
                    testBST();
                    break;

                case "18":
                    AlgorithmPerformance.testPerformance();
                    break;

                case "19":
                    System.out.println(
            "Thank you for using the Doctor Channelling System."
    );
    running = false;
    break;

                default:
                    System.out.println(
                            "Invalid choice. Please try again."
                    );
            }
        }

        scanner.close();
    }

    // Display the main menu
    public static void displayMenu() {

        System.out.println("\n================================");
        System.out.println("   DOCTOR CHANNELLING SYSTEM");
        System.out.println("================================");
        System.out.println("1. Register Patient");
        System.out.println("2. Register Doctor");
        System.out.println("3. View Available Doctors");
        System.out.println("4. Book Appointment");
        System.out.println("5. Cancel Appointment");
        System.out.println("6. View Appointments");
        System.out.println("7. View Waiting List");
        System.out.println("8. View Patients Newest to Oldest");
        System.out.println("9. Add Patient to Waiting List");
        System.out.println("10. Search Appointment");
        System.out.println("11. Run Shortest Path Algorithms");
        System.out.println("12. Test Searching and Sorting");
        System.out.println("13. Test Priority Queue");
        System.out.println("14. Test Linked List");
        System.out.println("15. Test Graph");
        System.out.println("16. Test BFS and DFS");
        System.out.println("17. Test Binary Search Tree");
        System.out.println("18. Test Algorithm Performance");
        System.out.println("19. Exit");
        System.out.println("================================");
    }

    // Register a new patient
    public static void registerPatient() {

        try {

            System.out.println("\n--- Register Patient ---");

            System.out.print("Enter patient name: ");
            String name = scanner.nextLine();

            if (name.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Patient name cannot be empty."
                );
            }

            System.out.print("Enter mobile number: ");
            String mobile = scanner.nextLine();

            System.out.print("Enter email: ");
            String email = scanner.nextLine();

            System.out.print("Enter city: ");
            String city = scanner.nextLine();

            System.out.print("Enter age: ");
            int age = Integer.parseInt(scanner.nextLine());

            if (age <= 0 || age > 120) {
                throw new IllegalArgumentException(
                        "Please enter a valid age between 1 and 120."
                );
            }

            System.out.print("Enter medical history: ");
            String medicalHistory = scanner.nextLine();

            Patient patient = new Patient(
                    name,
                    mobile,
                    email,
                    city,
                    age,
                    medicalHistory
            );

           patients.add(patient);

// Store patient in the stack
patientStack.push(patient);

System.out.println(
        "Patient registered successfully!"
);
        } catch (NumberFormatException e) {

            System.out.println(
                    "Error: Age must be a number."
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    // Register a new doctor
    public static void registerDoctor() {

        try {

            System.out.println("\n--- Register Doctor ---");

            System.out.print("Enter doctor ID: ");
            String doctorId = scanner.nextLine();

            System.out.print("Enter doctor name: ");
            String name = scanner.nextLine();

            System.out.print("Enter specialization: ");
            String specialization = scanner.nextLine();

            System.out.print("Enter available time: ");
            String availableTime = scanner.nextLine();

            System.out.print("Enter consultation fee: ");
            double fee = Double.parseDouble(scanner.nextLine());

            if (fee < 0) {
                throw new IllegalArgumentException(
                        "Consultation fee cannot be negative."
                );
            }

            Doctor doctor = new Doctor(
                    doctorId,
                    name,
                    specialization,
                    availableTime,
                    fee
            );

            doctors.add(doctor);

            System.out.println(
                    "Doctor registered successfully!"
            );

        } catch (NumberFormatException e) {

            System.out.println(
                    "Error: Please enter a valid fee."
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    // Display all doctors
    public static void displayDoctors() {

        System.out.println("\n--- Available Doctors ---");

        if (doctors.isEmpty()) {

            System.out.println(
                    "No doctors are currently registered."
            );

            return;
        }

        for (Doctor doctor : doctors) {
            System.out.println(doctor);
        }
    }

    // Book an appointment
public static void bookAppointment() {

    if (patients.isEmpty() || doctors.isEmpty()) {

        System.out.println(
                "Please register at least one patient and one doctor first."
        );

        return;
    }

    try {

        System.out.println("\n--- Book Appointment ---");

        System.out.print("Enter patient mobile number: ");
        String mobile = scanner.nextLine();

        Patient selectedPatient = findPatient(mobile);

        if (selectedPatient == null) {

            System.out.println("Patient not found.");
            return;
        }

        System.out.print("Enter doctor ID: ");
        String doctorId = scanner.nextLine();

        Doctor selectedDoctor = findDoctor(doctorId);

        if (selectedDoctor == null) {

            System.out.println("Doctor not found.");
            return;
        }

        System.out.print("Enter appointment time: ");
        String appointmentTime = scanner.nextLine();

        // Check whether the selected slot is already booked
        for (Appointment appointment : appointments) {

            if (appointment.getDoctor().getDoctorId().equals(doctorId)
                    && appointment.getAppointmentTime()
                    .equalsIgnoreCase(appointmentTime)) {

                System.out.println(
                        "Sorry, this appointment slot is already booked."
                );

                System.out.print(
                        "Would you like to join the waiting list? (yes/no): "
                );

                String answer = scanner.nextLine();

                if (answer.equalsIgnoreCase("yes")) {

                    waitingQueue.enqueue(selectedPatient);

                    System.out.println(
                            selectedPatient.getName()
                            + " has been added to the waiting list."
                    );

                } else {

                    System.out.println(
                            "Patient was not added to the waiting list."
                    );
                }

                return;
            }
        }

        // Create a new appointment
        Appointment appointment = new Appointment(
                selectedPatient,
                selectedDoctor,
                appointmentTime
        );

        appointments.add(appointment);

        System.out.println(
                "Appointment booked successfully!"
        );

        System.out.println(
                "Notification: Appointment confirmed for "
                + selectedPatient.getName()
        );

    } catch (Exception e) {

        System.out.println(
                "An error occurred while booking the appointment."
        );
    }
}

// Cancel an appointment
public static void cancelAppointment() {

    if (appointments.isEmpty()) {

        System.out.println(
                "There are no appointments to cancel."
        );

        return;
    }

    System.out.println("\n--- Cancel Appointment ---");

    System.out.print("Enter patient mobile number: ");
    String mobile = scanner.nextLine();

    Appointment appointmentToRemove = null;

    for (Appointment appointment : appointments) {

        if (appointment.getPatient()
                .getMobileNumber()
                .equals(mobile)) {

            appointmentToRemove = appointment;
            break;
        }
    }

    if (appointmentToRemove == null) {

        System.out.println(
                "Appointment not found."
        );

        return;
    }

    appointments.remove(appointmentToRemove);

    System.out.println(
            "Appointment cancelled successfully."
    );

    // Check whether a patient is waiting
    Patient nextPatient = waitingQueue.dequeue();

    if (nextPatient != null) {

        Appointment newAppointment = new Appointment(
                nextPatient,
                appointmentToRemove.getDoctor(),
                appointmentToRemove.getAppointmentTime()
        );

        appointments.add(newAppointment);

        System.out.println(
                "The cancelled slot has been assigned to "
                + nextPatient.getName()
        );

        System.out.println(
                "Notification: Your appointment slot is now available."
        );
    }
}

    // Display all appointments
    public static void displayAppointments() {

        System.out.println("\n--- Scheduled Appointments ---");

        if (appointments.isEmpty()) {

            System.out.println(
                    "No appointments are currently scheduled."
            );

            return;
        }

        for (Appointment appointment : appointments) {
            System.out.println(appointment);
        }
    }

    // Search appointment by patient mobile number
public static void searchAppointment() {

    System.out.println("\n--- Search Appointment ---");

    System.out.print("Enter patient mobile number: ");
    String mobile = scanner.nextLine();

    boolean found = false;

    for (Appointment appointment : appointments) {

        if (appointment.getPatient()
                .getMobileNumber()
                .equals(mobile)) {

            System.out.println("\nAppointment Found:");
            System.out.println(appointment);

            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("No appointment found for this patient.");
    }
}

    // Find patient using mobile number
    public static Patient findPatient(String mobile) {

        for (Patient patient : patients) {

            if (patient.getMobileNumber().equals(mobile)) {
                return patient;
            }
        }

        return null;
    }

    // Find doctor using doctor ID
    public static Doctor findDoctor(String doctorId) {

        for (Doctor doctor : doctors) {

            if (doctor.getDoctorId().equals(doctorId)) {
                return doctor;
            }
        }

        return null;
    }

    // Run Dijkstra and Bellman-Ford shortest path algorithms
// Test shortest path algorithms
public static void runShortestPath() {

    System.out.println("\n--- Dijkstra's Algorithm ---");

    int[][] graph = {
        {0, 4, 2, 0},
        {4, 0, 1, 5},
        {2, 1, 0, 1},
        {0, 5, 1, 0}
    };

    ShortestPath.dijkstra(graph, 0);

    System.out.println("\n--- Bellman-Ford Algorithm ---");

    int[][] edges = {
        {0, 1, 4},
        {0, 2, 2},
        {1, 0, 4},
        {1, 2, 1},
        {1, 3, 5},
        {2, 0, 2},
        {2, 1, 1},
        {2, 3, 1},
        {3, 1, 5},
        {3, 2, 1}
    };

    ShortestPath.bellmanFord(edges, 4, 0);

}

// Test searching and sorting algorithms
public static void testSearchingSorting() {

    System.out.println("\n--- Searching and Sorting Test ---");

    // Display patients before sorting
    System.out.println("\nBefore Sorting:");
    SearchSort.displayPatients(patients);

    // Bubble Sort
    SearchSort.bubbleSort(patients);

    // Display patients after sorting
    System.out.println("\nAfter Sorting:");
    SearchSort.displayPatients(patients);

    // Linear Search
    String searchMobile = "0712345678";

    // Binary Search
String searchName = "Kamal Perera";

System.out.println(
        "\nBinary searching for patient: "
        + searchName
);

Patient binaryResult =
        SearchSort.binarySearch(
                patients,
                searchName
        );

if (binaryResult != null) {

    System.out.println(
            "Patient found: " + binaryResult
    );

} else {

    System.out.println(
            "Patient not found."
    );
}

    System.out.println(
            "\nSearching for patient with mobile: "
            + searchMobile
    );

    Patient result =
            SearchSort.linearSearch(
                    patients,
                    searchMobile
            );

    if (result != null) {

        System.out.println(
                "Patient found: " + result
        );

    } else {

        System.out.println(
                "Patient not found."
        );
    }
}

// Test priority queue
public static void testPriorityQueue() {

    System.out.println(
            "\n--- Priority Queue Test ---"
    );

    priorityQueue.addPatient(
            "Kamal Perera",
            3
    );

    priorityQueue.addPatient(
            "Nimal Silva",
            2
    );

    priorityQueue.addPatient(
            "Amal Fernando",
            1
    );

    priorityQueue.addPatient(
            "Saman Perera",
            4
    );

    priorityQueue.displayQueue();

    System.out.println(
            "\nServing patients according to priority:"
    );

    priorityQueue.servePatient();
    priorityQueue.servePatient();
    priorityQueue.servePatient();
    priorityQueue.servePatient();
}

// Test linked list
public static void testLinkedList() {

    System.out.println(
            "\n--- Linked List Test ---"
    );

    Patient patient1 = new Patient(
            "Amal Fernando",
            "0701111111",
            "amal@gmail.com",
            "Colombo",
            30,
            "None"
    );

    Patient patient2 = new Patient(
            "Saman Perera",
            "0702222222",
            "saman@gmail.com",
            "Kandy",
            45,
            "Asthma"
    );

    Patient patient3 = new Patient(
            "Ravi Silva",
            "0703333333",
            "ravi@gmail.com",
            "Galle",
            28,
            "None"
    );

    patientLinkedList.addPatient(patient1);
    patientLinkedList.addPatient(patient2);
    patientLinkedList.addPatient(patient3);

    System.out.println("\nAfter adding patients:");

    patientLinkedList.displayPatients();

    System.out.println(
            "\nRemoving Saman Perera..."
    );

    boolean removed =
            patientLinkedList.removePatient(
                    "0702222222"
            );

    if (removed) {

        System.out.println(
                "Patient removed successfully."
        );

    } else {

        System.out.println(
                "Patient not found."
        );
    }

    System.out.println(
            "\nAfter removal:"
    );

    patientLinkedList.displayPatients();
}

// Test graph data structure
public static void testGraph() {

    System.out.println(
            "\n--- Graph Test ---"
    );

    locationGraph.addEdge(0, 1); // A-B
    locationGraph.addEdge(0, 2); // A-C
    locationGraph.addEdge(1, 3); // B-D
    locationGraph.addEdge(2, 3); // C-D

    locationGraph.displayGraph();
}

// Test BFS and DFS
public static void testGraphTraversal() {

    System.out.println(
            "\n--- Graph Traversal Test ---"
    );

    ArrayList<ArrayList<Integer>> graph =
            new ArrayList<>();

    for (int i = 0; i < 4; i++) {
        graph.add(new ArrayList<>());
    }

    // A-B
    graph.get(0).add(1);
    graph.get(1).add(0);

    // A-C
    graph.get(0).add(2);
    graph.get(2).add(0);

    // B-D
    graph.get(1).add(3);
    graph.get(3).add(1);

    // C-D
    graph.get(2).add(3);
    graph.get(3).add(2);

    DFS.traverse(graph, 0);

    BFS.traverse(graph, 0);
}

// Test Binary Search Tree
public static void testBST() {

    System.out.println(
            "\n--- Binary Search Tree Test ---"
    );

    patientBST.insert("Kamal Perera");
    patientBST.insert("Nimal Silva");
    patientBST.insert("Amal Fernando");
    patientBST.insert("Ravi Silva");
    patientBST.insert("Saman Perera");

    patientBST.displayInOrder();

    String searchName = "Nimal Silva";

    System.out.println(
            "\nSearching for: "
            + searchName
    );

    if (patientBST.search(searchName)) {

        System.out.println(
                "Patient found in BST."
        );

    } else {

        System.out.println(
                "Patient not found in BST."
        );
    }
}

// Add patient to waiting list
public static void addToWaitingList() {

    System.out.println(
            "\n--- Add Patient to Waiting List ---"
    );

    System.out.print(
            "Enter patient mobile number: "
    );

    String mobile = scanner.nextLine();

    Patient patient = findPatient(mobile);

    if (patient == null) {

        System.out.println(
                "Patient not found."
        );

        return;
    }

    waitingQueue.enqueue(patient);

    System.out.println(
            patient.getName()
            + " has been added to the waiting list."
    );
}

public static void displayPatientsNewestToOldest() {

    if (patients.isEmpty()) {
        System.out.println("No patients registered.");
        return;
    }

    System.out.println("\n--- Patients (Newest to Oldest) ---");

    for (int i = patients.size() - 1; i >= 0; i--) {
        Patient p = patients.get(i);

        System.out.println(
                "Name: " + p.getName()
                + " | Mobile: " + p.getMobileNumber()
        );
    }
}

// Delete patient by mobile number
public static void deletePatient() {

    System.out.println("\n--- Delete Patient ---");

    System.out.print("Enter patient mobile number: ");
    String mobile = scanner.nextLine();

    Patient patient = findPatient(mobile);

    if (patient == null) {
        System.out.println("Patient not found.");
        return;
    }

    patients.remove(patient);

    System.out.println(
            "Patient deleted successfully."
    );
}
    // Add sample patients and doctors
    public static void addSampleData() {

        Patient patient1 = new Patient(
                "Kamal Perera",
                "0712345678",
                "kamal@gmail.com",
                "Colombo",
                35,
                "Diabetes"
        );

        Patient patient2 = new Patient(
                "Nimal Silva",
                "0771234567",
                "nimal@gmail.com",
                "Kandy",
                42,
                "Asthma"
        );

        Doctor doctor1 = new Doctor(
                "D001",
                "Dr. Fernando",
                "Cardiologist",
                "10:00 AM - 1:00 PM",
                3000
        );

        Doctor doctor2 = new Doctor(
                "D002",
                "Dr. Perera",
                "Dermatologist",
                "2:00 PM - 5:00 PM",
                2500
        );

        patients.add(patient1);
        patients.add(patient2);

        patientStack.push(patient1);
        patientStack.push(patient2);

        doctors.add(doctor1);
        doctors.add(doctor2);

        // Add one patient to the waiting queue
        waitingQueue.enqueue(patient2);
    }
}

