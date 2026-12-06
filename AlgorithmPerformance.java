public class AlgorithmPerformance {

    public static void testPerformance() {

        System.out.println(
                "\n--- Algorithm Performance Test ---"
        );

        int[] data = new int[1000];

        // Generate test data
        for (int i = 0; i < data.length; i++) {
            data[i] = data.length - i;
        }

        // Bubble Sort timing
        int[] bubbleData = data.clone();

        long startTime =
                System.nanoTime();

        bubbleSort(bubbleData);

        long endTime =
                System.nanoTime();

        long bubbleTime =
                endTime - startTime;

        System.out.println(
                "Bubble Sort execution time: "
                + bubbleTime
                + " nanoseconds"
        );

        // Linear Search timing
        startTime =
                System.nanoTime();

        linearSearch(data, 1);

        endTime =
                System.nanoTime();

        long linearTime =
                endTime - startTime;

        System.out.println(
                "Linear Search execution time: "
                + linearTime
                + " nanoseconds"
        );
    }

    // Simple Bubble Sort for integer array
    private static void bubbleSort(int[] array) {

        for (int i = 0;
             i < array.length - 1;
             i++) {

            for (int j = 0;
                 j < array.length - i - 1;
                 j++) {

                if (array[j] > array[j + 1]) {

                    int temp = array[j];

                    array[j] =
                            array[j + 1];

                    array[j + 1] =
                            temp;
                }
            }
        }
    }

    // Linear Search for integer array
    private static int linearSearch(
            int[] array,
            int target) {

        for (int i = 0;
             i < array.length;
             i++) {

            if (array[i] == target) {
                return i;
            }
        }

        return -1;
    }
}
