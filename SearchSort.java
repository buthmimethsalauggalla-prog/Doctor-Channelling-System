import java.util.ArrayList;
import java.util.Collections;

public class SearchSort {

    // Linear Search
    public static Patient linearSearch(
            ArrayList<Patient> patients,
            String mobileNumber) {

        for (Patient patient : patients) {

            if (patient.getMobileNumber()
                    .equals(mobileNumber)) {

                return patient;
            }
        }

        return null;
    }

    // Binary Search
// Patients must be sorted by name first
public static Patient binarySearch(
        ArrayList<Patient> patients,
        String name) {

    int left = 0;
    int right = patients.size() - 1;

    while (left <= right) {

        int middle = (left + right) / 2;

        String middleName =
                patients.get(middle).getName();

        int comparison =
                middleName.compareToIgnoreCase(name);

        if (comparison == 0) {

            return patients.get(middle);

        } else if (comparison < 0) {

            left = middle + 1;

        } else {

            right = middle - 1;
        }
    }

    return null;
}

    // Bubble Sort patients by name
    public static void bubbleSort(
            ArrayList<Patient> patients) {

        for (int i = 0; i < patients.size() - 1; i++) {

            for (int j = 0;
                 j < patients.size() - i - 1;
                 j++) {

                if (patients.get(j)
                        .getName()
                        .compareToIgnoreCase(
                                patients.get(j + 1).getName()
                        ) > 0) {

                    Collections.swap(
                            patients,
                            j,
                            j + 1
                    );
                }
            }
        }
    }

    // Selection Sort patients by age
public static void selectionSortByAge(
        ArrayList<Patient> patients) {

    for (int i = 0; i < patients.size() - 1; i++) {

        int minIndex = i;

        for (int j = i + 1; j < patients.size(); j++) {

            if (patients.get(j).getAge()
                    < patients.get(minIndex).getAge()) {

                minIndex = j;
            }
        }

        if (minIndex != i) {

            Collections.swap(
                    patients,
                    i,
                    minIndex
            );
        }
    }
}

    // Display patients
    public static void displayPatients(
            ArrayList<Patient> patients) {

        System.out.println("\n--- Patients ---");

        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }
}
